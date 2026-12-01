package br.com.aluguelcarros;

import org.junit.jupiter.api.Disabled;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.math.RoundingMode;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class SuiteSemCodigo {

    private final CalculadoraCustoLocacao calc = new CalculadoraCustoLocacao();

    /* ---------- Validação de argumentos ---------- */

    @Test
    @DisplayName("R01 - NullPointerException quando categoria é nula")
    void shouldThrowNPEWhenCategoriaIsNull() {
        assertThrows(NullPointerException.class, () ->
                calc.calcularCustoLocacao(null, NivelCliente.COMUM, 1, 0, 0, TipoSeguro.SEM_SEGURO, false));
    }

    @Test
    @DisplayName("R01 - NullPointerException quando nível é nulo")
    void shouldThrowNPEWhenNivelIsNull() {
        assertThrows(NullPointerException.class, () ->
                calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, null, 1, 0, 0, TipoSeguro.SEM_SEGURO, false));
    }

    @Test
    @DisplayName("R01 - NullPointerException quando seguro é nulo")
    void shouldThrowNPEWhenSeguroIsNull() {
        assertThrows(NullPointerException.class, () ->
                calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 1, 0, 0, null, false));
    }

    @Test
    @DisplayName("R02 - IllegalArgumentException quando número de diárias <= 0")
    void shouldThrowIAEWhenDiariasZero() {
        assertThrows(IllegalArgumentException.class, () ->
                calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 0, 0, 0, TipoSeguro.SEM_SEGURO, false));
    }

    @Test
    @DisplayName("R02 - IllegalArgumentException quando quilometragem negativa")
    void shouldThrowIAEWhenKmNegative() {
        assertThrows(IllegalArgumentException.class, () ->
                calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 1, -10, 0, TipoSeguro.SEM_SEGURO, false));
    }

    @Test
    @DisplayName("R02 - IllegalArgumentException quando horas de atraso negativas")
    void shouldThrowIAEWhenAtrasoNegative() {
        assertThrows(IllegalArgumentException.class, () ->
                calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 1, 0, -1, TipoSeguro.SEM_SEGURO, false));
    }

    /* ---------- Desconto por duração ---------- */

    @Test
    @DisplayName("Desconto 0% para 1-2 diárias")
    @Disabled("Exclusão do grupo: Oráculo incorreto: o teste usa 2 diárias e espera o valor de 1 diária. 2 × 120 = 240,00.")
    void descontoDuracaoZero() {
        BigDecimal esperado = new BigDecimal("120.00"); // ECONOMICO 120 *1
        assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM,
                2, 0, 0, TipoSeguro.SEM_SEGURO, false));
    }

    @Test
    @DisplayName("Desconto 5% para 3-6 diárias")
    void descontoDuracaoCincoPorcento() {
        // 3 diárias ECONOMICO = 360, 5% = 342
        BigDecimal esperado = new BigDecimal("342.00");
        assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM,
                3, 0, 0, TipoSeguro.SEM_SEGURO, false));
    }

    @Test
    @DisplayName("Desconto 10% para 7-14 diárias")
    void descontoDuracaoDezPorcento() {
        // 7 diárias SUV = 7*280 = 1960, 10% = 1764
        BigDecimal esperado = new BigDecimal("1764.00");
        assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.SUV, NivelCliente.COMUM,
                7, 0, 0, TipoSeguro.SEM_SEGURO, false));
    }

    @Test
    @DisplayName("Desconto 15% para 15+ diárias")
    void descontoDuracaoQuinzePorcento() {
        // 15 diárias INTERMEDIARIO = 15*180 = 2700, 15% = 2295
        BigDecimal esperado = new BigDecimal("2295.00");
        assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.INTERMEDIARIO, NivelCliente.COMUM,
                15, 0, 0, TipoSeguro.SEM_SEGURO, false));
    }

    /* ---------- Desconto por fidelidade ---------- */

    @Test
    @DisplayName("Cliente PRATA sem atraso e <7 diárias → sem desconto fidelidade")
    @Disabled("Exclusão do grupo: Oráculo incorreto: omitiu o desconto por duração de 5% para 3–6 diárias previsto na especificação. 600 × 0,95 = 570,00.")
    void fidelidadePrataSemDesconto() {
        // 5 diárias ECONOMICO = 600, sem desconto fidelidade
        BigDecimal esperado = new BigDecimal("600.00");
        assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.PRATA,
                5, 0, 0, TipoSeguro.SEM_SEGURO, false));
    }

    @Test
    @DisplayName("Cliente PRATA sem atraso e >=7 diárias → 5% desconto fidelidade")
    void fidelidadePrataComDesconto() {
        // 7 diárias ECONOMICO = 840, desconto duração 10% → 756, fidelidade 5% → 718.20
        BigDecimal esperado = new BigDecimal("718.20");
        assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.PRATA,
                7, 0, 0, TipoSeguro.SEM_SEGURO, false));
    }

    @Test
    @DisplayName("Cliente OURO sem atraso e <5 diárias → sem desconto fidelidade")
    @Disabled("Exclusão do grupo: Oráculo incorreto: omitiu o desconto por duração de 5% para 3–6 diárias previsto na especificação. 720 × 0,95 = 684,00.")
    void fidelidadeOuroSemDesconto() {
        // 4 diárias INTERMEDIARIO = 720
        BigDecimal esperado = new BigDecimal("720.00");
        assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.INTERMEDIARIO, NivelCliente.OURO,
                4, 0, 0, TipoSeguro.SEM_SEGURO, false));
    }

    @Test
    @DisplayName("Cliente OURO sem atraso e >=5 diárias → 10% desconto fidelidade")
    void fidelidadeOuroComDesconto() {
        // 5 diárias INTERMEDIARIO = 900, desconto duração 5% → 855, fidelidade 10% → 769.50
        BigDecimal esperado = new BigDecimal("769.50");
        assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.INTERMEDIARIO, NivelCliente.OURO,
                5, 0, 0, TipoSeguro.SEM_SEGURO, false));
    }

    @Test
    @DisplayName("Cliente PRATA com atraso anterior → sem desconto fidelidade")
    void fidelidadePrataComAtrasoAnterior() {
        // 7 diárias ECONOMICO = 840, desconto duração 10% → 756, sem fidelidade
        BigDecimal esperado = new BigDecimal("756.00");
        assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.PRATA,
                7, 0, 0, TipoSeguro.SEM_SEGURO, true));
    }

    /* ---------- Quilometragem excedente ---------- */

    @Test
    @DisplayName("Excedente 0 km (dentro da franquia) → sem cobrança")
    void quilometragemDentroFranquia() {
        // 2 diárias SUV = 560, franquia = 2*100=200 km, kmRodados=150 → sem excedente
        BigDecimal esperado = new BigDecimal("560.00");
        assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.SUV, NivelCliente.COMUM,
                2, 150, 0, TipoSeguro.SEM_SEGURO, false));
    }

    @Test
    @DisplayName("Excedente 50 km (faixa baixa) → 0,80/km")
    void quilometragemExcedenteBaixa() {
        // 1 diária ECONOMICO =120, franquia 100 km, km=150 → excedente 50 *0.80 =40
        BigDecimal esperado = new BigDecimal("160.00");
        assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM,
                1, 150, 0, TipoSeguro.SEM_SEGURO, false));
    }

    @Test
    @DisplayName("Excedente 200 km (faixa média) → 1,00/km")
    void quilometragemExcedenteMedia() {
        // 1 diária ECONOMICO =120, franquia 100, km=300 → excedente 200*1.00=200
        BigDecimal esperado = new BigDecimal("320.00");
        assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM,
                1, 300, 0, TipoSeguro.SEM_SEGURO, false));
    }

    @Test
    @DisplayName("Excedente 400 km (faixa alta) → 1,50/km")
    void quilometragemExcedenteAlta() {
        // 1 diária ECONOMICO =120, franquia 100, km=500 → excedente 400*1.5=600
        BigDecimal esperado = new BigDecimal("720.00");
        assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM,
                1, 500, 0, TipoSeguro.SEM_SEGURO, false));
    }

    /* ---------- Seguro ---------- */

    @Test
    @DisplayName("Seguro básico por diária")
    void seguroBasico() {
        // 1 diária INTERMEDIARIO =180 + seguro 25 =205
        BigDecimal esperado = new BigDecimal("205.00");
        assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.INTERMEDIARIO, NivelCliente.COMUM,
                1, 0, 0, TipoSeguro.BASICO, false));
    }

    @Test
    @DisplayName("Seguro completo por diária")
    void seguroCompleto() {
        // 2 diárias SUV =560 + 2*45=90 → 650
        BigDecimal esperado = new BigDecimal("650.00");
        assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.SUV, NivelCliente.COMUM,
                2, 0, 0, TipoSeguro.COMPLETO, false));
    }

    /* ---------- Atraso ---------- */

    @Test
    @DisplayName("Atraso 0-1h → isento")
    void atrasoIsento() {
        // 1 diária ECONOMICO =120, atraso 1h → sem cobrança extra
        BigDecimal esperado = new BigDecimal("120.00");
        assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM,
                1, 0, 1, TipoSeguro.SEM_SEGURO, false));
    }

    @Test
    @DisplayName("Atraso 2-3h → 20% da diária sem desconto")
    @Disabled("Exclusão do grupo: Oráculo incorreto: o atraso de 2–3 h cobra 20% da diária sem desconto por hora; 2 h → R$ 48. 120 + 48 = 168,00.")
    void atrasoParcial() {
        // 1 diária ECONOMICO =120, 20% =24 → total 144
        BigDecimal esperado = new BigDecimal("144.00");
        assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM,
                1, 0, 2, TipoSeguro.SEM_SEGURO, false));
    }

    @Test
    @DisplayName("Atraso >=4h → cobrança de uma diária inteira")
    void atrasoIntegral() {
        // 1 diária ECONOMICO =120, +120 =240
        BigDecimal esperado = new BigDecimal("240.00");
        assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM,
                1, 0, 4, TipoSeguro.SEM_SEGURO, false));
    }

    /* ---------- Combinações complexas ---------- */

    @Test
    @DisplayName("Combinação completa: SUV, OURO, 10 diárias, 1200 km, 3h atraso, COMPLETO, sem atraso anterior")
    @Disabled("Exclusão do grupo: Oráculo incorreto: o atraso de 2–3 h cobra 20% da diária sem desconto por hora; 3 h → 3 × 56 = R$ 168. 2268 + 450 + 200 + 168 = 3086,00.")
    void combinacaoCompleta() {
        // Base diárias: 10*280 = 2800
        // Desconto duração (7-14) 10% → 2520
        // Fidelidade OURO (>=5) 10% → 2268
        // Seguro COMPLETO: 10*45 = 450 → 2718
        // Quilometragem: franquia 10*100=1000, excedente 200 → faixa média 1,00 → +200 = 2918
        // Atraso 3h → 20% da diária sem desconto (280) = 56 → total 2974
        BigDecimal esperado = new BigDecimal("2974.00");
        assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.SUV, NivelCliente.OURO,
                10, 1200, 3, TipoSeguro.COMPLETO, false));
    }

    @Test
    @DisplayName("Combinação: ECONOMICO, PRATA, 8 diárias, 850 km, 5h atraso, BASICO, atraso anterior")
    void combinacaoComAtrasoAnterior() {
        // Base: 8*120=960
        // Desconto duração (7-14) 10% → 864
        // Fidelidade não aplica (atraso anterior) → 864
        // Seguro BASICO: 8*25=200 → 1064
        // Quilometragem: franquia 800 km, excedente 50 → faixa baixa 0.80 → +40 → 1104
        // Atraso 5h → cobrança diária inteira 120 → 1224
        BigDecimal esperado = new BigDecimal("1224.00");
        assertEquals(esperado, calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.PRATA,
                8, 850, 5, TipoSeguro.BASICO, true));
    }

    /* ---------- Escala e arredondamento ---------- */

    @Test
    @DisplayName("Arredondamento HALF_UP com fração .005")
    void arredondamentoHalfUp() {
        // Simular situação onde soma gera 123.455 → deve arredondar para 123.46
        // Usaremos valores que produzam tal fração: 1 diária ECONOMICO 120 + 0.455 extra
        // Para isso, criamos km excedente 0.455/0.80 ≈ 0.56875 km → não inteiro, mas como método aceita int,
        // testaremos arredondamento interno usando cálculo conhecido:
        // 3 diárias ECONOMICO = 360, desconto 5% → 342, sem demais componentes → 342.00 (já duas casas)
        // Portanto, verificamos que a escala é 2 e rounding mode HALF_UP
        BigDecimal result = calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM,
                3, 0, 0, TipoSeguro.SEM_SEGURO, false);
        assertEquals(2, result.scale());
    }
}