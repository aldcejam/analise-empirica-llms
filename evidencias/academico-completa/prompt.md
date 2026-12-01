Você é especialista em testes unitários Java com JUnit 5. Use o material fornecido para projetar os casos de teste, escolher as entradas e determinar os resultados ou exceções esperados. Responda somente com o código Java completo da suíte JUnit 5, incluindo o pacote e os imports necessários. Entregue o código em texto puro, sem cercas de Markdown nem explicações.

# Consolidação parcial acadêmica

## API pública

Classe `ConsolidacaoParcial` no pacote `br.com.academico`.

```java
public static SituacaoAcademica consolidarParcialmente(
    Float nota1, Float nota2, Float nota3, Integer frequencia)
```

O enum de retorno `SituacaoAcademica` contém `REMF`, `REPF`, `REP`, `APR`, `APRN` e `REC`.

## Código

`src/main/java/br/com/academico/ConsolidacaoParcial.java`

```java
package br.com.academico;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public class ConsolidacaoParcial {
    public static SituacaoAcademica consolidarParcialmente(
            Float nota1, Float nota2, Float nota3, Integer frequencia) {
        Objects.requireNonNull(frequencia, "frequencia");
        if (frequencia < 0 || frequencia > 100) {
            throw new IllegalArgumentException("Frequência deve estar entre 0 e 100");
        }

        BigDecimal primeira = arredondarNota(nota1);
        BigDecimal segunda = arredondarNota(nota2);
        BigDecimal terceira = arredondarNota(nota3);
        BigDecimal media = primeira.add(segunda).add(terceira)
                .divide(BigDecimal.valueOf(3), 1, RoundingMode.HALF_UP);

        if (media.compareTo(BigDecimal.valueOf(3)) < 0) {
            return frequencia < 75 ? SituacaoAcademica.REMF : SituacaoAcademica.REP;
        }
        if (frequencia < 75) {
            return SituacaoAcademica.REPF;
        }
        if (media.compareTo(BigDecimal.valueOf(7)) >= 0) {
            return SituacaoAcademica.APR;
        }
        BigDecimal menorNota = primeira.min(segunda).min(terceira);
        if (media.compareTo(BigDecimal.valueOf(5)) >= 0 && menorNota.compareTo(BigDecimal.valueOf(3)) >= 0) {
            return SituacaoAcademica.APRN;
        }
        return SituacaoAcademica.REC;
    }

    private static BigDecimal arredondarNota(Float nota) {
        Objects.requireNonNull(nota, "nota");
        if (!Float.isFinite(nota) || nota < 0 || nota > 10) {
            throw new IllegalArgumentException("Nota deve ser finita e estar entre 0 e 10");
        }
        return new BigDecimal(nota.toString()).setScale(1, RoundingMode.HALF_UP);
    }
}
```

`src/main/java/br/com/academico/SituacaoAcademica.java`

```java
package br.com.academico;

public enum SituacaoAcademica {
    REPF, REP, REC, APR, APRN, REMF
}
```

## Especificação

### Entradas válidas

As três notas devem ser finitas e pertencer a [0, 10]. A frequência, em porcentagem inteira já calculada sobre a base aplicável, deve pertencer a [0, 100].

### Resultados e exceções

Cada nota é arredondada para uma casa decimal com `HALF_UP`. A média aritmética dessas três notas também é arredondada para uma casa decimal com `HALF_UP`. As decisões usam os valores arredondados.

| Condição | `SituacaoAcademica` |
|---|---|
| Frequência abaixo de 75% e média menor que 3 | `REMF` — reprovado por média e faltas |
| Frequência abaixo de 75% e média de pelo menos 3 | `REPF` — reprovado por faltas |
| Frequência de pelo menos 75% e média menor que 3 | `REP` — reprovado por média |
| Frequência de pelo menos 75% e média de pelo menos 7 | `APR` — aprovado por média |
| Frequência de pelo menos 75%, média de 5 até abaixo de 7 e todas as notas de pelo menos 3 | `APRN` — aprovado por notas |
| Frequência de pelo menos 75% e demais casos com média de pelo menos 3 | `REC` — em recuperação |

