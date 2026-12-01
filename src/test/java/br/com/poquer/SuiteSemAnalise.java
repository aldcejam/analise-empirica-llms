package br.com.poquer;

import org.junit.jupiter.api.Disabled;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import java.util.List;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.*;

class SuiteSemAnalise {

    // Helper to create a hand
    private Mao mao(List<ValorCarta> valores, List<Naipe> naipes) {
        return new Mao(valores, naipes);
    }

    @Nested
    @DisplayName("Classificações de mão")
    class Classificacao {

        @Test
        @DisplayName("Sequência real do mesmo naipe (10 J Q K A)")
        void sequenciaRealMesmoNaipe() {
            var valores = List.of(ValorCarta.DEZ, ValorCarta.VALETE, ValorCarta.DAMA,
                    ValorCarta.REI, ValorCarta.AS);
            var naipes = List.of(Naipe.COPAS, Naipe.COPAS, Naipe.COPAS,
                    Naipe.COPAS, Naipe.COPAS);
            assertEquals(ClassificacaoMao.SEQUENCIA_REAL_DO_MESMO_NAIPE,
                    mao(valores, naipes).classificar());
        }

        @Test
        @DisplayName("Sequência do mesmo naipe (5 6 7 8 9)")
        void sequenciaMesmoNaipe() {
            var valores = List.of(ValorCarta.CINCO, ValorCarta.SEIS, ValorCarta.SETE,
                    ValorCarta.OITO, ValorCarta.NOVE);
            var naipes = List.of(Naipe.OUROS, Naipe.OUROS, Naipe.OUROS,
                    Naipe.OUROS, Naipe.OUROS);
            assertEquals(ClassificacaoMao.SEQUENCIA_DO_MESMO_NAIPE,
                    mao(valores, naipes).classificar());
        }

        @Test
        @DisplayName("Quadra")
        void quadra() {
            var valores = List.of(ValorCarta.TRES, ValorCarta.TRES, ValorCarta.TRES,
                    ValorCarta.TRES, ValorCarta.NOVE);
            var naipes = List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS,
                    Naipe.ESPADAS, Naipe.COPAS);
            assertEquals(ClassificacaoMao.QUADRA,
                    mao(valores, naipes).classificar());
        }

