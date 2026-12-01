package br.com.poquer;

import org.junit.jupiter.api.Disabled;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SuiteCompleta {

    /* Helper to create a hand */
    private Mao mao(List<ValorCarta> valores, List<Naipe> naipes) {
        return new Mao(valores, naipes);
    }

    /* ---------- Validation tests ---------- */
    @Nested
    @DisplayName("Validação de construtor")
    class ConstructorValidation {

        @Test
        void listaValoresNulaDeveLancarNPE() {
            List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.COPAS, Naipe.COPAS, Naipe.COPAS, Naipe.COPAS);
            assertThrows(NullPointerException.class, () -> new Mao(null, naipes));
        }

        @Test
        void listaNaipesNulaDeveLancarNPE() {
            List<ValorCarta> valores = List.of(ValorCarta.AS, ValorCarta.DOIS, ValorCarta.TRES, ValorCarta.QUATRO, ValorCarta.CINCO);
            assertThrows(NullPointerException.class, () -> new Mao(valores, null));
        }

        @Test
        void elementoValorNuloDeveLancarNPE() {
            List<ValorCarta> valores = Arrays.asList(ValorCarta.AS, null, ValorCarta.TRES, ValorCarta.QUATRO, ValorCarta.CINCO);
            List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.COPAS, Naipe.COPAS, Naipe.COPAS, Naipe.COPAS);
            assertThrows(NullPointerException.class, () -> new Mao(valores, naipes));
        }

        @Test
        void elementoNaipeNuloDeveLancarNPE() {
            List<ValorCarta> valores = List.of(ValorCarta.AS, ValorCarta.DOIS, ValorCarta.TRES, ValorCarta.QUATRO, ValorCarta.CINCO);
            List<Naipe> naipes = Arrays.asList(Naipe.COPAS, null, Naipe.COPAS, Naipe.COPAS, Naipe.COPAS);
            assertThrows(NullPointerException.class, () -> new Mao(valores, naipes));
        }

        @Test
        void tamanhoInvalidoValoresDeveLancarIllegalArgumentException() {
            List<ValorCarta> valores = List.of(ValorCarta.AS, ValorCarta.DOIS, ValorCarta.TRES);
            List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.COPAS, Naipe.COPAS, Naipe.COPAS, Naipe.COPAS);
            assertThrows(IllegalArgumentException.class, () -> new Mao(valores, naipes));
        }

        @Test
        void tamanhoInvalidoNaipesDeveLancarIllegalArgumentException() {
            List<ValorCarta> valores = List.of(ValorCarta.AS, ValorCarta.DOIS, ValorCarta.TRES, ValorCarta.QUATRO, ValorCarta.CINCO);
            List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.COPAS, Naipe.COPAS);
            assertThrows(IllegalArgumentException.class, () -> new Mao(valores, naipes));
        }

        @Test
        void cartasDuplicadasDeveLancarIllegalArgumentException() {
            List<ValorCarta> valores = List.of(ValorCarta.AS, ValorCarta.AS, ValorCarta.TRES, ValorCarta.QUATRO, ValorCarta.CINCO);
            List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.COPAS, Naipe.COPAS, Naipe.COPAS, Naipe.COPAS);
            assertThrows(IllegalArgumentException.class, () -> new Mao(valores, naipes));
        }
    }

    /* ---------- Classification tests ---------- */
    @Nested
    @DisplayName("Classificações de mão")
    class Classification {

        @Test
        void sequenciaRealDoMesmoNaipe() {
            List<ValorCarta> valores = List.of(ValorCarta.DEZ, ValorCarta.VALETE, ValorCarta.DAMA, ValorCarta.REI, ValorCarta.AS);
            List<Naipe> naipes = List.of(Naipe.ESPADAS, Naipe.ESPADAS, Naipe.ESPADAS, Naipe.ESPADAS, Naipe.ESPADAS);
            assertEquals(ClassificacaoMao.SEQUENCIA_REAL_DO_MESMO_NAIPE, mao(valores, naipes).classificar());
        }

        @Test
        void sequenciaDoMesmoNaipe() {
            List<ValorCarta> valores = List.of(ValorCarta.TRES, ValorCarta.QUATRO, ValorCarta.CINCO, ValorCarta.SEIS, ValorCarta.SETE);
            List<Naipe> naipes = List.of(Naipe.PAUS, Naipe.PAUS, Naipe.PAUS, Naipe.PAUS, Naipe.PAUS);
            assertEquals(ClassificacaoMao.SEQUENCIA_DO_MESMO_NAIPE, mao(valores, naipes).classificar());
        }

        @Test
        void quadra() {
            List<ValorCarta> valores = List.of(ValorCarta.REI, ValorCarta.REI, ValorCarta.REI, ValorCarta.REI, ValorCarta.AS);
            List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
            assertEquals(ClassificacaoMao.QUADRA, mao(valores, naipes).classificar());
        }

        @Test
        void trincaEPar() {
            List<ValorCarta> valores = List.of(ValorCarta.NOVE, ValorCarta.NOVE, ValorCarta.NOVE, ValorCarta.DAMA, ValorCarta.DAMA);
            List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.COPAS, Naipe.OUROS);
            assertEquals(ClassificacaoMao.TRINCA_E_PAR, mao(valores, naipes).classificar());
        }

        @Test
        void cincoDoMesmoNaipeSemSequencia() {
            List<ValorCarta> valores = List.of(ValorCarta.AS, ValorCarta.TRES, ValorCarta.SEIS, ValorCarta.NOVE, ValorCarta.REI);
            List<Naipe> naipes = List.of(Naipe.OUROS, Naipe.OUROS, Naipe.OUROS, Naipe.OUROS, Naipe.OUROS);
            assertEquals(ClassificacaoMao.CINCO_DO_MESMO_NAIPE, mao(valores, naipes).classificar());
        }

        @Test
        void sequenciaComNaipesMisturados() {
            List<ValorCarta> valores = List.of(ValorCarta.QUATRO, ValorCarta.CINCO, ValorCarta.SEIS, ValorCarta.SETE, ValorCarta.OITO);
            List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
            assertEquals(ClassificacaoMao.SEQUENCIA, mao(valores, naipes).classificar());
        }

        @Test
        void trinca() {
            List<ValorCarta> valores = List.of(ValorCarta.VALETE, ValorCarta.VALETE, ValorCarta.VALETE, ValorCarta.DOIS, ValorCarta.CINCO);
            List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.COPAS, Naipe.OUROS);
            assertEquals(ClassificacaoMao.TRINCA, mao(valores, naipes).classificar());
        }

        @Test
        void doisPares() {
            List<ValorCarta> valores = List.of(ValorCarta.AS, ValorCarta.AS, ValorCarta.CINCO, ValorCarta.CINCO, ValorCarta.NOVE);
            List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.OUROS, Naipe.COPAS, Naipe.OUROS, Naipe.PAUS);
            assertEquals(ClassificacaoMao.DOIS_PARES, mao(valores, naipes).classificar());
        }

        @Test
        void umPar() {
            List<ValorCarta> valores = List.of(ValorCarta.DAMA, ValorCarta.DAMA, ValorCarta.TRES, ValorCarta.SEIS, ValorCarta.NOVE);
            List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
            assertEquals(ClassificacaoMao.UM_PAR, mao(valores, naipes).classificar());
        }

        @Test
        void cartaAlta() {
            List<ValorCarta> valores = List.of(ValorCarta.AS, ValorCarta.TRES, ValorCarta.SEIS, ValorCarta.NOVE, ValorCarta.REI);
            List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
            assertEquals(ClassificacaoMao.CARTA_ALTA, mao(valores, naipes).classificar());
        }

        @Test
        void sequenciaAsBaixo() {
            List<ValorCarta> valores = List.of(ValorCarta.AS, ValorCarta.DOIS, ValorCarta.TRES, ValorCarta.QUATRO, ValorCarta.CINCO);
            List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
            assertEquals(ClassificacaoMao.SEQUENCIA, mao(valores, naipes).classificar());
        }

        @Test
        void sequenciaAsAltoMasNaoMesmoNaipe() {
            List<ValorCarta> valores = List.of(ValorCarta.DEZ, ValorCarta.VALETE, ValorCarta.DAMA, ValorCarta.REI, ValorCarta.AS);
            List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
            assertEquals(ClassificacaoMao.SEQUENCIA, mao(valores, naipes).classificar());
        }

        @Test
        void sequenciaInvalidaPassagemReiAs() {
            List<ValorCarta> valores = List.of(ValorCarta.REI, ValorCarta.AS, ValorCarta.DOIS, ValorCarta.TRES, ValorCarta.QUATRO);
            List<Naipe> naipes = List.of(Naipe.COPAS, Naipe.OUROS, Naipe.PAUS, Naipe.ESPADAS, Naipe.COPAS);
            assertEquals(ClassificacaoMao.CARTA_ALTA, mao(valores, naipes).classificar());
        }

        @Test
        @Disabled("Exclusão do grupo: Oráculo incorreto: CINCO, AS, DEZ, VALETE, DAMA do mesmo naipe não formam sequência (falta REI); a especificação classifica como CINCO_DO_MESMO_NAIPE.")
        void ordemArbitrariaMantemClassificacao() {
            List<ValorCarta> valores = List.of(ValorCarta.CINCO, ValorCarta.AS, ValorCarta.DEZ, ValorCarta.VALETE, ValorCarta.DAMA);
            List<Naipe> naipes = List.of(Naipe.ESPADAS, Naipe.ESPADAS, Naipe.ESPADAS, Naipe.ESPADAS, Naipe.ESPADAS);
            // Mesmo conjunto de cartas da sequência real do mesmo naipe, porém fora de ordem
            assertEquals(ClassificacaoMao.SEQUENCIA_REAL_DO_MESMO_NAIPE, mao(valores, naipes).classificar());
        }
    }
}