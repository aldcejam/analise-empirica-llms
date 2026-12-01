Você é especialista em testes unitários Java com JUnit 5. Use o material fornecido para projetar os casos de teste, escolher as entradas e determinar os resultados ou exceções esperados. Responda somente com o código Java completo da suíte JUnit 5, incluindo o pacote e os imports necessários. Entregue o código em texto puro, sem cercas de Markdown nem explicações.

# Classificação de mão de pôquer

## API pública

Classe `Mao` no pacote `br.com.poquer`.

```java
public Mao(java.util.List<ValorCarta> valores, java.util.List<Naipe> naipes)
public ClassificacaoMao classificar() // método de Mao
```

O enum `ValorCarta` contém `AS`, `DOIS`, `TRES`, `QUATRO`, `CINCO`, `SEIS`, `SETE`, `OITO`, `NOVE`, `DEZ`, `VALETE`, `DAMA` e `REI`. O enum `Naipe` contém `COPAS`, `OUROS`, `PAUS` e `ESPADAS`.

## Código

`src/main/java/br/com/poquer/ClassificacaoMao.java`

```java
package br.com.poquer;

public enum ClassificacaoMao {
    SEQUENCIA_REAL_DO_MESMO_NAIPE, SEQUENCIA_DO_MESMO_NAIPE, QUADRA, TRINCA_E_PAR, CINCO_DO_MESMO_NAIPE,
    SEQUENCIA, TRINCA, DOIS_PARES, UM_PAR, CARTA_ALTA
}
```

`src/main/java/br/com/poquer/Mao.java`

```java
package br.com.poquer;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Mao {
    private final List<ValorCarta> valores;
    private final List<Naipe> naipes;

    public Mao(List<ValorCarta> valores, List<Naipe> naipes) {
        this.valores = List.copyOf(valores);
        this.naipes = List.copyOf(naipes);
        if (this.valores.size() != 5 || this.naipes.size() != 5) {
            throw new IllegalArgumentException("Uma mão deve conter cinco valores e cinco naipes");
        }

        Set<Map.Entry<ValorCarta, Naipe>> cartasDistintas = new HashSet<>();
        for (int indice = 0; indice < this.valores.size(); indice++) {
            if (!cartasDistintas.add(Map.entry(this.valores.get(indice), this.naipes.get(indice)))) {
                throw new IllegalArgumentException("Uma mão deve conter cinco cartas distintas");
            }
        }
    }

    public ClassificacaoMao classificar() {
        List<Integer> valoresOrdenados = valores.stream()
                .map(ValorCarta::numero).distinct().sorted().toList();
        boolean sequenciaAltaComAs = valoresOrdenados.equals(List.of(1, 10, 11, 12, 13));
        boolean sequencia = sequenciaAltaComAs
                || (valoresOrdenados.size() == 5 && valoresOrdenados.get(4) - valoresOrdenados.get(0) == 4);
        boolean mesmoNaipe = naipes.stream().allMatch(naipe -> naipe == naipes.get(0));

        int[] frequencias = new int[14];
        for (ValorCarta valor : valores) {
            frequencias[valor.numero()]++;
        }
        int pares = 0;
        int maiorFrequencia = 0;
        for (int frequencia : frequencias) {
            if (frequencia == 2) {
                pares++;
            }
            maiorFrequencia = Math.max(maiorFrequencia, frequencia);
        }

        if (mesmoNaipe && sequenciaAltaComAs) {
            return ClassificacaoMao.SEQUENCIA_REAL_DO_MESMO_NAIPE;
        }
        if (mesmoNaipe && sequencia) {
            return ClassificacaoMao.SEQUENCIA_DO_MESMO_NAIPE;
        }
        if (maiorFrequencia == 4) {
            return ClassificacaoMao.QUADRA;
        }
        if (maiorFrequencia == 3 && pares == 1) {
            return ClassificacaoMao.TRINCA_E_PAR;
        }
        if (mesmoNaipe) {
            return ClassificacaoMao.CINCO_DO_MESMO_NAIPE;
        }
        if (sequencia) {
            return ClassificacaoMao.SEQUENCIA;
        }
        if (maiorFrequencia == 3) {
            return ClassificacaoMao.TRINCA;
        }
        if (pares == 2) {
            return ClassificacaoMao.DOIS_PARES;
        }
        if (pares == 1) {
            return ClassificacaoMao.UM_PAR;
        }
        return ClassificacaoMao.CARTA_ALTA;
    }
}
```

