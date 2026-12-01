package br.com.poquer;

import org.junit.jupiter.api.Disabled;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SuiteSemEspecificacao {

    private Mao criarMao(List<ValorCarta> valores, List<Naipe> naipes) {
        return new Mao(valores, naipes);
    }

    @Nested
    @DisplayName("Validação do construtor")
    class Construtor {

        @Test
        @DisplayName("Lista de valores nula lança NullPointerException")
        void valoresNulos() {
            List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.COPAS, Naipe.COPAS, Naipe.COPAS, Naipe.COPAS);
            assertThrows(NullPointerException.class, () -> new Mao(null, naipes));
        }

        @Test
        @DisplayName("Lista de naipes nula lança NullPointerException")
        void naipesNulos() {
            List<ValorCarta> valores = List.of(ValorCarta.AS, ValorCarta.DOIS, ValorCarta.TRES, ValorCarta.QUATRO, ValorCarta.CINCO);
            assertThrows(NullPointerException.class, () -> new Mao(valores, null));
        }

        @Test
        @DisplayName("Tamanho diferente de 5 lança IllegalArgumentException")
        void tamanhoInvalido() {
            List<ValorCarta> quatro = List.of(ValorCarta.AS, ValorCarta.DOIS, ValorCarta.TRES, ValorCarta.QUATRO);
            List<Naipe> quatroNaipe = List.of(Naipe.COPAS, Naipe.COPAS, Naipe.COPAS, Naipe.COPAS);
            assertThrows(IllegalArgumentException.class, () -> new Mao(quatro, quatroNaipe));

            List<ValorCarta> seis = List.of(ValorCarta.AS, ValorCarta.DOIS, ValorCarta.TRES, ValorCarta.QUATRO, ValorCarta.CINCO, ValorCarta.SEIS);
            List<Naipe> seisNaipe = List.of(Naipe.COPAS, Naipe.COPAS, Naipe.COPAS, Naipe.COPAS, Naipe.COPAS, Naipe.COPAS);
            assertThrows(IllegalArgumentException.class, () -> new Mao(seis, seisNaipe));
        }

        @Test
        @DisplayName("Elemento nulo nas listas lança NullPointerException")
        @Disabled("Exclusão do grupo: Erro de construção do teste: List.of rejeita null ao montar a entrada, antes de chamar o construtor de Mao. A regra de elemento nulo não é exercitada.")
        void elementoNulo() {
            List<ValorCarta> valores = List.of(ValorCarta.AS, null, ValorCarta.TRES, ValorCarta.QUATRO, ValorCarta.CINCO);
            List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.COPAS, Naipe.COPAS, Naipe.COPAS, Naipe.COPAS);
            assertThrows(NullPointerException.class, () -> new Mao(valores, naipes));

            List<ValorCarta> valores2 = List.of(ValorCarta.AS, ValorCarta.DOIS, ValorCarta.TRES, ValorCarta.QUATRO, ValorCarta.CINCO);
            List<Naipe> naipes2 = List.of(Naipe.COPAS, null, Naipe.COPAS, Naipe.COPAS, Naipe.COPAS);
            assertThrows(NullPointerException.class, () -> new Mao(valores2, naipes2));
        }

        @Test
        @DisplayName("Cartas duplicadas lançam IllegalArgumentException")
        void cartasDuplicadas() {
            List<ValorCarta> valores = List.of(ValorCarta.AS, ValorCarta.AS, ValorCarta.TRES, ValorCarta.QUATRO, ValorCarta.CINCO);
            List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.COPAS, Naipe.COPAS, Naipe.COPAS, Naipe.COPAS);
            assertThrows(IllegalArgumentException.class, () -> new Mao(valores, naipes));
        }

        @Test
        @DisplayName("Construtor aceita mão válida")
        void maoValida() {
            List<ValorCarta> valores = List.of(ValorCarta.AS, ValorCarta.DOIS, ValorCarta.TRES, ValorCarta.QUATRO, ValorCarta.CINCO);
            List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
            assertDoesNotThrow(() -> criarMao(valores, naipes));
        }
    }

    @Nested
    @DisplayName("Classificação de mãos")
    class Classificacao {

        @Test
        @DisplayName("Sequência real do mesmo naipe (Royal Flush)")
        void sequenciaRealMesmoNaipe() {
            List<ValorCarta> valores = List.of(ValorCarta.DEZ, ValorCarta.VALETE, ValorCarta.DAMA, ValorCarta.REI, ValorCarta.AS);
            List<Naipe> naipes = List.of(Naipe.ESPADAS, Naipe.ESPADAS, Naipe.ESPADAS, Naipe.ESPADAS, Naipe.ESPADAS);
            Mao mao = criarMao(valores, naipes);
            assertEquals(ClassificacaoMao.SEQUENCIA_REAL_DO_MESMO_NAIPE, mao.classificar());
        }

        @Test
        @DisplayName("Sequência do mesmo naipe (Straight Flush) sem royal")
        void sequenciaMesmoNaipe() {
            List<ValorCarta> valores = List.of(ValorCarta.TRES, ValorCarta.QUATRO, ValorCarta.CINCO, ValorCarta.SEIS, ValorCarta.SETE);
            List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.COPAS, Naipe.COPAS, Naipe.COPAS, Naipe.COPAS);
            Mao mao = criarMao(valores, naipes);
            assertEquals(ClassificacaoMao.SEQUENCIA_DO_MESMO_NAIPE, mao.classificar());
        }

        @Test
        @DisplayName("Quadra (Four of a Kind)")
        void quadra() {
            List<ValorCarta> valores = List.of(ValorCarta.REI, ValorCarta.REI, ValorCarta.REI, ValorCarta.REI, ValorCarta.AS);
            List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
            Mao mao = criarMao(valores, naipes);
            assertEquals(ClassificacaoMao.QUADRA, mao.classificar());
        }

        @Test
        @DisplayName("Trinca e par (Full House)")
        void trincaEPar() {
            List<ValorCarta> valores = List.of(ValorCarta.NOVE, ValorCarta.NOVE, ValorCarta.NOVE, ValorCarta.DAMA, ValorCarta.DAMA);
            List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.COPAS, Naipe.OUROS);
            Mao mao = criarMao(valores, naipes);
            assertEquals(ClassificacaoMao.TRINCA_E_PAR, mao.classificar());
        }

        @Test
        @DisplayName("Cinco do mesmo naipe (Flush) sem sequência")
        void flush() {
            List<ValorCarta> valores = List.of(ValorCarta.AS, ValorCarta.TRES, ValorCarta.SEIS, ValorCarta.NOVE, ValorCarta.REI);
            List<Naipe> naipes = List.of(Naipe.PAUS, Naipe.PAUS, Naipe.PAUS, Naipe.PAUS, Naipe.PAUS);
            Mao mao = criarMao(valores, naipes);
            assertEquals(ClassificacaoMao.CINCO_DO_MESMO_NAIPE, mao.classificar());
        }

        @Test
        @DisplayName("Sequência (Straight) com naipes mistos")
        void sequencia() {
            List<ValorCarta> valores = List.of(ValorCarta.SEIS, ValorCarta.SETE, ValorCarta.OITO, ValorCarta.NOVE, ValorCarta.DEZ);
            List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
            Mao mao = criarMao(valores, naipes);
            assertEquals(ClassificacaoMao.SEQUENCIA, mao.classificar());
        }

        @Test
        @DisplayName("Sequência com Ás baixo (A‑2‑3‑4‑5)")
        void sequenciaAsBaixo() {
            List<ValorCarta> valores = List.of(ValorCarta.AS, ValorCarta.DOIS, ValorCarta.TRES, ValorCarta.QUATRO, ValorCarta.CINCO);
            List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
            Mao mao = criarMao(valores, naipes);
            assertEquals(ClassificacaoMao.SEQUENCIA, mao.classificar());
        }

        @Test
        @DisplayName("Trinca (Three of a Kind) sem par")
        void trinca() {
            List<ValorCarta> valores = List.of(ValorCarta.VALETE, ValorCarta.VALETE, ValorCarta.VALETE, ValorCarta.DOIS, ValorCarta.SEIS);
            List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
            Mao mao = criarMao(valores, naipes);
            assertEquals(ClassificacaoMao.TRINCA, mao.classificar());
        }

        @Test
        @DisplayName("Dois pares (Two Pair)")
        void doisPares() {
            List<ValorCarta> valores = List.of(ValorCarta.QUATRO, ValorCarta.QUATRO, ValorCarta.SETE, ValorCarta.SETE, ValorCarta.REI);
            List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
            // Note: ValorCarta.SETE does not exist; use SETE
            valores = List.of(ValorCarta.QUATRO, ValorCarta.QUATRO, ValorCarta.SETE, ValorCarta.SETE, ValorCarta.REI);
            Mao mao = criarMao(valores, naipes);
            assertEquals(ClassificacaoMao.DOIS_PARES, mao.classificar());
        }

        @Test
        @DisplayName("Um par (One Pair)")
        void umPar() {
            List<ValorCarta> valores = List.of(ValorCarta.CINCO, ValorCarta.CINCO, ValorCarta.NOVE, ValorCarta.DAMA, ValorCarta.AS);
            List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
            Mao mao = criarMao(valores, naipes);
            assertEquals(ClassificacaoMao.UM_PAR, mao.classificar());
        }

        @Test
        @DisplayName("Carta alta (High Card)")
        void cartaAlta() {
            List<ValorCarta> valores = List.of(ValorCarta.DOIS, ValorCarta.TRES, ValorCarta.SEIS, ValorCarta.NOVE, ValorCarta.REI);
            List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
            Mao mao = criarMao(valores, naipes);
            assertEquals(ClassificacaoMao.CARTA_ALTA, mao.classificar());
        }

        @Test
        @DisplayName("Sequência não reconhecida quando não consecutiva")
        void sequenciaInvalida() {
            List<ValorCarta> valores = List.of(ValorCarta.AS, ValorCarta.TRES, ValorCarta.CINCO, ValorCarta.SETE, ValorCarta.NOVE);
            List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
            Mao mao = criarMao(valores, naipes);
            assertNotEquals(ClassificacaoMao.SEQUENCIA, mao.classificar());
            assertEquals(ClassificacaoMao.CARTA_ALTA, mao.classificar());
        }

        @Test
        @DisplayName("Ordem das cartas não altera classificação")
        void ordemArbitraria() {
            List<ValorCarta> valores = List.of(ValorCarta.REI, ValorCarta.DEZ, ValorCarta.AS, ValorCarta.VALETE, ValorCarta.DAMA);
            List<Naipe> naipes = List.of(Naipe.ESPADAS, Naipe.ESPADAS, Naipe.ESPADAS, Naipe.ESPADAS, Naipe.ESPADAS);
            Mao mao = criarMao(valores, naipes);
            assertEquals(ClassificacaoMao.SEQUENCIA_REAL_DO_MESMO_NAIPE, mao.classificar());
        }
    }
}