        @Test
        @DisplayName("Trinca e par (Full House)")
        void trincaEPar() {
            var valores = List.of(ValorCarta.REI, ValorCarta.REI, ValorCarta.REI,
                    ValorCarta.AS, ValorCarta.AS);
            var naipes = List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS,
                    Naipe.COPAS, Naipe.OUROS);
            assertEquals(ClassificacaoMao.TRINCA_E_PAR,
                    mao(valores, naipes).classificar());
        }

        @Test
        @DisplayName("Cinco do mesmo naipe sem sequência")
        void cincoMesmoNaipe() {
            var valores = List.of(ValorCarta.AS, ValorCarta.TRES, ValorCarta.SEIS,
                    ValorCarta.NOVE, ValorCarta.REI);
            var naipes = List.of(Naipe.PAUS, Naipe.PAUS, Naipe.PAUS,
                    Naipe.PAUS, Naipe.PAUS);
            assertEquals(ClassificacaoMao.CINCO_DO_MESMO_NAIPE,
                    mao(valores, naipes).classificar());
        }

        @Test
        @DisplayName("Sequência misturando naipes")
        void sequenciaDiversosNaipe() {
            var valores = List.of(ValorCarta.DOIS, ValorCarta.TRES, ValorCarta.QUATRO,
                    ValorCarta.CINCO, ValorCarta.SEIS);
            var naipes = List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS,
                    Naipe.ESPADAS, Naipe.COPAS);
            assertEquals(ClassificacaoMao.SEQUENCIA,
                    mao(valores, naipes).classificar());
        }

        @Test
        @DisplayName("Trinca")
        void trinca() {
            var valores = List.of(ValorCarta.VALETE, ValorCarta.VALETE, ValorCarta.VALETE,
                    ValorCarta.DOIS, ValorCarta.CINCO);
            var naipes = List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS,
                    Naipe.ESPADAS, Naipe.COPAS);
            assertEquals(ClassificacaoMao.TRINCA,
                    mao(valores, naipes).classificar());
        }

        @Test
        @DisplayName("Dois pares")
        void doisPares() {
            var valores = List.of(ValorCarta.SEIS, ValorCarta.SEIS,
                    ValorCarta.NOVE, ValorCarta.NOVE, ValorCarta.AS);
            var naipes = List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS,
                    Naipe.ESPADAS, Naipe.COPAS);
            assertEquals(ClassificacaoMao.DOIS_PARES,
                    mao(valores, naipes).classificar());
        }

        @Test
        @DisplayName("Um par")
        void umPar() {
            var valores = List.of(ValorCarta.CINCO, ValorCarta.CINCO,
                    ValorCarta.DOIS, ValorCarta.SEIS, ValorCarta.REI);
            var naipes = List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS,
                    Naipe.ESPADAS, Naipe.COPAS);
            assertEquals(ClassificacaoMao.UM_PAR,
                    mao(valores, naipes).classificar());
        }

        @Test
        @DisplayName("Carta alta")
        void cartaAlta() {
            var valores = List.of(ValorCarta.AS, ValorCarta.TRES, ValorCarta.CINCO,
                    ValorCarta.SETE, ValorCarta.NOVE);
            var naipes = List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS,
                    Naipe.ESPADAS, Naipe.COPAS);
            assertEquals(ClassificacaoMao.CARTA_ALTA,
                    mao(valores, naipes).classificar());
        }

        @Test
        @DisplayName("Sequência baixa A-2-3-4-5")
        void sequenciaBaixaAs() {
            var valores = List.of(ValorCarta.AS, ValorCarta.DOIS, ValorCarta.TRES,
                    ValorCarta.QUATRO, ValorCarta.CINCO);
            var naipes = List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS,
                    Naipe.ESPADAS, Naipe.COPAS);
            assertEquals(ClassificacaoMao.SEQUENCIA,
                    mao(valores, naipes).classificar());
        }

        @Test
        @DisplayName("Sequência alta 10-J-Q-K-A reconhecida como real")
        void sequenciaAltaReal() {
            var valores = List.of(ValorCarta.DEZ, ValorCarta.VALETE, ValorCarta.DAMA,
                    ValorCarta.REI, ValorCarta.AS);
            var naipes = List.of(Naipe.COPAS, Naipe.COPAS, Naipe.COPAS,
                    Naipe.COPAS, Naipe.COPAS);
            assertEquals(ClassificacaoMao.SEQUENCIA_REAL_DO_MESMO_NAIPE,
                    mao(valores, naipes).classificar());
        }
    }

    @Nested
    @DisplayName("Validação de argumentos")
    class Validacao {

        @Test
        @DisplayName("Lista nula lança NullPointerException")
        void listaNula() {
            List<ValorCarta> valores = null;
            List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.COPAS, Naipe.COPAS,
                    Naipe.COPAS, Naipe.COPAS);
            assertThrows(NullPointerException.class, () -> new Mao(valores, naipes));
        }

        @Test
        @DisplayName("Elemento nulo nas listas lança NullPointerException")
        @Disabled("Exclusão do grupo: Erro de construção do teste: List.of rejeita null ao montar a entrada, antes de chamar o construtor de Mao. A regra de elemento nulo não é exercitada.")
        void elementoNulo() {
            List<ValorCarta> valores = List.of(ValorCarta.AS, null, ValorCarta.TRES,
                    ValorCarta.QUATRO, ValorCarta.CINCO);
            List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS,
                    Naipe.ESPADAS, Naipe.COPAS);
            assertThrows(NullPointerException.class, () -> new Mao(valores, naipes));
        }

        @Test
        @DisplayName("Tamanho diferente de 5 lança IllegalArgumentException")
        void tamanhoInvalido() {
            List<ValorCarta> valores = List.of(ValorCarta.AS, ValorCarta.DOIS,
                    ValorCarta.TRES, ValorCarta.QUATRO);
            List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.OUROS,
                    Naipe.PAUS, Naipe.ESPADAS);
            assertThrows(IllegalArgumentException.class, () -> new Mao(valores, naipes));
        }

        @Test
        @DisplayName("Cartas duplicadas lançam IllegalArgumentException")
        void cartasDuplicadas() {
            List<ValorCarta> valores = List.of(ValorCarta.AS, ValorCarta.AS,
                    ValorCarta.TRES, ValorCarta.QUATRO, ValorCarta.CINCO);
            List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.COPAS,
                    Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
            assertThrows(IllegalArgumentException.class, () -> new Mao(valores, naipes));
        }

        @Test
        @DisplayName("Mesmo valor com naipes diferentes é permitido")
        void mesmoValorDiferentesNaipe() {
            List<ValorCarta> valores = List.of(ValorCarta.AS, ValorCarta.AS,
                    ValorCarta.TRES, ValorCarta.QUATRO, ValorCarta.CINCO);
            List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.OUROS,
                    Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
            // não deve lançar exceção
            assertDoesNotThrow(() -> new Mao(valores, naipes));
        }
    }
}