`src/main/java/br/com/poquer/Naipe.java`

```java
package br.com.poquer;

public enum Naipe {
    COPAS, OUROS, PAUS, ESPADAS
}
```

`src/main/java/br/com/poquer/ValorCarta.java`

```java
package br.com.poquer;

public enum ValorCarta {
    AS(1), DOIS(2), TRES(3), QUATRO(4), CINCO(5), SEIS(6), SETE(7),
    OITO(8), NOVE(9), DEZ(10), VALETE(11), DAMA(12), REI(13);

    private final int numero;

    ValorCarta(int numero) {
        this.numero = numero;
    }

    int numero() {
        return numero;
    }
}
```

## Especificação

### Entradas válidas

Passe duas listas com cinco elementos cada. `valores[i]` e `naipes[i]` formam uma carta. Os cinco pares devem ser distintos. A ordem da mão é livre, desde que valor e naipe de cada carta permaneçam juntos ao reordenar as listas.

### Resultados e exceções

Uma sequência tem cinco valores consecutivos distintos. O ás pode ocupar a primeira posição na sequência mais baixa ou a última na sequência mais alta. Em outras posições, a passagem de rei para ás quebra a sequência.

O método devolve a primeira classificação aplicável, nesta ordem de prioridade:

1. `SEQUENCIA_REAL_DO_MESMO_NAIPE` — 10–J–Q–K–A do mesmo naipe.
2. `SEQUENCIA_DO_MESMO_NAIPE` — sequência do mesmo naipe.
3. `QUADRA` — quatro cartas do mesmo valor.
4. `TRINCA_E_PAR` — três cartas de um valor e duas de outro.
5. `CINCO_DO_MESMO_NAIPE` — cinco cartas do mesmo naipe sem sequência.
6. `SEQUENCIA` — sequência com mais de um naipe.
7. `TRINCA` — três cartas do mesmo valor.
8. `DOIS_PARES` — dois pares de valores distintos.
9. `UM_PAR` — duas cartas do mesmo valor.
10. `CARTA_ALTA` — demais mãos.

Lista nula ou elemento nulo provoca `NullPointerException`. Lista com tamanho diferente de cinco ou par de valor e naipe repetido provoca `IllegalArgumentException`.

## Análise

# Critérios de teste — poquer



### Análise caixa-preta do grupo


#### Classes de equivalência


| Parâmetro ou regra | Classe de equivalência | Domínio ou condição |
|---|---|---|
| Lista de valores | Nula | null |
| Lista de naipes | Nula | null |
| Tamanho das listas | Insuficiente | Menos de cinco elementos em alguma lista |
| Tamanho das listas | Válido | Cinco elementos em cada lista |
| Tamanho das listas | Excessivo | Mais de cinco elementos em alguma lista |
| Elementos da lista de valores | Inválidos | Presença de elemento null |
| Elementos da lista de naipes | Inválidos | Presença de elemento null |
| Composição da mão | Cartas distintas | Nenhum par de valor e naipe repetido |
| Composição da mão | Cartas duplicadas | Presença de um par de valor e naipe repetido |
| Classificação | Sequência real do mesmo naipe | DEZ, VALETE, DAMA, REI e AS do mesmo naipe |
| Classificação | Sequência do mesmo naipe | Cinco valores consecutivos do mesmo naipe, exceto sequência real |
| Classificação | Quadra | Quatro cartas de um mesmo valor |
| Classificação | Trinca e par | Três cartas de um valor e duas de outro |
| Classificação | Cinco do mesmo naipe | Cinco cartas do mesmo naipe sem sequência |
| Classificação | Sequência | Cinco valores consecutivos com naipes diferentes entre si ou misturados |
| Classificação | Trinca | Três cartas do mesmo valor e duas de valores distintos |
| Classificação | Dois pares | Dois pares de valores distintos e uma carta restante |
| Classificação | Um par | Duas cartas do mesmo valor e três de valores distintos |
| Classificação | Carta alta | Mão que não atende às classificações anteriores |
| Sequência | Ás baixo | Sequência de AS até CINCO |
| Sequência | Ás alto | Sequência de DEZ até AS |
| Sequência | Sem ás | Cinco valores consecutivos sem AS |
| Sequência | Passagem inválida | Sequência circular entre REI e AS fora das combinações permitidas |
| Sequência | Não consecutiva | Cinco valores distintos que não formam sequência |
| Ordem da mão | Ordenada | Cartas organizadas por valor |
| Ordem da mão | Não ordenada | Cartas em ordem arbitrária, preservando os pares de valor e naipe |

