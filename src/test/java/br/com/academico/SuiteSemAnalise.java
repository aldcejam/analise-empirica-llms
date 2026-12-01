package br.com.academico;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.math.RoundingMode;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class SuiteSemAnalise {

    // Helper to compute expected media rounding as in the implementation
    private static BigDecimal mediaArredondada(Float n1, Float n2, Float n3) {
        BigDecimal p1 = new BigDecimal(n1.toString()).setScale(1, RoundingMode.HALF_UP);
        BigDecimal p2 = new BigDecimal(n2.toString()).setScale(1, RoundingMode.HALF_UP);
        BigDecimal p3 = new BigDecimal(n3.toString()).setScale(1, RoundingMode.HALF_UP);
        return p1.add(p2).add(p3).divide(BigDecimal.valueOf(3), 1, RoundingMode.HALF_UP);
    }

    @Nested
    @DisplayName("Validação de argumentos nulos")
    class NullArguments {

        @Test
        void notasNulasLancamNPE() {
            assertThrows(NullPointerException.class,
                    () -> ConsolidacaoParcial.consolidarParcialmente(null, 5f, 5f, 80));
            assertThrows(NullPointerException.class,
                    () -> ConsolidacaoParcial.consolidarParcialmente(5f, null, 5f, 80));
            assertThrows(NullPointerException.class,
                    () -> ConsolidacaoParcial.consolidarParcialmente(5f, 5f, null, 80));
        }

        @Test
        void frequenciaNulaLancaNPE() {
            assertThrows(NullPointerException.class,
                    () -> ConsolidacaoParcial.consolidarParcialmente(5f, 5f, 5f, null));
        }
    }

    @Nested
    @DisplayName("Validação de domínio")
    class DomainValidation {

        @ParameterizedTest(name = "nota={0} fora do intervalo")
        @CsvSource({
                "-0.1,5,5,80",
                "10.1,5,5,80",
                "5,-1,5,80",
                "5,11,5,80",
                "5,5,-0.5,80",
                "5,5,20,80"
        })
        void notaForaDoIntervaloLancaIAE(Float n1, Float n2, Float n3, Integer freq) {
            assertThrows(IllegalArgumentException.class,
                    () -> ConsolidacaoParcial.consolidarParcialmente(n1, n2, n3, freq));
        }

        @Test
        void notaInfinitaLancaIAE() {
            assertThrows(IllegalArgumentException.class,
                    () -> ConsolidacaoParcial.consolidarParcialmente(Float.POSITIVE_INFINITY, 5f, 5f, 80));
            assertThrows(IllegalArgumentException.class,
                    () -> ConsolidacaoParcial.consolidarParcialmente(Float.NaN, 5f, 5f, 80));
        }

        @ParameterizedTest(name = "frequencia={0} fora do intervalo")
        @CsvSource({ "-1", "101" })
        void frequenciaForaDoIntervaloLancaIAE(Integer freq) {
            assertThrows(IllegalArgumentException.class,
                    () -> ConsolidacaoParcial.consolidarParcialmente(5f, 5f, 5f, freq));
        }
    }

    @Nested
    @DisplayName("Cálculo de situações acadêmicas")
    class SituacaoCalculations {

        @Test
        void remfQuandoFrequenciaBaixaEMediaMenorQueTres() {
            SituacaoAcademica situacao = ConsolidacaoParcial.consolidarParcialmente(2.4f, 2.5f, 2.6f, 70);
            assertEquals(SituacaoAcademica.REMF, situacao);
        }

        @Test
        void repfQuandoFrequenciaBaixaEMediaEntreTresESete() {
            SituacaoAcademica situacao = ConsolidacaoParcial.consolidarParcialmente(4.0f, 5.0f, 6.0f, 70);
            assertEquals(SituacaoAcademica.REPF, situacao);
        }

        @Test
        void repQuandoFrequenciaAltaEMediaMenorQueTres() {
            SituacaoAcademica situacao = ConsolidacaoParcial.consolidarParcialmente(2.9f, 2.9f, 2.9f, 80);
            assertEquals(SituacaoAcademica.REP, situacao);
        }

        @Test
        void aprQuandoFrequenciaAltaEMediaMaiorIgualSete() {
            SituacaoAcademica situacao = ConsolidacaoParcial.consolidarParcialmente(7.2f, 8.5f, 9.0f, 90);
            assertEquals(SituacaoAcademica.APR, situacao);
        }

        @Test
        void aprnQuandoFrequenciaAltaMediaEntreCincoESeisPontoNoveENotasTodasAcimaTres() {
            SituacaoAcademica situacao = ConsolidacaoParcial.consolidarParcialmente(5.0f, 5.5f, 6.0f, 85);
            assertEquals(SituacaoAcademica.APRN, situacao);
        }

        @Test
        void recQuandoFrequenciaAltaEMediaEntreTresEQuatroPontoNove() {
            SituacaoAcademica situacao = ConsolidacaoParcial.consolidarParcialmente(3.5f, 4.0f, 4.5f, 80);
            assertEquals(SituacaoAcademica.REC, situacao);
        }

        @Test
        void recQuandoFrequenciaAltaEMediaEntreCincoESeisPontoNoveMasAlgumaNotaAbaixoTres() {
            SituacaoAcademica situacao = ConsolidacaoParcial.consolidarParcialmente(2.9f, 5.5f, 6.0f, 80);
            assertEquals(SituacaoAcademica.REC, situacao);
        }
    }

    @Nested
    @DisplayName("Arredondamento de notas e média")
    class RoundingBehavior {

        @Test
        void notasSaoArredondadasParaUmaCasaDecimal() {
            // notas 5.04 -> 5.0, 5.05 -> 5.1, 5.06 -> 5.1
            SituacaoAcademica situacao = ConsolidacaoParcial.consolidarParcialmente(5.04f, 5.05f, 5.06f, 80);
            // média arredondada = (5.0+5.1+5.1)/3 = 5.07 -> 5.1, portanto APRN (todas notas >=3)
            assertEquals(SituacaoAcademica.APRN, situacao);
        }

        @Test
        void mediaArredondadaUsaHalfUp() {
            // notas 6.666 -> 6.7, 6.666 -> 6.7, 6.666 -> 6.7
            // média = (6.7+6.7+6.7)/3 = 6.7 -> APRN (media >=5, notas >=3)
            SituacaoAcademica situacao = ConsolidacaoParcial.consolidarParcialmente(6.666f, 6.666f, 6.666f, 80);
            assertEquals(SituacaoAcademica.APRN, situacao);
        }

        @Test
        void mediaExatamenteTresResultaEmRECQuandoFrequenciaAlta() {
            // notas 3.0, 3.0, 3.0 -> media 3.0
            SituacaoAcademica situacao = ConsolidacaoParcial.consolidarParcialmente(3.0f, 3.0f, 3.0f, 80);
            assertEquals(SituacaoAcademica.REC, situacao);
        }

        @Test
        void mediaExatamenteSeteResultaEmAPR() {
            SituacaoAcademica situacao = ConsolidacaoParcial.consolidarParcialmente(7.0f, 7.0f, 7.0f, 80);
            assertEquals(SituacaoAcademica.APR, situacao);
        }
    }
}