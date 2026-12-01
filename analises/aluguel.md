# Critérios de teste — aluguel

> Orientação: As linhas preenchidas usam um pedido fictício e servem para testar a montagem dos prompts. Substituam todas essas linhas pela análise da funcionalidade deste arquivo antes de preparar o plano oficial. Acrescentem uma linha por classe, fronteira, regra ou obrigação de cobertura. Se um critério não se aplicar, substituam sua tabela por uma justificativa breve.

> Orientação: Registrem somente os critérios e seus resultados de análise. A LLM escolhe os valores de entrada para cada caso, determina o resultado esperado e escreve os testes JUnit.

### Análise caixa-preta do grupo

> Orientação: Usem a especificação como fonte. Considerem as faixas de diárias, quilometragem e atraso e as regras de fidelidade.

#### Classes de equivalência

> Orientação: Informem o parâmetro ou regra, deem um nome à classe e descrevam a faixa ou propriedade que inclui seus membros. Registrem classes válidas e inválidas quando previstas.

| Parâmetro ou regra | Classe de equivalência | Domínio ou condição |
|---|---|---|
| Categoria do veículo | Econômico | ECONOMICO |
| Categoria do veículo | Intermediário | INTERMEDIARIO |
| Categoria do veículo | SUV | SUV |
| Categoria do veículo | Inválida | null |
| Nível do cliente | Comum | COMUM |
| Nível do cliente | Prata | PRATA |
| Nível do cliente | Ouro | OURO |
| Nível do cliente | Inválida | null |
| Número de diárias | Inválida | Inteiros menores que 1 |
| Número de diárias | Sem desconto | 1 a 2 diárias |
| Número de diárias | Desconto de 5% | 3 a 6 diárias |
| Número de diárias | Desconto de 10% | 7 a 14 diárias |
| Número de diárias | Desconto de 15% | 15 ou mais diárias |
| Quilometragem | Inválida | Inteiros negativos |
| Quilometragem | Dentro da franquia | De 0 até 100 km por diária |
| Quilometragem | Excedente baixo | Excedente de 1 a 100 km |
| Quilometragem | Excedente médio | Excedente de 101 a 300 km |
| Quilometragem | Excedente alto | Excedente superior a 300 km |
| Horas de atraso | Inválida | Inteiros negativos |
| Horas de atraso | Isento | 0 a 1 hora |
| Horas de atraso | Cobrança parcial | 2 a 3 horas |
| Horas de atraso | Cobrança integral | 4 horas ou mais |
| Tipo de seguro | Sem seguro | SEM_SEGURO |
| Tipo de seguro | Básico | BASICO |
| Tipo de seguro | Completo | COMPLETO |
| Tipo de seguro | Inválida | null |
| Histórico de atraso | Com atraso anterior | true |
| Histórico de atraso | Sem atraso anterior | false |
| Fidelidade | Comum | Cliente COMUM, independentemente da duração e do histórico |
| Fidelidade | Com atraso anterior | Cliente PRATA ou OURO com atraso anterior |
| Fidelidade | Prata sem desconto | PRATA sem atraso anterior e menos de 7 diárias válidas |
| Fidelidade | Prata com desconto de 5% | PRATA sem atraso anterior e 7 ou mais diárias |
| Fidelidade | Ouro sem desconto | OURO sem atraso anterior e menos de 5 diárias válidas |
| Fidelidade | Ouro com desconto de 10% | OURO sem atraso anterior e 5 ou mais diárias |

#### Valores-limite

> Orientação: Indiquem o valor onde muda a validade ou o comportamento e descrevam as classes que ele separa. Esclareçam a qual classe pertence o próprio limite.