#### Valores-limite


| Parâmetro ou regra | Valor-limite | Classes separadas e inclusão do limite |
|---|---|---|
| Lista de valores | 5 elementos | Exatamente 5 é válido. Qualquer outro tamanho é inválido. |
| Lista de naipes | 5 elementos | Exatamente 5 é válido. Qualquer outro tamanho é inválido. |
| Cartas duplicadas | 1 ocorrência de duplicação | Nenhuma duplicação é permitida. A partir da primeira, a mão é inválida. |
| Cartas de mesmo valor | 2 cartas | Quantidade mínima para formar um par. |
| Cartas de mesmo valor | 3 cartas | Quantidade necessária para formar uma trinca. |
| Cartas de mesmo valor | 4 cartas | Quantidade necessária para formar uma quadra. |
| Cartas do mesmo naipe | 5 cartas | Todas as cartas devem ter o mesmo naipe para caracterizar um flush ou uma sequência do mesmo naipe. |
| Sequência | 5 valores consecutivos distintos | Exatamente cinco valores consecutivos são necessários para formar uma sequência. |
| Sequência com ás baixo | AS | Menor valor permitido na sequência de AS até CINCO. |
| Sequência com ás alto | AS | Maior valor permitido na sequência de DEZ até AS. |
| Cartas de mesmo valor | 5 cartas | Quantidade inválida, pois cinco cartas de mesmo valor necessariamente repetem uma carta. |
| Quantidade de pares | 2 pares | Distingue uma mão com um par de uma mão com dois pares. |

#### Tabela de decisão


| Regra | Combinação de condições | Ação prevista na especificação |
|---|---|---|
| R01 | Alguma lista ou elemento nulo | Lançar NullPointerException |
| R02 | Listas não nulas, sem elementos nulos, com tamanho diferente de cinco | Lançar IllegalArgumentException |
| R03 | Cinco cartas, com par de valor e naipe repetido | Lançar IllegalArgumentException |
| R04 | Sequência de DEZ até AS e todas as cartas do mesmo naipe | SEQUENCIA_REAL_DO_MESMO_NAIPE |
| R05 | Sequência do mesmo naipe que não seja real | SEQUENCIA_DO_MESMO_NAIPE |
| R06 | Quatro cartas do mesmo valor | QUADRA |
| R07 | Três cartas de um valor e duas de outro | TRINCA_E_PAR |
| R08 | Cinco cartas do mesmo naipe sem sequência | CINCO_DO_MESMO_NAIPE |
| R09 | Cinco valores consecutivos e mais de um naipe | SEQUENCIA |
| R10 | Três cartas de um valor sem formar trinca e par | TRINCA |
| R11 | Dois pares de valores distintos | DOIS_PARES |
| R12 | Exatamente um par | UM_PAR |
| R13 | Nenhuma classificação anterior aplicável | CARTA_ALTA |
| R14 | Sequência válida com ás baixo ou ás alto | Reconhecer a sequência |
| R15 | Sequência circular não permitida | Não reconhecer como sequência |
| R16 | Reordenação das cartas preservando seus valores e naipes associados | Manter a classificação original |

