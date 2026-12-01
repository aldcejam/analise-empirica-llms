package br.com.poquer;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class SuiteSemCodigo {

    // helpers
    private Mao criarMao(List<ValorCarta> valores, List<Naipe> naipes) {
        return new Mao(valores, naipes);
    }

    @Nested
    @DisplayName("Validação de parâmetros")
    class ValidacaoParametros {

        @Test
        void listaValoresNulaDeveLancarNullPointerException() {
            List<Naipe> naipes = Arrays.asList(Naipe.COPAS, Naipe.COPAS, Naipe.COPAS, Naipe.COPAS, Naipe.COPAS);
            assertThrows(NullPointerException.class, () -> new Mao(null, naipes));
        }

        @Test
        void listaNaipesNulaDeveLancarNullPointerException() {
            List<ValorCarta> valores = Arrays.asList(ValorCarta.AS, ValorCarta.DOIS, ValorCarta.TRES, ValorCarta.QUATRO,
                    ValorCarta.CINCO);
            assertThrows(NullPointerException.class, () -> new Mao(valores, null));
        }

        @Test
        void elementoValorNuloDeveLancarNullPointerException() {
            List<ValorCarta> valores = Arrays.asList(ValorCarta.AS, null, ValorCarta.TRES, ValorCarta.QUATRO,
                    ValorCarta.CINCO);
            List<Naipe> naipes = Arrays.asList(Naipe.COPAS, Naipe.COPAS, Naipe.COPAS, Naipe.COPAS, Naipe.COPAS);
            assertThrows(NullPointerException.class, () -> new Mao(valores, naipes));
        }

        @Test
        void elementoNaipeNuloDeveLancarNullPointerException() {
            List<ValorCarta> valores = Arrays.asList(ValorCarta.AS, ValorCarta.DOIS, ValorCarta.TRES, ValorCarta.QUATRO,
                    ValorCarta.CINCO);
            List<Naipe> naipes = Arrays.asList(Naipe.COPAS, null, Naipe.COPAS, Naipe.COPAS, Naipe.COPAS);
            assertThrows(NullPointerException.class, () -> new Mao(valores, naipes));
        }

        @Test
        void tamanhoInvalidoValoresDeveLancarIllegalArgumentException() {
            List<ValorCarta> valores = Arrays.asList(ValorCarta.AS, ValorCarta.DOIS, ValorCarta.TRES);
            List<Naipe> naipes = Arrays.asList(Naipe.COPAS, Naipe.COPAS, Naipe.COPAS, Naipe.COPAS, Naipe.COPAS);
            assertThrows(IllegalArgumentException.class, () -> new Mao(valores, naipes));
        }

        @Test
        void tamanhoInvalidoNaipesDeveLancarIllegalArgumentException() {
            List<ValorCarta> valores = Arrays.asList(ValorCarta.AS, ValorCarta.DOIS, ValorCarta.TRES, ValorCarta.QUATRO,
                    ValorCarta.CINCO);
            List<Naipe> naipes = Arrays.asList(Naipe.COPAS, Naipe.COPAS);
            assertThrows(IllegalArgumentException.class, () -> new Mao(valores, naipes));
        }

        @Test
        void cartasDuplicadasDeveLancarIllegalArgumentException() {
            List<ValorCarta> valores = Arrays.asList(ValorCarta.AS, ValorCarta.AS, ValorCarta.TRES, ValorCarta.QUATRO,
                    ValorCarta.CINCO);
            List<Naipe> naipes = Arrays.asList(Naipe.COPAS, Naipe.COPAS, Naipe.COPAS, Naipe.COPAS, Naipe.COPAS);
            assertThrows(IllegalArgumentException.class, () -> new Mao(valores, naipes));
        }
    }

    @Nested
    @DisplayName("Classificações de mão")
    class Classificacoes {

        @Test
        void sequenciaRealDoMesmoNaipe() {
            List<ValorCarta> valores = Arrays.asList(ValorCarta.DEZ, ValorCarta.VALETE, ValorCarta.DAMA,
                    ValorCarta.REI, ValorCarta.AS);
            List<Naipe> naipes = Collections.nCopies(5, Naipe.OUROS);
            Mao mao = criarMao(valores, naipes);
            assertEquals(ClassificacaoMao.SEQUENCIA_REAL_DO_MESMO_NAIPE, mao.classificar());
        }

        @Test
        void sequenciaDoMesmoNaipeSemSerReal() {
            List<ValorCarta> valores = Arrays.asList(ValorCarta.TRES, ValorCarta.QUATRO, ValorCarta.CINCO,
                    ValorCarta.SEIS, ValorCarta.SETE);
            List<Naipe> naipes = Collections.nCopies(5, Naipe.PAUS);
            Mao mao = criarMao(valores, naipes);
            assertEquals(ClassificacaoMao.SEQUENCIA_DO_MESMO_NAIPE, mao.classificar());
        }

        @Test
        void quadra() {
            List<ValorCarta> valores = Arrays.asList(ValorCarta.REI, ValorCarta.REI, ValorCarta.REI, ValorCarta.REI,
                    ValorCarta.NOVE);
            List<Naipe> naipes = Arrays.asList(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
            Mao mao = criarMao(valores, naipes);
            assertEquals(ClassificacaoMao.QUADRA, mao.classificar());
        }

        @Test
        void trincaEPar() {
            List<ValorCarta> valores = Arrays.asList(ValorCarta.DAMA, ValorCarta.DAMA, ValorCarta.DAMA,
                    ValorCarta.SEIS, ValorCarta.SEIS);
            List<Naipe> naipes = Arrays.asList(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.COPAS, Naipe.OUROS);
            Mao mao = criarMao(valores, naipes);
            assertEquals(ClassificacaoMao.TRINCA_E_PAR, mao.classificar());
        }

        @Test
        void cincoDoMesmoNaipeSemSequencia() {
            List<ValorCarta> valores = Arrays.asList(ValorCarta.AS, ValorCarta.TRES, ValorCarta.SEIS, ValorCarta.NOVE,
                    ValorCarta.REI);
            List<Naipe> naipes = Collections.nCopies(5, Naipe.ESPADAS);
            Mao mao = criarMao(valores, naipes);
            assertEquals(ClassificacaoMao.CINCO_DO_MESMO_NAIPE, mao.classificar());
        }

        @Test
        void sequenciaComNaipesMisturados() {
            List<ValorCarta> valores = Arrays.asList(ValorCarta.NOVE, ValorCarta.DEZ, ValorCarta.VALETE,
                    ValorCarta.DAMA, ValorCarta.REI);
            List<Naipe> naipes = Arrays.asList(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
            Mao mao = criarMao(valores, naipes);
            assertEquals(ClassificacaoMao.SEQUENCIA, mao.classificar());
        }

        @Test
        void trincaApenas() {
            List<ValorCarta> valores = Arrays.asList(ValorCarta.CINCO, ValorCarta.CINCO, ValorCarta.CINCO,
                    ValorCarta.AS, ValorCarta.DOIS);
            List<Naipe> naipes = Arrays.asList(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.COPAS, Naipe.OUROS);
            Mao mao = criarMao(valores, naipes);
            assertEquals(ClassificacaoMao.TRINCA, mao.classificar());
        }

        @Test
        void doisPares() {
            List<ValorCarta> valores = Arrays.asList(ValorCarta.SEIS, ValorCarta.SEIS, ValorCarta.NOVE,
                    ValorCarta.NOVE, ValorCarta.REI);
            List<Naipe> naipes = Arrays.asList(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
            Mao mao = criarMao(valores, naipes);
            assertEquals(ClassificacaoMao.DOIS_PARES, mao.classificar());
        }

        @Test
        void umPar() {
            List<ValorCarta> valores = Arrays.asList(ValorCarta.SETE, ValorCarta.SETE, ValorCarta.DOIS,
                    ValorCarta.TRES, ValorCarta.CINCO);
            List<Naipe> naipes = Arrays.asList(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
            Mao mao = criarMao(valores, naipes);
            assertEquals(ClassificacaoMao.UM_PAR, mao.classificar());
        }

        @Test
        void cartaAlta() {
            List<ValorCarta> valores = Arrays.asList(ValorCarta.AS, ValorCarta.TRES, ValorCarta.CINCO,
                    ValorCarta.SETE, ValorCarta.NOVE);
            List<Naipe> naipes = Arrays.asList(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
            Mao mao = criarMao(valores, naipes);
            assertEquals(ClassificacaoMao.CARTA_ALTA, mao.classificar());
        }

        @Test
        void sequenciaAsBaixo() {
            List<ValorCarta> valores = Arrays.asList(ValorCarta.AS, ValorCarta.DOIS, ValorCarta.TRES,
                    ValorCarta.QUATRO, ValorCarta.CINCO);
            List<Naipe> naipes = Arrays.asList(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
            Mao mao = criarMao(valores, naipes);
            assertEquals(ClassificacaoMao.SEQUENCIA, mao.classificar());
        }

        @Test
        void sequenciaAsAltoMasNaoMesmoNaipe() {
            List<ValorCarta> valores = Arrays.asList(ValorCarta.DEZ, ValorCarta.VALETE, ValorCarta.DAMA,
                    ValorCarta.REI, ValorCarta.AS);
            List<Naipe> naipes = Arrays.asList(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
            Mao mao = criarMao(valores, naipes);
            assertEquals(ClassificacaoMao.SEQUENCIA, mao.classificar());
        }

        @Test
        void sequenciaInvalidaPassagemReiAs() {
            List<ValorCarta> valores = Arrays.asList(ValorCarta.REI, ValorCarta.AS, ValorCarta.DOIS,
                    ValorCarta.TRES, ValorCarta.QUATRO);
            List<Naipe> naipes = Arrays.asList(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
            Mao mao = criarMao(valores, naipes);
            assertEquals(ClassificacaoMao.CARTA_ALTA, mao.classificar());
        }

        @Test
        void ordemDasCartasNaoAfetaClassificacao() {
            List<ValorCarta> valores = Arrays.asList(ValorCarta.DAMA, ValorCarta.DEZ, ValorCarta.AS,
                    ValorCarta.VALETE, ValorCarta.REI);
            List<Naipe> naipes = Arrays.asList(Naipe.COPAS, Naipe.COPAS, Naipe.COPAS, Naipe.COPAS, Naipe.COPAS);
            Mao mao = criarMao(valores, naipes);
            assertEquals(ClassificacaoMao.SEQUENCIA_REAL_DO_MESMO_NAIPE, mao.classificar());
        }
    }
}