| Parâmetro ou regra | Valor-limite | Classes separadas e inclusão do limite |
|---|---|---|
| Número de diárias | 1 | Abaixo de 1 é inválido. A partir de 1 é válido. |
| Desconto por duração | 3 | Abaixo de 3 diárias válidas não há desconto. A partir de 3 inicia o desconto de 5%. |
| Desconto por duração | 7 | Até 6 diárias aplica-se 5% na faixa anterior. A partir de 7 aplica-se 10%. |
| Desconto por duração | 15 | Até 14 diárias aplica-se 10% na faixa anterior. A partir de 15 aplica-se 15%. |
| Quilometragem | 0 | Valores negativos são inválidos. Zero é válido. |
| Quilometragem | Franquia de 100 km por diária | Até a franquia não há cobrança. Acima dela há excedente. |
| Excedente | 100 km | Até 100 km de excedente positivo aplica-se R$ 0,80/km. Acima disso inicia a tarifa de R$ 1,00/km. |
| Excedente | 300 km | Até 300 km na faixa intermediária aplica-se R$ 1,00/km. Acima disso aplica-se R$ 1,50/km. |
| Horas de atraso | 0 | Valores negativos são inválidos. Zero é válido. |
| Horas de atraso | 2 | De 0 a 1 hora há isenção. A partir de 2 inicia a cobrança parcial. |
| Horas de atraso | 4 | Até 3 horas na faixa de cobrança parcial. A partir de 4 cobra-se uma diária integral. |
| Fidelidade Prata | 7 | O desconto de 5% começa em 7 diárias, sem atraso anterior. |
| Fidelidade Ouro | 5 | O desconto de 10% começa em 5 diárias, sem atraso anterior. |

#### Tabela de decisão

> Orientação: Uma linha descreve uma combinação geral de condições e a ação que a especificação prevê. Usem estados ou categorias, como condição satisfeita, condição insatisfeita ou indiferente, quando couber.

| Regra | Combinação de condições | Ação prevista na especificação |
|---|---|---|
| R01 | Categoria, nível ou seguro nulo | Lançar NullPointerException |
| R02 | Argumentos não nulos e diária inferior a 1, quilometragem negativa ou atraso negativo | Lançar IllegalArgumentException |
| R03 | Todas as entradas válidas | Calcular o custo total da locação |
| R04 | Cliente COMUM | Não aplicar desconto por fidelidade |
| R05 | Cliente PRATA ou OURO com atraso anterior | Não aplicar desconto por fidelidade |
| R06 | Cliente PRATA sem atraso anterior e menos de 7 diárias válidas | Não aplicar desconto por fidelidade |
| R07 | Cliente PRATA sem atraso anterior e pelo menos 7 diárias | Aplicar desconto de 5% por fidelidade |
| R08 | Cliente OURO sem atraso anterior e menos de 5 diárias válidas | Não aplicar desconto por fidelidade |
| R09 | Cliente OURO sem atraso anterior e pelo menos 5 diárias | Aplicar desconto de 10% por fidelidade |
| R10 | Quilometragem válida dentro da franquia | Não cobrar quilometragem excedente |
| R11 | Excedente de 1 a 100 km | Cobrar todo o excedente a R$ 0,80/km |
| R12 | Excedente de 101 a 300 km | Cobrar todo o excedente a R$ 1,00/km |
| R13 | Excedente superior a 300 km | Cobrar todo o excedente a R$ 1,50/km |
| R14 | Desconto por duração e fidelidade aplicáveis | Aplicar primeiro o desconto por duração e depois o desconto por fidelidade |

### Análise caixa-branca do grupo

> Orientação: Usem o código de produção. Na primeira coluna, indiquem o método e o trecho ou a decisão. Na segunda, descrevam em linguagem natural como a decisão, condição ou caminho funciona. Na terceira, indiquem quais resultados de decisão, ramos ou caminhos a suíte deve exercitar. Se houver curto-circuito, indiquem quando uma condição posterior chega a ser avaliada.

