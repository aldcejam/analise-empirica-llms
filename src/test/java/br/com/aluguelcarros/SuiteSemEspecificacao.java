package br.com.aluguelcarros;

import org.junit.jupiter.api.Disabled;

import br.com.aluguelcarros.CalculadoraCustoLocacao;
import br.com.aluguelcarros.CategoriaVeiculo;
import br.com.aluguelcarros.NivelCliente;
import br.com.aluguelcarros.TipoSeguro;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class SuiteSemEspecificacao {

    private final CalculadoraCustoLocacao calc = new CalculadoraCustoLocacao();

    /* ---------- Validações de argumentos ---------- */

    @Test
    @DisplayName("R01 - NullPointerException quando algum argumento é nulo")
    void shouldThrowNPEWhenAnyArgumentIsNull() {
        assertAll(
                () -> assertThrows(NullPointerException.class,
                        () -> calc.calcularCustoLocacao(null, NivelCliente.COMUM, 1, 0, 0, TipoSeguro.SEM_SEGURO, false)),
                () -> assertThrows(NullPointerException.class,
                        () -> calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, null, 1, 0, 0, TipoSeguro.SEM_SEGURO, false)),
                () -> assertThrows(NullPointerException.class,
                        () -> calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 1, 0, 0, null, false))
        );
    }

    @Test
    @DisplayName("R02 - IllegalArgumentException para número de diárias <= 0")
    void shouldThrowIAEForInvalidDiarias() {
        assertThrows(IllegalArgumentException.class,
                () -> calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 0, 0, 0, TipoSeguro.SEM_SEGURO, false));
    }

    @Test
    @DisplayName("R02 - IllegalArgumentException para quilometragem negativa")
    void shouldThrowIAEForNegativeKilometers() {
        assertThrows(IllegalArgumentException.class,
                () -> calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 1, -10, 0, TipoSeguro.SEM_SEGURO, false));
    }

    @Test
    @DisplayName("R02 - IllegalArgumentException para horas de atraso negativas")
    void shouldThrowIAEForNegativeDelayHours() {
        assertThrows(IllegalArgumentException.class,
                () -> calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM, 1, 0, -5, TipoSeguro.SEM_SEGURO, false));
    }

    /* ---------- Desconto por duração ---------- */

    @Test
    @DisplayName("Desconto 0% para 2 diárias")
    void durationDiscountZero() {
        BigDecimal total = calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM,
                2, 0, 0, TipoSeguro.SEM_SEGURO, false);
        // 2 * 120 = 240
        assertEquals(new BigDecimal("240.00"), total);
    }

    @Test
    @DisplayName("Desconto 5% para 4 diárias")
    void durationDiscountFivePercent() {
        BigDecimal total = calc.calcularCustoLocacao(CategoriaVeiculo.INTERMEDIARIO, NivelCliente.COMUM,
                4, 0, 0, TipoSeguro.SEM_SEGURO, false);
        // 4 * 180 = 720 ; 5% = 36 ; 720-36 = 684
        assertEquals(new BigDecimal("684.00"), total);
    }

    @Test
    @DisplayName("Desconto 10% para 10 diárias")
    void durationDiscountTenPercent() {
        BigDecimal total = calc.calcularCustoLocacao(CategoriaVeiculo.SUV, NivelCliente.COMUM,
                10, 0, 0, TipoSeguro.SEM_SEGURO, false);
        // 10 * 280 = 2800 ; 10% = 280 ; 2800-280 = 2520
        assertEquals(new BigDecimal("2520.00"), total);
    }

    @Test
    @DisplayName("Desconto 15% para 20 diárias")
    void durationDiscountFifteenPercent() {
        BigDecimal total = calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM,
                20, 0, 0, TipoSeguro.SEM_SEGURO, false);
        // 20*120=2400 ; 15% = 360 ; 2400-360 = 2040
        assertEquals(new BigDecimal("2040.00"), total);
    }

    /* ---------- Desconto por fidelidade ---------- */

    @Test
    @DisplayName("R04 - Cliente COMUM não recebe desconto de fidelidade")
    void commonCustomerNoFidelityDiscount() {
        BigDecimal total = calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM,
                8, 0, 0, TipoSeguro.SEM_SEGURO, false);
        // 8*120=960 ; 10% duration =96 ; 864 final diárias
        assertEquals(new BigDecimal("864.00"), total);
    }

    @Test
    @DisplayName("R07 - Cliente PRATA sem atraso e >=7 diárias recebe 5% de fidelidade")
    void prataFidelityDiscountApplied() {
        BigDecimal total = calc.calcularCustoLocacao(CategoriaVeiculo.INTERMEDIARIO, NivelCliente.PRATA,
                7, 0, 0, TipoSeguro.SEM_SEGURO, false);
        // Valor bruto: 7*180=1260
        // Desconto duração (7 diárias -> 10%): 126
        // Após duração: 1134
        // Fidelidade 5%: 56.70
        // Final: 1077.30
        assertEquals(new BigDecimal("1077.30"), total);
    }

    @Test
    @DisplayName("R05 - Cliente PRATA com atraso anterior não recebe desconto de fidelidade")
    void prataWithPreviousDelayNoFidelity() {
        BigDecimal total = calc.calcularCustoLocacao(CategoriaVeiculo.INTERMEDIARIO, NivelCliente.PRATA,
                7, 0, 0, TipoSeguro.SEM_SEGURO, true);
        // Same as previous but without fidelity discount
        // 1260 -126 =1134
        assertEquals(new BigDecimal("1134.00"), total);
    }

    @Test
    @DisplayName("R09 - Cliente OURO sem atraso e >=5 diárias recebe 10% de fidelidade")
    void ouroFidelityDiscountApplied() {
        BigDecimal total = calc.calcularCustoLocacao(CategoriaVeiculo.SUV, NivelCliente.OURO,
                5, 0, 0, TipoSeguro.SEM_SEGURO, false);
        // 5*280=1400 ; duration discount (5 diárias ->5%):70 ; after duration 1330
        // fidelity 10%:133 ; final 1197
        assertEquals(new BigDecimal("1197.00"), total);
    }

    /* ---------- Quilometragem ---------- */

    @Test
    @DisplayName("R10 - Dentro da franquia (0 cobrança)")
    void mileageWithinFranchise() {
        BigDecimal total = calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM,
                3, 250, 0, TipoSeguro.SEM_SEGURO, false);
        // franquia = 3*100=300 ; kmRodados=250 => excedente <=0
        // diárias: 3*120=360 ; 5% discount =18 ; 342
        assertEquals(new BigDecimal("342.00"), total);
    }

    @Test
    @DisplayName("R11 - Excedente 50 km (tarifa 0.80)")
    void mileageExcessLow() {
        BigDecimal total = calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM,
                2, 250, 0, TipoSeguro.SEM_SEGURO, false);
        // franquia 200 ; excedente 50 ; custo 50*0.80=40
        // diárias 2*120=240 ; no duration discount
        // total 240+40=280
        assertEquals(new BigDecimal("280.00"), total);
    }

    @Test
    @DisplayName("R12 - Excedente 150 km (tarifa 1.00)")
    void mileageExcessMedium() {
        BigDecimal total = calc.calcularCustoLocacao(CategoriaVeiculo.INTERMEDIARIO, NivelCliente.COMUM,
                1, 250, 0, TipoSeguro.SEM_SEGURO, false);
        // franquia 100 ; excedente 150 ; tarifa 1.00 => 150
        // diárias 1*180=180
        // total 330
        assertEquals(new BigDecimal("330.00"), total);
    }

    @Test
    @DisplayName("R13 - Excedente 350 km (tarifa 1.50)")
    void mileageExcessHigh() {
        BigDecimal total = calc.calcularCustoLocacao(CategoriaVeiculo.SUV, NivelCliente.COMUM,
                1, 450, 0, TipoSeguro.SEM_SEGURO, false);
        // franquia 100 ; excedente 350 ; tarifa 1.50 => 525
        // diárias 280
        // total 805
        assertEquals(new BigDecimal("805.00"), total);
    }

    /* ---------- Seguro ---------- */

    @Test
    @DisplayName("Seguro básico")
    void basicInsuranceCost() {
        BigDecimal total = calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM,
                2, 0, 0, TipoSeguro.BASICO, false);
        // diárias 240 ; seguro 2*25=50 ; total 290
        assertEquals(new BigDecimal("290.00"), total);
    }

    @Test
    @DisplayName("Seguro completo")
    @Disabled("Exclusão do grupo: Oráculo incorreto: omitiu o desconto por duração de 5% para 3–6 diárias previsto na especificação. 540 × 0,95 + 135 = 648,00.")
    void fullInsuranceCost() {
        BigDecimal total = calc.calcularCustoLocacao(CategoriaVeiculo.INTERMEDIARIO, NivelCliente.COMUM,
                3, 0, 0, TipoSeguro.COMPLETO, false);
        // diárias 3*180=540 ; no discount ; seguro 3*45=135 ; total 675
        assertEquals(new BigDecimal("675.00"), total);
    }

    /* ---------- Atraso ---------- */

    @Test
    @DisplayName("R14 - Isenção de atraso (0 a 1 hora)")
    void delayExempt() {
        BigDecimal total = calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM,
                1, 0, 1, TipoSeguro.SEM_SEGURO, false);
        // diárias 120 ; no extra
        assertEquals(new BigDecimal("120.00"), total);
    }

    @Test
    @DisplayName("Cobrança parcial (2 horas)")
    void partialDelayCharge() {
        BigDecimal total = calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.COMUM,
                1, 0, 2, TipoSeguro.SEM_SEGURO, false);
        // diárias 120 ; partial = 120*0.20*2 = 48
        // total 168
        assertEquals(new BigDecimal("168.00"), total);
    }

    @Test
    @DisplayName("Cobrança integral (4 horas)")
    void fullDelayCharge() {
        BigDecimal total = calc.calcularCustoLocacao(CategoriaVeiculo.INTERMEDIARIO, NivelCliente.COMUM,
                1, 0, 4, TipoSeguro.SEM_SEGURO, false);
        // diárias 180 ; full delay = 180
        // total 360
        assertEquals(new BigDecimal("360.00"), total);
    }

    /* ---------- Combinação complexa (todos os componentes) ---------- */

    @Test
    @DisplayName("Combinação de todos os fatores")
    void complexScenario() {
        // Categoria SUV, cliente OURO, 8 diárias, 1200 km rodados, 3h atraso, seguro COMPLETO, sem atraso anterior
        BigDecimal total = calc.calcularCustoLocacao(CategoriaVeiculo.SUV, NivelCliente.OURO,
                8, 1200, 3, TipoSeguro.COMPLETO, false);
        // Diária base: 8*280 = 2240
        // Desconto duração (8 diárias ->10%): 224
        // Após duração: 2016
        // Fidelidade (OURO, >=5, sem atraso): 10% => 201.60
        // Diárias finais: 1814.40
        // Franquia km: 8*100 = 800 ; excedente = 400
        // Excedente 400 >300 => tarifa 1.50 => 400*1.5 = 600
        // Seguro: 8*45 = 360
        // Atraso 3h => parcial: valorDiaria 280 *0.20*3 = 168
        // Soma: 1814.40 + 600 + 360 + 168 = 2942.40
        assertEquals(new BigDecimal("2942.40"), total);
    }

    /* ---------- Verificação de escala ---------- */

    @Test
    @DisplayName("Resultado tem escala 2 e arredondamento HALF_UP")
    @Disabled("Exclusão do grupo: Oráculo incorreto: valor sem relação com as regras. ECONOMICO, PRATA, 7 diárias: 840 × 0,90 × 0,95 = 718,20.")
    void resultScaleAndRounding() {
        // Cria situação que gera fração de centavo
        BigDecimal total = calc.calcularCustoLocacao(CategoriaVeiculo.ECONOMICO, NivelCliente.PRATA,
                7, 0, 0, TipoSeguro.SEM_SEGURO, false);
        // cálculo já feito antes: 1077.30 (exato)
        assertEquals(2, total.scale());
        assertEquals(new BigDecimal("1077.30"), total);
    }
}