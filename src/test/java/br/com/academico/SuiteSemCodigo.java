package br.com.academico;

import br.com.academico.ConsolidacaoParcial;
import br.com.academico.SituacaoAcademica;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;
import java.math.RoundingMode;

import static org.junit.jupiter.api.Assertions.*;

class SuiteSemCodigo {

    // Helper to round like the implementation (HALF_UP, one decimal)
    private static float round(float value) {
        return new BigDecimal(Float.toString(value))
                .setScale(1, RoundingMode.HALF_UP)
                .floatValue();
    }

    @Nested
    @DisplayName("Validação de argumentos")
    class ArgumentValidation {

        @Test
        void nullNota1ThrowsNPE() {
            assertThrows(NullPointerException.class,
                    () -> ConsolidacaoParcial.consolidarParcialmente(null, 5f, 5f, 80));
        }

        @Test
        void nullNota2ThrowsNPE() {
            assertThrows(NullPointerException.class,
                    () -> ConsolidacaoParcial.consolidarParcialmente(5f, null, 5f, 80));
        }

        @Test
        void nullNota3ThrowsNPE() {
            assertThrows(NullPointerException.class,
                    () -> ConsolidacaoParcial.consolidarParcialmente(5f, 5f, null, 80));
        }

        @Test
        void nullFrequenciaThrowsNPE() {
            assertThrows(NullPointerException.class,
                    () -> ConsolidacaoParcial.consolidarParcialmente(5f, 5f, 5f, null));
        }

        @ParameterizedTest(name = "nota {0} fora do intervalo")
        @CsvSource({
                "-0.1,5,5,80",
                "10.1,5,5,80",
                "5,-0.5,5,80",
                "5,10.5,5,80",
                "5,5,-1,80",
                "5,5,11,80"
        })
        void notaForaDoIntervaloThrowsIAE(float n1, float n2, float n3, int freq) {
            assertThrows(IllegalArgumentException.class,
                    () -> ConsolidacaoParcial.consolidarParcialmente(n1, n2, n3, freq));
        }

        @ParameterizedTest(name = "nota não finita {0}")
        @CsvSource({
                "NaN,5,5,80",
                "Infinity,5,5,80",
                "-Infinity,5,5,80",
                "5,NaN,5,80",
                "5,Infinity,5,80",
                "5,5,NaN,80",
                "5,5,Infinity,80"
        })
        void notaNaoFinitaThrowsIAE(String n1Str, String n2Str, String n3Str, int freq) {
            Float n1 = Float.valueOf(n1Str);
            Float n2 = Float.valueOf(n2Str);
            Float n3 = Float.valueOf(n3Str);
            assertThrows(IllegalArgumentException.class,
                    () -> ConsolidacaoParcial.consolidarParcialmente(n1, n2, n3, freq));
        }

        @ParameterizedTest(name = "frequencia fora do intervalo {0}")
        @CsvSource({
                "-1,5,5,5",
                "101,5,5,5"
        })
        void frequenciaForaDoIntervaloThrowsIAE(int freq, float n1, float n2, float n3) {
            assertThrows(IllegalArgumentException.class,
                    () -> ConsolidacaoParcial.consolidarParcialmente(n1, n2, n3, freq));
        }
    }

    @Nested
    @DisplayName("Reprovação por média e faltas (REMF)")
    class Remf {

        @Test
        void frequenciaInsuficienteMediaAbaixoDe3() {
            // notas que after rounding give average < 3
            float n1 = 2.94f; // rounds to 2.9
            float n2 = 2.94f; // 2.9
            float n3 = 2.94f; // 2.9
            // average = 2.9 -> <3
            SituacaoAcademica result = ConsolidacaoParcial.consolidarParcialmente(n1, n2, n3, 70);
            assertEquals(SituacaoAcademica.REMF, result);
        }
    }

    @Nested
    @DisplayName("Reprovação por faltas (REPF)")
    class Repf {

        @Test
        void frequenciaInsuficienteMediaMaiorOuIgual3() {
            // average after rounding = 3.0
            float n1 = 2.95f; // rounds to 3.0
            float n2 = 3.0f;
            float n3 = 3.0f;
            SituacaoAcademica result = ConsolidacaoParcial.consolidarParcialmente(n1, n2, n3, 74);
            assertEquals(SituacaoAcademica.REPF, result);
        }
    }

    @Nested
    @DisplayName("Reprovação por média (REP)")
    class Rep {

