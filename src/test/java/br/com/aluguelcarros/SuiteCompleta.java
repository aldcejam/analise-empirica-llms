package br.com.aluguelcarros;

import org.junit.jupiter.api.Disabled;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.math.RoundingMode;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class SuiteCompleta {

    private CalculadoraCustoLocacao calculadora;

    @BeforeEach
    void setUp() {
        calculadora = new CalculadoraCustoLocacao();
    }

    // ---------- validações de argumentos ----------
    @Test
    @DisplayName("NullPointerException quando categoria é nula")
    void deveLancarNPESeCategoriaNula() {
        assertThrows(NullPointerException.class,
                () -> calculadora.calcularCustoLocacao(null, NivelCliente.COMUM, 1, 0, 0, TipoSeguro.SEM_SEGURO, false));
    }

    @Test
    @DisplayName("NullPointerException quando nivelCliente é nulo")
    void deveLancarNPESeNivelClienteNulo() {
        assertThrows(NullPointerException.class,
                () -> calculadora.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, null, 1, 0, 0, TipoSeguro.SEM_SEGURO, false));
    }

    @Test
    @DisplayName("NullPointerException quando tipoSeguro é nulo")
    void deveLancarNPESeTipoSeguroNulo() {
        assertThrows(NullPointerException.class,
                () -> calculadora.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 1, 0, 0, null, false));
    }

    @Test
    @DisplayName("IllegalArgumentException quando numeroDiarias <= 0")
    void deveLancarIAESeDiariasInvalidas() {
        assertThrows(IllegalArgumentException.class,
                () -> calculadora.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 0, 0, 0, TipoSeguro.SEM_SEGURO, false));
    }

    @Test
    @DisplayName("IllegalArgumentException quando quilometrosRodados < 0")
    void deveLancarIAESeQuilometragemNegativa() {
        assertThrows(IllegalArgumentException.class,
                () -> calculadora.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 1, -10, 0, TipoSeguro.SEM_SEGURO, false));
    }

    @Test
    @DisplayName("IllegalArgumentException quando horasAtraso < 0")
    void deveLancarIAESeAtrasoNegativo() {
        assertThrows(IllegalArgumentException.class,
                () -> calculadora.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 1, 0, -1, TipoSeguro.SEM_SEGURO, false));
    }

    // ---------- descontos por duração ----------
    @Nested
    @DisplayName("Desconto por duração")
    class DescontoDuracao {

        @Test
        @DisplayName("Sem desconto (1 a 2 diárias)")
        void semDesconto() {
            BigDecimal total = calculadora.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 2, 0, 0,
                    TipoSeguro.SEM_SEGURO, false);
            // 2 * 120 = 240
            assertEquals(new BigDecimal("240.00"), total);
        }

        @Test
        @DisplayName("Desconto 5% (3 a 6 diárias)")
        void desconto5Porcento() {
            BigDecimal total = calculadora.calcularCustoLocacao(CategoriaVeiculo.INTERMEDIARIO, NivelCliente.COMUM, 4, 0, 0,
                    TipoSeguro.SEM_SEGURO, false);
            // bruto 4*180=720 ; 5% = 36 ; final 684
            assertEquals(new BigDecimal("684.00"), total);
        }

        @Test
        @DisplayName("Desconto 10% (7 a 14 diárias)")
        void desconto10Porcento() {
            BigDecimal total = calculadora.calcularCustoLocacao(CategoriaVeiculo.SUV, NivelCliente.COMUM, 10, 0, 0,
                    TipoSeguro.SEM_SEGURO, false);
            // bruto 10*280=2800 ; 10% = 280 ; final 2520
            assertEquals(new BigDecimal("2520.00"), total);
        }

        @Test
        @DisplayName("Desconto 15% (15 ou mais diárias)")
        void desconto15Porcento() {
            BigDecimal total = calculadora.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 15, 0, 0,
                    TipoSeguro.SEM_SEGURO, false);
            // bruto 15*120=1800 ; 15% = 270 ; final 1530
            assertEquals(new BigDecimal("1530.00"), total);
        }
    }

    // ---------- desconto fidelidade ----------
    @Nested
    @DisplayName("Desconto fidelidade")
    class DescontoFidelidade {

        @Test
        @DisplayName("Cliente PRATA sem atraso anterior e >=7 diárias recebe 5%")
        void prataComDesconto() {
            BigDecimal total = calculadora.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.PRATA, 7, 0, 0,
                    TipoSeguro.SEM_SEGURO, false);
            // bruto 7*120=840 ; duracao 0% (<=2? no, <=6? no, <=14 =>10%?) actually 7 diárias => 10% duracao =84 => 756
            // fidelidade 5% sobre 756 = 37.80 => 718.20
            assertEquals(new BigDecimal("718.20"), total);
        }

        @Test
        @DisplayName("Cliente PRATA com atraso anterior não recebe desconto fidelidade")
        void prataSemDescontoPorAtrasoAnterior() {
            BigDecimal total = calculadora.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.PRATA, 7, 0, 0,
                    TipoSeguro.SEM_SEGURO, true);
            // mesmo cálculo sem fidelidade
            // bruto 840 ; duracao 10% => 756 ; fidelidade 0 => 756
            assertEquals(new BigDecimal("756.00"), total);
        }

        @Test
        @DisplayName("Cliente OURO sem atraso anterior e >=5 diárias recebe 10%")
        void ouroComDesconto() {
            BigDecimal total = calculadora.calcularCustoLocacao(CategoriaVeiculo.INTERMEDIARIO, NivelCliente.OURO, 5, 0, 0,
                    TipoSeguro.SEM_SEGURO, false);
            // bruto 5*180=900 ; duracao 5% (<=6) => 45 => 855
            // fidelidade 10% of 855 = 85.50 => 769.50
            assertEquals(new BigDecimal("769.50"), total);
        }

        @Test
        @DisplayName("Cliente OURO com menos de 5 diárias não recebe desconto fidelidade")
        void ouroSemDescontoPorDuracaoInsuficiente() {
            BigDecimal total = calculadora.calcularCustoLocacao(CategoriaVeiculo.INTERMEDIARIO, NivelCliente.OURO, 4, 0, 0,
                    TipoSeguro.SEM_SEGURO, false);
            // bruto 720 ; duracao 5% => 36 => 684 ; fidelidade 0
            assertEquals(new BigDecimal("684.00"), total);
        }

        @Test
        @DisplayName("Cliente COMUM nunca recebe desconto fidelidade")
        void comumSemDesconto() {
            BigDecimal total = calculadora.calcularCustoLocacao(CategoriaVeiculo.SUV, NivelCliente.COMUM, 10, 0, 0,
                    TipoSeguro.SEM_SEGURO, false);
            // bruto 2800 ; duracao 10% => 2520 ; fidelidade 0
            assertEquals(new BigDecimal("2520.00"), total);
        }
    }

    // ---------- quilometragem ----------
    @Nested
    @DisplayName("Custo de quilometragem")
    class Quilometragem {

        @Test
        @DisplayName("Dentro da franquia não cobra")
        void dentroDaFranquia() {
            BigDecimal total = calculadora.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 3, 300, 0,
                    TipoSeguro.SEM_SEGURO, false);
            // franquia = 3*100=300 => excedente 0
            // diarias 3*120=360 ; sem desconto (<=2? no, <=6 =>5%) => 360-18=342
            assertEquals(new BigDecimal("342.00"), total);
        }

        @Test
        @DisplayName("Excedente 50 km cobra 0,80/km")
        void excedenteBaixo() {
            BigDecimal total = calculadora.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 2, 250, 0,
                    TipoSeguro.SEM_SEGURO, false);
            // franquia 200, excedente 50 *0.80 =40
            // diarias 2*120=240 ; sem desconto =>240
            // total 280
            assertEquals(new BigDecimal("280.00"), total);
        }

        @Test
        @DisplayName("Excedente 150 km cobra 1,00/km")
        void excedenteMedio() {
            BigDecimal total = calculadora.calcularCustoLocacao(CategoriaVeiculo.INTERMEDIARIO, NivelCliente.COMUM, 1, 250, 0,
                    TipoSeguro.SEM_SEGURO, false);
            // franquia 100, excedente 150 *1.00 =150
            // diarias 180
            // total 330
            assertEquals(new BigDecimal("330.00"), total);
        }

        @Test
        @DisplayName("Excedente 400 km cobra 1,50/km")
        void excedenteAlto() {
            BigDecimal total = calculadora.calcularCustoLocacao(CategoriaVeiculo.SUV, NivelCliente.COMUM, 1, 500, 0,
                    TipoSeguro.SEM_SEGURO, false);
            // franquia 100, excedente 400 *1.5 =600
            // diarias 280
            // total 880
            assertEquals(new BigDecimal("880.00"), total);
        }
    }

    // ---------- seguro ----------
    @Nested
    @DisplayName("Custo de seguro")
    class Seguro {

        @Test
        @DisplayName("Sem seguro não adiciona custo")
        void semSeguro() {
            BigDecimal total = calculadora.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 1, 0, 0,
                    TipoSeguro.SEM_SEGURO, false);
            assertEquals(new BigDecimal("120.00"), total);
        }

        @Test
        @DisplayName("Seguro básico adiciona 25 por diária")
        void seguroBasico() {
            BigDecimal total = calculadora.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 2, 0, 0,
                    TipoSeguro.BASICO, false);
            // diarias 240 ; seguro 2*25=50 => 290
            assertEquals(new BigDecimal("290.00"), total);
        }

        @Test
        @DisplayName("Seguro completo adiciona 45 por diária")
        void seguroCompleto() {
            BigDecimal total = calculadora.calcularCustoLocacao(CategoriaVeiculo.INTERMEDIARIO, NivelCliente.COMUM, 3, 0, 0,
                    TipoSeguro.COMPLETO, false);
            // diarias 3*180=540 ; sem desconto (<=2? no, <=6 =>5%) => 540-27=513
            // seguro 3*45=135 => 648
            assertEquals(new BigDecimal("648.00"), total);
        }
    }

    // ---------- atraso ----------
    @Nested
    @DisplayName("Custo de atraso")
    class Atraso {

        @Test
        @DisplayName("0 a 1 hora isento")
        void isentoAtraso() {
            BigDecimal total = calculadora.calcularCustoLocacao(CategoriaVeiculo.SUV, NivelCliente.COMUM, 1, 0, 1,
                    TipoSeguro.SEM_SEGURO, false);
            assertEquals(new BigDecimal("280.00"), total);
        }

        @Test
        @DisplayName("2 a 3 horas cobra 20% da diária por hora")
        void atrasoParcial() {
            BigDecimal total = calculadora.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 1, 0, 3,
                    TipoSeguro.SEM_SEGURO, false);
            // diarias 120 ; atraso 3 * (120*0.20)=72 => 192
            assertEquals(new BigDecimal("192.00"), total);
        }

        @Test
        @DisplayName("4 horas ou mais cobra diária inteira")
        @Disabled("Exclusão do grupo: Oráculo incorreto: aplicou 5% de desconto a 2 diárias, faixa sem desconto (1–2). 360 + 180 de atraso integral = 540,00.")
        void atrasoIntegral() {
            BigDecimal total = calculadora.calcularCustoLocacao(CategoriaVeiculo.INTERMEDIARIO, NivelCliente.COMUM, 2, 0, 5,
                    TipoSeguro.SEM_SEGURO, false);
            // diarias 2*180=360 ; sem desconto (<=2? no, <=6 =>5%) => 360-18=342
            // atraso integral = valorDiaria (180) (não tem desconto)
            // total 342+180=522
            assertEquals(new BigDecimal("522.00"), total);
        }
    }

    // ---------- combinação complexa ----------
    @Test
    @DisplayName("Cálculo completo com todos os componentes")
    void calculoCompleto() {
        // Categoria SUV, cliente OURO sem atraso anterior, 12 diárias, 1500 km rodados,
        // 2 horas de atraso, seguro COMPLETO
        BigDecimal total = calculadora.calcularCustoLocacao(
                CategoriaVeiculo.SUV,
                NivelCliente.OURO,
                12,
                1500,
                2,
                TipoSeguro.COMPLETO,
                false);

        // Diária bruta: 12*280 = 3360
        // Desconto duração (7-14) 10% => 336
        // Após desconto: 3024
        // Fidelidade OURO (>=5) 10% => 302.40
        // Diárias finais: 2721.60
        // Franquia km: 12*100 = 1200, excedente = 300
        // Excedente 300 km => tarifa 1.00 => 300
        // Seguro: 12*45 = 540
        // Atraso 2h => 20% da diária *2 = 280*0.20*2 = 112
        // Soma: 2721.60 + 300 + 540 + 112 = 3673.60
        assertEquals(new BigDecimal("3673.60"), total);
    }

    // ---------- teste de escala ----------
    @Test
    @DisplayName("Resultado tem escala 2 e arredondamento HALF_UP")
    void verificaEscalaEArredondamento() {
        BigDecimal total = calculadora.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 3, 250, 2,
                TipoSeguro.BASICO, false);
        // cálculo rápido para obter valor com casas decimais
        assertEquals(2, total.scale());
        // Verifica arredondamento: criar situação que gere fração .005
        BigDecimal totalArredondado = calculadora.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 1, 101, 0,
                TipoSeguro.SEM_SEGURO, false);
        // 101 km -> franquia 100, excedente 1 km *0.80 = 0.80
        // diárias 120
        // total 120.80
        assertEquals(new BigDecimal("120.80"), totalArredondado);
    }
}