Para entradas com um único argumento inválido, nulos provocam `NullPointerException` e valores fora do domínio, incluindo notas não finitas, provocam `IllegalArgumentException`.

## Análise

# Critérios de teste — academico
 


### Análise caixa-preta do grupo


#### Classes de equivalência


| Parâmetro ou regra | Classe de equivalência | Domínio ou condição |
|---|---|---|
| Notas | Válidas | Valores finitos entre 0 e 10, inclusive |
| Notas | Abaixo do mínimo | Valores menores que 0 |
| Notas | Acima do máximo | Valores maiores que 10 |
| Notas | Nulas | null |
| Notas | Não numéricas | NaN |
| Notas | Infinitas | Infinito positivo ou negativo |
| Frequência | Nula | null |
| Frequência | Abaixo do mínimo | Inteiros menores que 0 |
| Frequência | Acima do máximo | Inteiros maiores que 100 |
| Frequência | Insuficiente | Inteiros de 0 a 74 |
| Frequência | Suficiente | Inteiros de 75 a 100 |
| Média arredondada | Insuficiente | Média menor que 3 |
| Média arredondada | Recuperação | Média maior ou igual a 3 e menor que 5 |
| Média arredondada | Aprovação condicionada | Média maior ou igual a 5 e menor que 7 |
| Média arredondada | Aprovação direta | Média maior ou igual a 7 |
| Notas arredondadas | Todas suficientes | Todas as notas maiores ou iguais a 3 |
| Notas arredondadas | Alguma insuficiente | Pelo menos uma nota menor que 3 |
| Arredondamento | Valor exato | Valor já representável com uma casa decimal |
| Arredondamento | Para baixo | Parte descartada inferior à metade de um décimo |
| Arredondamento | Para cima | Parte descartada igual ou superior à metade de um décimo |

#### Valores-limite


| Parâmetro ou regra | Valor-limite | Classes separadas e inclusão do limite |
|---|---|---|
| Notas | 0 | Valores menores que 0 são inválidos. Zero é válido. |
| Notas | 10 | Até 10 é válido. Valores superiores são inválidos. |
| Frequência | 0% | Frequências negativas são inválidas. Zero é válido. |
| Frequência | 100% | Até 100% é válido. Valores superiores são inválidos. |
| Frequência | 75% | Abaixo de 75% é insuficiente. A partir de 75% é suficiente. |
| Média arredondada | 3 | Abaixo de 3 ocorre reprovação por média. A partir de 3, outras classificações são possíveis. |
| Média arredondada | 5 | A partir de 5 é possível obter aprovação por notas. |
| Média arredondada | 7 | A partir de 7 ocorre aprovação por média, com frequência suficiente. |
| Nota individual arredondada | 3 | Abaixo de 3 impede aprovação por notas. A partir de 3 satisfaz esse requisito. |
| Arredondamento | Metade de um décimo (0,05) | Abaixo da metade arredonda para baixo. Na metade ou acima arredonda para cima. |
| Nota individual antes do arredondamento | 2,95 | Abaixo desse limite a nota arredondada fica menor que 3. A partir dele pode atingir 3. |
| Média antes do arredondamento final | 2,95 | Fronteira de arredondamento para média 3,0. |
| Média antes do arredondamento final | 4,95 | Fronteira de arredondamento para média 5,0. |
| Média antes do arredondamento final | 6,95 | Fronteira de arredondamento para média 7,0. |

#### Tabela de decisão


