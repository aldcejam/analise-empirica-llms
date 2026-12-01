package br.com.aluguelcarros;

import org.junit.jupiter.api.Disabled;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class SuiteSemAnalise {

    private final CalculadoraCustoLocacao calc = new CalculadoraCustoLocacao();

    @Nested
    @DisplayName("Validação de argumentos")
    class ArgumentValidation {

        @Test
        void deveLancarNullPointerExceptionQuandoCategoriaNula() {
            assertThrows(NullPointerException.class,
                    () -> calc.calcularCustoLocacao(null, NivelCliente.COMUM, 1, 0, 0, TipoSeguro.SEM_SEGURO, false));
        }

        @Test
        void deveLancarNullPointerExceptionQuandoNivelNulo() {
            assertThrows(NullPointerException.class,
                    () -> calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, null, 1, 0, 0, TipoSeguro.SEM_SEGURO, false));
        }

        @Test
        void deveLancarNullPointerExceptionQuandoSeguroNulo() {
            assertThrows(NullPointerException.class,
                    () -> calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 1, 0, 0, null, false));
        }

        @Test
        void deveLancarIllegalArgumentExceptionQuandoDiariasZero() {
            assertThrows(IllegalArgumentException.class,
                    () -> calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 0, 0, 0, TipoSeguro.SEM_SEGURO, false));
        }

        @Test
        void deveLancarIllegalArgumentExceptionQuandoQuilometragemNegativa() {
            assertThrows(IllegalArgumentException.class,
                    () -> calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 1, -10, 0, TipoSeguro.SEM_SEGURO, false));
        }

        @Test
        void deveLancarIllegalArgumentExceptionQuandoAtrasoNegativo() {
            assertThrows(IllegalArgumentException.class,
                    () -> calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 1, 0, -5, TipoSeguro.SEM_SEGURO, false));
        }
    }

    @Nested
    @DisplayName("Cálculo de diárias e descontos")
    class DiariasDescontos {

        @Test
        void semDescontoPorDuracaoENenhumFidelidade() {
            // 2 diárias ECONOMICO = 240, sem desconto
            BigDecimal esperado = new BigDecimal("240.00");
            assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM,
                    2, 0, 0, TipoSeguro.SEM_SEGURO, false));
        }

        @Test
        void descontoDuracao5PorcentoPara3Diarias() {
            // 3 diárias INTERMEDIARIO = 540, 5% = 27, total = 513
            BigDecimal esperado = new BigDecimal("513.00");
            assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.INTERMEDIARIO, NivelCliente.COMUM,
                    3, 0, 0, TipoSeguro.SEM_SEGURO, false));
        }

        @Test
        void descontoDuracao10PorcentoPara10Diarias() {
            // 10 diárias SUV = 2800, 10% = 280, total = 2520
            BigDecimal esperado = new BigDecimal("2520.00");
            assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.SUV, NivelCliente.COMUM,
                    10, 0, 0, TipoSeguro.SEM_SEGURO, false));
        }

        @Test
        void descontoDuracao15PorcentoPara15Diarias() {
            // 15 diárias ECONOMICO = 1800, 15% = 270, total = 1530
            BigDecimal esperado = new BigDecimal("1530.00");
            assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM,
                    15, 0, 0, TipoSeguro.SEM_SEGURO, false));
        }

        @Test
        void fidelidadePrata5PorcentoAposDescontoDuracao() {
            // 7 diárias INTERMEDIARIO = 1260, desconto duracao 10% =126, resto 1134
            // fidelidade 5% = 56.70, total = 1077.30
            BigDecimal esperado = new BigDecimal("1077.30");
            assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.INTERMEDIARIO, NivelCliente.PRATA,
                    7, 0, 0, TipoSeguro.SEM_SEGURO, false));
        }

        @Test
        void fidelidadeOuro10PorcentoAposDescontoDuracao() {
            // 5 diárias SUV = 1400, desconto duracao 5% =70, resto 1330
            // fidelidade 10% =133, total =1197
            BigDecimal esperado = new BigDecimal("1197.00");
            assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.SUV, NivelCliente.OURO,
                    5, 0, 0, TipoSeguro.SEM_SEGURO, false));
        }

        @Test
        void semFidelidadeQuandoAtrasoAnterior() {
            // Mesmo caso anterior, mas com atraso anterior -> sem fidelidade
            // 5 diárias SUV =1400, desconto duracao 5% =70, total =1330
            BigDecimal esperado = new BigDecimal("1330.00");
            assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.SUV, NivelCliente.OURO,
                    5, 0, 0, TipoSeguro.SEM_SEGURO, true));
        }
    }

    @Nested
    @DisplayName("Cálculo de quilometragem")
    class Quilometragem {

        @Test
        @Disabled("Exclusão do grupo: Oráculo incorreto: omitiu o desconto por duração de 5% para 3–6 diárias previsto na especificação. 540 × 0,95 = 513,00.")
        void semCustoQuandoDentroDaFranquia() {
            // 3 diárias => franquia 300 km, usar 250 km
            BigDecimal esperado = new BigDecimal("540.00"); // 3*180 sem desconto
            assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.INTERMEDIARIO, NivelCliente.COMUM,
                    3, 250, 0, TipoSeguro.SEM_SEGURO, false));
        }

        @Test
        void tarifa0_80Ate100Excedente() {
            // 2 diárias ECONOMICO =240, franquia 200 km, rodou 250 km => 50 km excedente *0.80 =40
            BigDecimal esperado = new BigDecimal("280.00");
            assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM,
                    2, 250, 0, TipoSeguro.SEM_SEGURO, false));
        }

        @Test
        void tarifa1_00Entre101E300Excedente() {
            // 1 diária SUV =280, franquia 100 km, rodou 250 km =>150 km *1.00 =150
            BigDecimal esperado = new BigDecimal("430.00");
            assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.SUV, NivelCliente.COMUM,
                    1, 250, 0, TipoSeguro.SEM_SEGURO, false));
        }

        @Test
        @Disabled("Exclusão do grupo: Oráculo incorreto: omitiu o desconto por duração de 5% para 3–6 diárias previsto na especificação. 480 × 0,95 + 600 = 1056,00.")
        void tarifa1_50AcimaDe300Excedente() {
            // 4 diárias ECONOMICO =480, franquia 400 km, rodou 800 km =>400 km *1.50 =600
            BigDecimal esperado = new BigDecimal("1080.00");
            assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM,
                    4, 800, 0, TipoSeguro.SEM_SEGURO, false));
        }
    }

    @Nested
    @DisplayName("Cálculo de seguro")
    class Seguro {

        @Test
        void semSeguroNenhumCusto() {
            BigDecimal esperado = new BigDecimal("180.00"); // 1 INTERMEDIARIO
            assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.INTERMEDIARIO, NivelCliente.COMUM,
                    1, 0, 0, TipoSeguro.SEM_SEGURO, false));
        }

        @Test
        void seguroBasicoCustoPorDiaria() {
            // 2 diárias ECONOMICO =240 + 2*25=50 =>290
            BigDecimal esperado = new BigDecimal("290.00");
            assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM,
                    2, 0, 0, TipoSeguro.BASICO, false));
        }

        @Test
        @Disabled("Exclusão do grupo: Oráculo incorreto: omitiu o desconto por duração de 5% para 3–6 diárias previsto na especificação. 840 × 0,95 + 135 = 933,00.")
        void seguroCompletoCustoPorDiaria() {
            // 3 diárias SUV =840 + 3*45=135 =>975
            BigDecimal esperado = new BigDecimal("975.00");
            assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.SUV, NivelCliente.COMUM,
                    3, 0, 0, TipoSeguro.COMPLETO, false));
        }
    }

    @Nested
    @DisplayName("Cálculo de atraso")
    class Atraso {

        @Test
        void atrasoAte1HoraIsento() {
            // 1 diária ECONOMICO =120, atraso 1h =>0
            BigDecimal esperado = new BigDecimal("120.00");
            assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM,
                    1, 0, 1, TipoSeguro.SEM_SEGURO, false));
        }

        @Test
        @Disabled("Exclusão do grupo: Oráculo incorreto: o atraso de 2–3 h cobra 20% da diária sem desconto por hora; 2 h → 2 × 36 = R$ 72. 180 + 72 = 252,00 (o nome do teste cita a regra, mas o cálculo não).")
        void atraso2HorasCusto20PorcentoPorHora() {
            // 1 diária INTERMEDIARIO =180, 20%*2 =36
            BigDecimal esperado = new BigDecimal("216.00");
            assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.INTERMEDIARIO, NivelCliente.COMUM,
                    1, 0, 2, TipoSeguro.SEM_SEGURO, false));
        }

        @Test
        void atraso3HorasCusto20PorcentoPorHora() {
            // 1 diária SUV =280, 20%*3 =168
            BigDecimal esperado = new BigDecimal("448.00");
            assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.SUV, NivelCliente.COMUM,
                    1, 0, 3, TipoSeguro.SEM_SEGURO, false));
        }

        @Test
        void atraso4HorasCustoUmaDiariaInteira() {
            // 2 diárias ECONOMICO =240, atraso 4h => +120
            BigDecimal esperado = new BigDecimal("360.00");
            assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM,
                    2, 0, 4, TipoSeguro.SEM_SEGURO, false));
        }
    }

    @Nested
    @DisplayName("Cenário completo")
    class CenarioCompleto {

        @Test
        void exemploComplexo() {
            // Categoria SUV (280), 8 diárias, nível OURO, sem atraso anterior
            // Valor bruto diárias = 2240
            // Desconto duração (10% para 8) = 224 -> 2016
            // Fidelidade OURO 10% (>=5) = 201.60 -> 1814.40
            // Franquia = 800 km, rodou 1200 km => excedente 400 km -> tarifa 1.50 => 600
            // Seguro COMPLETO = 8*45 = 360
            // Atraso 2h => 20% da diária *2 = 280*0.20*2 = 112
            // Total = 1814.40 + 600 + 360 + 112 = 2886.40
            BigDecimal esperado = new BigDecimal("2886.40");
            assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.SUV, NivelCliente.OURO,
                    8, 1200, 2, TipoSeguro.COMPLETO, false));
        }
    }
}