### Análise caixa-branca do grupo


| Método ou trecho | Decisão, condição ou caminho | Obrigação de cobertura |
|---|---|---|
| Mao — cópia da lista de valores | List.copyOf rejeita listas ou elementos nulos. | Exercitar entradas válidas, lista nula e elementos nulos. |
| Mao — cópia da lista de naipes | List.copyOf rejeita listas ou elementos nulos. | Exercitar entradas válidas, lista nula e elementos nulos após a validação dos valores. |
| Mao — tamanho das listas | Verifica se valores.size() != 5 ou naipes.size() != 5, com curto-circuito. | Cobrir tamanho inválido de valores, tamanho inválido de naipes com valores válidos e ambas as listas válidas. |
| Mao — laço de validação | Percorre as cartas para verificar sua composição. | Cobrir entrada, repetição e término normal do laço. |
| Mao — cartas duplicadas | Verifica se a inserção do par de valor e naipe no conjunto falhou. | Cobrir inserções bem-sucedidas e rejeição de carta duplicada durante o laço. |
| classificar — sequência alta com ás | Compara os valores distintos e ordenados com a sequência de DEZ até AS. | Exercitar os resultados verdadeiro e falso. |
| classificar — identificação de sequência | Utiliza OR para reconhecer uma sequência alta com ás ou uma sequência de cinco valores consecutivos. | Cobrir sequência alta, sequência convencional e ausência de sequência. |
| classificar — quantidade de valores distintos | Quando não há sequência alta com ás, verifica se existem cinco valores distintos. | Cobrir verdadeiro e falso, considerando o curto-circuito. |
| classificar — valores consecutivos | Quando existem cinco valores distintos e não há sequência alta, verifica se a diferença entre o maior e o menor valor é 4. | Cobrir verdadeiro e falso da condição. |
| classificar — mesmo naipe | Utiliza allMatch para comparar os naipes com o primeiro naipe. | Cobrir mãos com naipes iguais e misturados. |
| classificar — frequência dos valores | Percorre as cartas e contabiliza as ocorrências de cada valor. | Cobrir valores distintos e valores repetidos. |
| classificar — contagem de pares | Percorre as frequências e verifica se frequencia == 2. | Cobrir verdadeiro e falso, incluindo mãos sem pares, com um par e com dois pares. |
| classificar — maior frequência | Atualiza maiorFrequencia utilizando Math.max. | Exercitar mãos com diferentes quantidades máximas de cartas do mesmo valor. |
| classificar — sequência real do mesmo naipe | Verifica mesmoNaipe && sequenciaAltaComAs. | Cobrir verdadeiro e falso de cada condição quando avaliada. |
| classificar — sequência do mesmo naipe | Verifica mesmoNaipe && sequencia. | Cobrir verdadeiro e falso das condições quando avaliadas e quando alcançada a decisão. |
| classificar — quadra | Verifica maiorFrequencia == 4. | Cobrir verdadeiro e falso da decisão. |
| classificar — trinca e par | Verifica maiorFrequencia == 3 && pares == 1. | Cobrir verdadeiro e falso de cada condição quando avaliada. |
| classificar — cinco do mesmo naipe | Verifica mesmoNaipe após as classificações anteriores. | Cobrir verdadeiro e falso da decisão. |
| classificar — sequência | Verifica a existência de sequência após excluir as classificações anteriores. | Cobrir verdadeiro e falso da decisão. |
| classificar — trinca | Verifica maiorFrequencia == 3. | Cobrir verdadeiro e falso da decisão. |
| classificar — dois pares | Verifica pares == 2. | Cobrir verdadeiro e falso da decisão. |
| classificar — um par | Verifica pares == 1. | Cobrir verdadeiro e falso da decisão. |
| classificar — carta alta | Retorna CARTA_ALTA quando todas as classificações anteriores são descartadas. | Cobrir o caminho de retorno final. |
