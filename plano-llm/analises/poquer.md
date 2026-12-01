# Critérios de teste — poquer

> Orientação: As linhas preenchidas usam um pedido fictício e servem para testar a montagem dos prompts. Substituam todas essas linhas pela análise da funcionalidade deste arquivo antes de preparar o plano oficial. Acrescentem uma linha por classe, fronteira, regra ou obrigação de cobertura. Se um critério não se aplicar, substituam sua tabela por uma justificativa breve.

> Orientação: Registrem somente os critérios e seus resultados de análise. A LLM escolhe os valores de entrada para cada caso, determina o resultado esperado e escreve os testes JUnit.

### Análise caixa-preta do grupo

> Orientação: Usem a especificação como fonte. Considerem a composição da mão, os naipes, as repetições e as posições permitidas do ás.

#### Classes de equivalência

> Orientação: Informem o parâmetro ou regra, deem um nome à classe e descrevam a faixa ou propriedade que inclui seus membros. Registrem classes válidas e inválidas quando previstas.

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

> Orientação: Indiquem o valor onde muda a validade ou o comportamento e descrevam as classes que ele separa. Esclareçam a qual classe pertence o próprio limite.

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

> Orientação: Uma linha descreve uma combinação geral de condições e a ação que a especificação prevê. Usem estados ou categorias, como condição satisfeita, condição insatisfeita ou indiferente, quando couber.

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

> Orientação: Usem o código de produção. Na primeira coluna, indiquem o método e o trecho ou a decisão. Na segunda, descrevam em linguagem natural como a decisão, condição ou caminho funciona. Na terceira, indiquem quais resultados de decisão, ramos ou caminhos a suíte deve exercitar. Se houver curto-circuito, indiquem quando uma condição posterior chega a ser avaliada.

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