| Regra | Combinação de condições | Ação prevista na especificação |
|---|---|---|
| R01 | Uma nota nula e demais argumentos válidos | Lançar NullPointerException |
| R02 | Frequência nula e demais argumentos válidos | Lançar NullPointerException |
| R03 | Uma nota fora do intervalo de 0 a 10 e demais argumentos válidos | Lançar IllegalArgumentException |
| R04 | Uma nota não finita e demais argumentos válidos | Lançar IllegalArgumentException |
| R05 | Frequência fora do intervalo de 0 a 100 e notas válidas | Lançar IllegalArgumentException |
| R06 | Frequência menor que 75% e média menor que 3 | REMF |
| R07 | Frequência menor que 75% e média maior ou igual a 3 | REPF |
| R08 | Frequência maior ou igual a 75% e média menor que 3 | REP |
| R09 | Frequência maior ou igual a 75% e média maior ou igual a 7 | APR |
| R10 | Frequência maior ou igual a 75%, média de 5 até abaixo de 7 e todas as notas maiores ou iguais a 3 | APRN |
| R11 | Frequência maior ou igual a 75%, média de 5 até abaixo de 7 e pelo menos uma nota menor que 3 | REC |
| R12 | Frequência maior ou igual a 75% e média de 3 até abaixo de 5 | REC |

### Análise caixa-branca do grupo


| Método ou trecho | Decisão, condição ou caminho | Obrigação de cobertura |
|---|---|---|
| consolidarParcialmente — frequência nula | Utiliza Objects.requireNonNull para validar a frequência. | Exercitar frequência nula e não nula. |
| consolidarParcialmente — intervalo da frequência | Verifica frequencia < 0 ou frequencia > 100. | Cobrir verdadeiro e falso de cada condição, respeitando o curto-circuito. |
| arredondarNota — nota nula | Utiliza Objects.requireNonNull para validar a nota. | Exercitar nota nula e não nula em cada posição. |
| arredondarNota — nota não finita | Verifica !Float.isFinite(nota). | Cobrir notas finitas, NaN e infinitos positivos e negativos. |
| arredondarNota — limite inferior | Quando a nota é finita, verifica nota < 0. | Cobrir verdadeiro e falso da condição. |
| arredondarNota — limite superior | Quando a nota é finita e não negativa, verifica nota > 10. | Cobrir verdadeiro e falso da condição. |
| arredondarNota — arredondamento | Converte a nota para BigDecimal e aplica setScale com uma casa decimal e HALF_UP. | Exercitar valores exatos, arredondamentos para baixo e para cima, incluindo a metade. |
| consolidarParcialmente — cálculo da média | Soma as três notas arredondadas e divide por 3, aplicando HALF_UP. | Exercitar médias exatas e médias que exigem arredondamento para baixo ou para cima. |
| consolidarParcialmente — menor nota | Determina a menor das três notas arredondadas utilizando min. | Exercitar situações em que cada uma das três posições contém a menor nota. |
| consolidarParcialmente — média insuficiente | Verifica se a média arredondada é menor que 3. | Cobrir verdadeiro e falso da decisão. |
| consolidarParcialmente — reprovação por média e faltas | Com média menor que 3, utiliza operador ternário para verificar frequencia < 75. | Cobrir os retornos REMF e REP. |
| consolidarParcialmente — reprovação por faltas | Com média maior ou igual a 3, verifica frequencia < 75. | Cobrir verdadeiro e falso da decisão, incluindo o retorno REPF. |
| consolidarParcialmente — aprovação por média | Com frequência suficiente, verifica se a média é maior ou igual a 7. | Cobrir verdadeiro e falso da decisão, incluindo o retorno APR. |
| consolidarParcialmente — aprovação por notas | Verifica se a média é maior ou igual a 5 e a menor nota é maior ou igual a 3. | Cobrir verdadeiro e falso de cada condição, considerando o curto-circuito, incluindo o retorno APRN. |
| consolidarParcialmente — recuperação | Retorna REC quando nenhuma decisão anterior determina a situação acadêmica. | Cobrir os caminhos de recuperação por média insuficiente para aprovação e por nota individual inferior a 3. |