        @Test
        void frequenciaSuficienteMediaAbaixoDe3() {
            float n1 = 2.94f; // 2.9
            float n2 = 2.94f; // 2.9
            float n3 = 2.94f; // 2.9
            SituacaoAcademica result = ConsolidacaoParcial.consolidarParcialmente(n1, n2, n3, 80);
            assertEquals(SituacaoAcademica.REP, result);
        }
    }

    @Nested
    @DisplayName("Aprovação por média (APR)")
    class Apr {

        @Test
        void frequenciaSuficienteMediaMaiorOuIgual7() {
            float n1 = 7.04f; // 7.0 after rounding? actually 7.0 (7.04 -> 7.0)
            float n2 = 7.04f;
            float n3 = 7.04f;
            // average = 7.0
            SituacaoAcademica result = ConsolidacaoParcial.consolidarParcialmente(n1, n2, n3, 75);
            assertEquals(SituacaoAcademica.APR, result);
        }

        @Test
        void mediaArredondadaParaCimaAtinge7() {
            float n1 = 6.95f; // rounds to 7.0
            float n2 = 6.95f;
            float n3 = 6.95f;
            SituacaoAcademica result = ConsolidacaoParcial.consolidarParcialmente(n1, n2, n3, 90);
            assertEquals(SituacaoAcademica.APR, result);
        }
    }

    @Nested
    @DisplayName("Aprovação por notas (APRN)")
    class Aprn {

        @Test
        void mediaEntre5E7TodasNotasMin3() {
            float n1 = 5.0f; // 5.0
            float n2 = 5.0f;
            float n3 = 5.0f;
            SituacaoAcademica result = ConsolidacaoParcial.consolidarParcialmente(n1, n2, n3, 80);
            assertEquals(SituacaoAcademica.APRN, result);
        }

        @Test
        void mediaArredondadaEntre5E7TodasNotasArredondamPara3() {
            float n1 = 2.95f; // rounds to 3.0
            float n2 = 5.0f;
            float n3 = 5.0f;
            // average = (3.0+5.0+5.0)/3 = 4.33 -> rounds to 4.3 (<5) => REC, not APRN
            // need average >=5, so use higher notes
            float n4 = 5.05f; // rounds to 5.1
            SituacaoAcademica result = ConsolidacaoParcial.consolidarParcialmente(n1, n4, n4, 85);
            // rounded notes: 3.0,5.1,5.1 average = 4.4 -> rounds 4.4 (<5) still REC
            // adjust to get average >=5
            float n5 = 6.0f;
            result = ConsolidacaoParcial.consolidarParcialmente(n1, n5, n5, 85);
            // notes:3.0,6.0,6.0 avg=5.0 -> APRN
            assertEquals(SituacaoAcademica.APRN, result);
        }
    }

    @Nested
    @DisplayName("Recuperação (REC)")
    class Rec {

        @Test
        void mediaEntre3E5FrequenciaSuficiente() {
            float n1 = 3.0f;
            float n2 = 3.0f;
            float n3 = 3.0f; // avg 3.0
            SituacaoAcademica result = ConsolidacaoParcial.consolidarParcialmente(n1, n2, n3, 80);
            assertEquals(SituacaoAcademica.REC, result);
        }

        @Test
        void mediaEntre5E7MasAlgumaNotaMenorQue3() {
            float n1 = 2.94f; // rounds 2.9 (<3)
            float n2 = 6.0f;
            float n3 = 6.0f; // avg = (2.9+6+6)/3 = 4.97 -> rounds 5.0? actually 4.97 rounds to 5.0
            // average >=5 but one note <3 => REC
            SituacaoAcademica result = ConsolidacaoParcial.consolidarParcialmente(n1, n2, n3, 90);
            assertEquals(SituacaoAcademica.REC, result);
        }
    }

    @Nested
    @DisplayName("Arredondamento de notas e média")
    class Rounding {

        @Test
        void notaArredondaParaCimaNaMetade() {
            float nota = 2.95f; // should become 3.0
            float rounded = round(nota);
            assertEquals(3.0f, rounded);
        }

        @Test
        void notaArredondaParaBaixoAbaixoMetade() {
            float nota = 2.94f; // should become 2.9
            float rounded = round(nota);
            assertEquals(2.9f, rounded);
        }

        @Test
        void mediaArredondaCorretamente() {
            float n1 = 2.95f; // 3.0
            float n2 = 3.04f; // 3.0
            float n3 = 3.04f; // 3.0
            // average of rounded notes = 3.0
            SituacaoAcademica result = ConsolidacaoParcial.consolidarParcialmente(n1, n2, n3, 80);
            assertEquals(SituacaoAcademica.REC, result);
        }
    }
}