| Método ou trecho | Decisão, condição ou caminho | Obrigação de cobertura |
|---|---|---|
| calcularCustoLocacao — validação de nulos | Verifica se categoria, nível ou seguro são nulos, utilizando curto-circuito com OR. | Exercitar cada condição como verdadeira e falsa quando avaliada, incluindo o caminho em que nenhuma é nula. |
| calcularCustoLocacao — validação de diárias | Verifica se numeroDiarias <= 0. | Cobrir os resultados verdadeiro e falso da decisão. |
| calcularCustoLocacao — validação de quilometragem | Verifica se quilometrosRodados < 0. | Cobrir os resultados verdadeiro e falso da decisão. |
| calcularCustoLocacao — validação de atraso | Verifica se horasAtraso < 0. | Cobrir os resultados verdadeiro e falso da decisão. |
| calcularCustoLocacao — categoria do veículo | Verifica se a categoria é ECONOMICO. | Cobrir os resultados verdadeiro e falso da decisão. |
| calcularCustoLocacao — categoria intermediária | Quando a categoria não é ECONOMICO, verifica se é INTERMEDIARIO. | Cobrir os resultados verdadeiro e falso, incluindo o caminho final correspondente a SUV. |
| calcularCustoLocacao — desconto por duração | Verifica se numeroDiarias <= 2. | Cobrir os resultados verdadeiro e falso da decisão. |
| calcularCustoLocacao — segundo desconto | Quando a decisão anterior é falsa, verifica se numeroDiarias <= 6. | Cobrir os resultados verdadeiro e falso da decisão. |
| calcularCustoLocacao — terceiro desconto | Quando as decisões anteriores são falsas, verifica se numeroDiarias <= 14. | Cobrir os resultados verdadeiro e falso, incluindo o caminho de 15 ou mais diárias. |
| calcularCustoLocacao — fidelidade PRATA | Verifica se o cliente é PRATA, possui pelo menos 7 diárias e não possui atraso anterior. | Cobrir verdadeiro e falso de cada condição quando avaliada. |
| calcularCustoLocacao — fidelidade OURO | Quando a decisão de PRATA é falsa, verifica se o cliente é OURO, possui pelo menos 5 diárias e não possui atraso anterior. | Cobrir verdadeiro e falso de cada condição quando avaliada. |
| calcularCustoLocacao — ausência de desconto por fidelidade | Quando ambas as decisões anteriores são falsas, executa o ramo else. | Cobrir o caminho sem concessão de desconto por fidelidade. |
| calcularCustoLocacao — franquia de quilometragem | Verifica se quilometrosExcedentes <= 0. | Cobrir os caminhos com e sem excedente. |
| calcularCustoLocacao — primeira tarifa de quilometragem | Havendo excedente, verifica se quilometrosExcedentes <= 100. | Cobrir verdadeiro e falso da decisão. |
| calcularCustoLocacao — segunda tarifa de quilometragem | Quando a tarifa anterior não se aplica, verifica se quilometrosExcedentes <= 300. | Cobrir verdadeiro e falso, incluindo o caminho acima de 300 km. |
| calcularCustoLocacao — cálculo da franquia | Utiliza long para multiplicar o número de diárias por 100. | Exercitar quantidades de diárias comuns e suficientemente grandes para verificar a ausência de estouro de int. |
| calcularCustoLocacao — ausência de seguro | Verifica se seguro é SEM_SEGURO. | Cobrir verdadeiro e falso da decisão. |
| calcularCustoLocacao — seguro básico | Quando existe seguro, verifica se é BASICO. | Cobrir verdadeiro e falso, incluindo o caminho do seguro COMPLETO. |
| calcularCustoLocacao — isenção de atraso | Verifica se horasAtraso <= 1. | Cobrir verdadeiro e falso da decisão. |
| calcularCustoLocacao — cobrança de atraso | Quando não há isenção, verifica se horasAtraso <= 3. | Cobrir verdadeiro e falso, incluindo a cobrança de uma diária integral. |
| calcularCustoLocacao — retorno | Soma os componentes do custo e arredonda o total para duas casas decimais com HALF_UP. | Exercitar o retorno normal e verificar o cálculo combinado dos componentes e a escala decimal. |
 