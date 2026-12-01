package br.com.academico;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.math.RoundingMode;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class SuiteCompleta {

    /* ---------- Regras de validação de parâmetros ---------- */

    @Test
    @DisplayName("R01 - nota nula lança NullPointerException")
    void deveLancarNPEQuandoNota1Nula() {
        assertThrows(NullPointerException.class,
                () -> ConsolidacaoParcial.consolidarParcialmente(null, 5f, 5f, 80));
    }

    @Test
    @DisplayName("R01 - nota nula (segunda) lança NullPointerException")
    void deveLancarNPEQuandoNota2Nula() {
        assertThrows(NullPointerException.class,
                () -> ConsolidacaoParcial.consolidarParcialmente(5f, null, 5f, 80));
    }

    @Test
    @DisplayName("R01 - nota nula (terceira) lança NullPointerException")
    void deveLancarNPEQuandoNota3Nula() {
        assertThrows(NullPointerException.class,
                () -> ConsolidacaoParcial.consolidarParcialmente(5f, 5f, null, 80));
    }

    @Test
    @DisplayName("R02 - frequência nula lança NullPointerException")
    void deveLancarNPEQuandoFrequenciaNula() {
        assertThrows(NullPointerException.class,
                () -> ConsolidacaoParcial.consolidarParcialmente(5f, 5f, 5f, null));
    }

    @Test
    @DisplayName("R03 - nota fora do intervalo lança IllegalArgumentException")
    void deveLancarIAEQuandoNotaMenorQueZero() {
        assertThrows(IllegalArgumentException.class,
                () -> ConsolidacaoParcial.consolidarParcialmente(-0.1f, 5f, 5f, 80));
    }

    @Test
    @DisplayName("R03 - nota maior que 10 lança IllegalArgumentException")
    void deveLancarIAEQuandoNotaMaiorQueDez() {
        assertThrows(IllegalArgumentException.class,
                () -> ConsolidacaoParcial.consolidarParcialmente(5f, 10.1f, 5f, 80));
    }

    @Test
    @DisplayName("R04 - nota NaN lança IllegalArgumentException")
    void deveLancarIAEQuandoNotaNaN() {
        assertThrows(IllegalArgumentException.class,
                () -> ConsolidacaoParcial.consolidarParcialmente(Float.NaN, 5f, 5f, 80));
    }

    @Test
    @DisplayName("R04 - nota infinita positiva lança IllegalArgumentException")
    void deveLancarIAEQuandoNotaInfinitaPositiva() {
        assertThrows(IllegalArgumentException.class,
                () -> ConsolidacaoParcial.consolidarParcialmente(Float.POSITIVE_INFINITY, 5f, 5f, 80));
    }

    @Test
    @DisplayName("R04 - nota infinita negativa lança IllegalArgumentException")
    void deveLancarIAEQuandoNotaInfinitaNegativa() {
        assertThrows(IllegalArgumentException.class,
                () -> ConsolidacaoParcial.consolidarParcialmente(Float.NEGATIVE_INFINITY, 5f, 5f, 80));
    }

    @Test
    @DisplayName("R05 - frequência fora do intervalo lança IllegalArgumentException")
    void deveLancarIAEQuandoFrequenciaNegativa() {
        assertThrows(IllegalArgumentException.class,
                () -> ConsolidacaoParcial.consolidarParcialmente(5f, 5f, 5f, -1));
    }

    @Test
    @DisplayName("R05 - frequência maior que 100 lança IllegalArgumentException")
    void deveLancarIAEQuandoFrequenciaAcimaDeCem() {
        assertThrows(IllegalArgumentException.class,
                () -> ConsolidacaoParcial.consolidarParcialmente(5f, 5f, 5f, 101));
    }

    /* ---------- Arredondamento de notas ---------- */

    @Test
    @DisplayName("Arredondamento exato: 7.3 permanece 7.3")
    void arredondamentoNotaExata() {
        BigDecimal esperado = new BigDecimal("7.3");
        assertEquals(esperado, invokeArredondarNota(7.3f));
    }

    @Test
    @DisplayName("Arredondamento para baixo: 7.24 → 7.2")
    void arredondamentoNotaParaBaixo() {
        BigDecimal esperado = new BigDecimal("7.2");
        assertEquals(esperado, invokeArredondarNota(7.24f));
    }

    @Test
    @DisplayName("Arredondamento para cima (metade): 7.25 → 7.3")
    void arredondamentoNotaMetadeParaCima() {
        BigDecimal esperado = new BigDecimal("7.3");
        assertEquals(esperado, invokeArredondarNota(7.25f));
    }

    @Test
    @DisplayName("Arredondamento para cima: 7.26 → 7.3")
    void arredondamentoNotaParaCima() {
        BigDecimal esperado = new BigDecimal("7.3");
        assertEquals(esperado, invokeArredondarNota(7.26f));
    }

    /* ---------- Cálculo da média e decisões ---------- */

    @Nested
    @DisplayName("Regras de negócio (R06 a R12)")
    class RegrasNegocio {

        // R06: frequência <75 e média <3 → REMF
        @Test
        void deveRetornarREMF() {
            // notas que dão média <3 após arredondamento: 2.9, 2.9, 2.9 → média 2.9 → 2.9
            assertEquals(SituacaoAcademica.REMF,
                    ConsolidacaoParcial.consolidarParcialmente(2.9f, 2.9f, 2.9f, 70));
        }

        // R07: frequência <75 e média >=3 → REPF
        @Test
        void deveRetornarREPF() {
            // média 3.0 exatamente
            assertEquals(SituacaoAcademica.REPF,
                    ConsolidacaoParcial.consolidarParcialmente(3.0f, 3.0f, 3.0f, 70));
        }

        // R08: frequência >=75 e média <3 → REP
        @Test
        void deveRetornarREP() {
            assertEquals(SituacaoAcademica.REP,
                    ConsolidacaoParcial.consolidarParcialmente(2.9f, 2.9f, 2.9f, 80));
        }

        // R09: frequência >=75 e média >=7 → APR
        @Test
        void deveRetornarAPR() {
            assertEquals(SituacaoAcademica.APR,
                    ConsolidacaoParcial.consolidarParcialmente(8.0f, 7.5f, 7.0f, 90));
        }

        // R10: frequência >=75, média 5‑<7, todas notas >=3 → APRN
        @Test
        void deveRetornarAPRN() {
            // notas 5,5,5 → média 5.0
            assertEquals(SituacaoAcademica.APRN,
                    ConsolidacaoParcial.consolidarParcialmente(5.0f, 5.0f, 5.0f, 80));
        }

        // R11: frequência >=75, média 5‑<7, ao menos uma nota <3 → REC
        @Test
        void deveRetornarRECPorNotaInsuficiente() {
            // notas 5,5,2.9 → menor nota <3, média 4.3 → arredonda 4.3 (>=5? no) actually need media >=5.
            // Use 5,5,2.9 gives média 4.6 → <5, not correct.
            // Use 6,6,2.9 → média 5.0 (after rounding) and menor nota <3
            assertEquals(SituacaoAcademica.REC,
                    ConsolidacaoParcial.consolidarParcialmente(6.0f, 6.0f, 2.9f, 80));
        }

        // R12: frequência >=75, média 3‑<5 → REC
        @Test
        void deveRetornarRECPorMediaEntre3e5() {
            // notas 3,3,3 → média 3.0
            assertEquals(SituacaoAcademica.REC,
                    ConsolidacaoParcial.consolidarParcialmente(3.0f, 3.0f, 3.0f, 80));
        }
    }

    /* ---------- Helper para acessar método privado arredondarNota ---------- */
    private static BigDecimal invokeArredondarNota(Float nota) {
        try {
            var method = ConsolidacaoParcial.class.getDeclaredMethod("arredondarNota", Float.class);
            method.setAccessible(true);
            return (BigDecimal) method.invoke(null, nota);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}