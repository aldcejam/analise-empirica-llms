# Relatório da atividade com LLMs

Substituam os campos entre colchetes. Preservem os títulos, os nomes dos perfis e as colunas. Usem `ND` para dado indisponível, com justificativa, e `0` para contagem efetivamente igual a zero.

## Identificação e ambiente

- Integrantes: Aldcejam Junior, Maria Luiza, Felipe Coutinho
- artifactId: `AldcejamJunior-MariaLuiza-FelipeCoutinho`
- Java: OpenJDK 21.0.13.1
- Maven: 3.9.16 (wrapper do projeto, `./mvnw`)
- Sistema operacional: Ubuntu 24.04.3 LTS, kernel Linux 7.0.0-44-generic

## Reprodução das consultas por API

- Configuração oficial: Groq Free, `openai/gpt-oss-120b`
- Python: 3.12.3
- Plano congelado: [manifesto](plano-llm/manifesto.json)
- Ordem, tentativas e metadados: [log da API](evidencias/eventos.jsonl)
- Comando utilizado: `python3 scripts/gerar_testes_llm.py gerar`
- Instruções de acesso, validação e reprodução: [guia do projeto](docs/consulta-llm.md)
- Incidentes e desvios observados: aluguel-sem-codigo: a primeira tentativa recebeu HTTP 429 (limite de tokens por minuto do plano Free); o script aguardou o intervalo indicado e a segunda tentativa retornou HTTP 200. Os demais perfis foram concluídos na primeira tentativa. Todas as respostas terminaram com `finish_reason` `stop`, sem truncamento.

## Análises anteriores às consultas

Preencham os arquivos abaixo antes da geração. Registrem as classes de equivalência, os valores-limite, as tabelas de decisão e as obrigações de cobertura aplicáveis. Justifiquem critérios dispensados quando necessário. Os casos concretos e seus oráculos serão projetados pela LLM e discutidos após a geração.

- [Aluguel](analises/aluguel.md)
- [Pôquer](analises/poquer.md)
- [Acadêmico](analises/academico.md)

## Execuções e evidências

| Perfil | Comando executado | Resultado da execução e justificativa, se necessário | Registro |
|---|---|---|---|
| aluguel-completa | `./mvnw -Paluguel-completa,medir,tsdetect verify` | Testes aprovados; JaCoCo e PIT gerados. O build termina em falha na etapa tsDetect, que não reconhece testes em classes `@Nested` (ND). 1 teste(s) excluído(s) com `@Disabled` por oráculo incorreto ou erro de construção, conforme registro. | [registro](evidencias/aluguel-completa/registro.md) |
| aluguel-sem-codigo | `./mvnw -Paluguel-sem-codigo,medir,tsdetect verify` | Testes aprovados; JaCoCo, PIT e tsDetect gerados. 5 teste(s) excluído(s) com `@Disabled` por oráculo incorreto ou erro de construção, conforme registro. | [registro](evidencias/aluguel-sem-codigo/registro.md) |
| aluguel-sem-especificacao | `./mvnw -Paluguel-sem-especificacao,medir,tsdetect verify` | Testes aprovados; JaCoCo, PIT e tsDetect gerados. 2 teste(s) excluído(s) com `@Disabled` por oráculo incorreto ou erro de construção, conforme registro. | [registro](evidencias/aluguel-sem-especificacao/registro.md) |
| aluguel-sem-analise | `./mvnw -Paluguel-sem-analise,medir,tsdetect verify` | Testes aprovados; JaCoCo e PIT gerados. O build termina em falha na etapa tsDetect, que não reconhece testes em classes `@Nested` (ND). 4 teste(s) excluído(s) com `@Disabled` por oráculo incorreto ou erro de construção, conforme registro. | [registro](evidencias/aluguel-sem-analise/registro.md) |
| poquer-completa | `./mvnw -Ppoquer-completa,medir,tsdetect verify` | Testes aprovados; JaCoCo e PIT gerados. O build termina em falha na etapa tsDetect, que não reconhece testes em classes `@Nested` (ND). 1 teste(s) excluído(s) com `@Disabled` por oráculo incorreto ou erro de construção, conforme registro. | [registro](evidencias/poquer-completa/registro.md) |
| poquer-sem-codigo | `./mvnw -Ppoquer-sem-codigo,medir,tsdetect verify` | Testes aprovados; JaCoCo e PIT gerados. O build termina em falha na etapa tsDetect, que não reconhece testes em classes `@Nested` (ND). | [registro](evidencias/poquer-sem-codigo/registro.md) |
| poquer-sem-especificacao | `./mvnw -Ppoquer-sem-especificacao,medir,tsdetect verify` | Testes aprovados; JaCoCo e PIT gerados. O build termina em falha na etapa tsDetect, que não reconhece testes em classes `@Nested` (ND). 1 teste(s) excluído(s) com `@Disabled` por oráculo incorreto ou erro de construção, conforme registro. | [registro](evidencias/poquer-sem-especificacao/registro.md) |
| poquer-sem-analise | `./mvnw -Ppoquer-sem-analise,medir,tsdetect verify` | Testes aprovados; JaCoCo e PIT gerados. O build termina em falha na etapa tsDetect, que não reconhece testes em classes `@Nested` (ND). 1 teste(s) excluído(s) com `@Disabled` por oráculo incorreto ou erro de construção, conforme registro. | [registro](evidencias/poquer-sem-analise/registro.md) |
| academico-completa | `./mvnw -Pacademico-completa,medir,tsdetect verify` | Testes aprovados; JaCoCo e PIT gerados. O build termina em falha na etapa tsDetect, que não reconhece testes em classes `@Nested` (ND). | [registro](evidencias/academico-completa/registro.md) |
| academico-sem-codigo | `./mvnw -Pacademico-sem-codigo,medir,tsdetect verify` | Testes aprovados; JaCoCo e PIT gerados. O build termina em falha na etapa tsDetect, que não reconhece testes em classes `@Nested` (ND). | [registro](evidencias/academico-sem-codigo/registro.md) |
| academico-sem-especificacao | `./mvnw -Pacademico-sem-especificacao,medir,tsdetect verify` | Testes aprovados; JaCoCo e PIT gerados. O build termina em falha na etapa tsDetect, que não reconhece testes em classes `@Nested` (ND). 1 teste(s) excluído(s) com `@Disabled` por oráculo incorreto ou erro de construção, conforme registro. | [registro](evidencias/academico-sem-especificacao/registro.md) |
| academico-sem-analise | `./mvnw -Pacademico-sem-analise,medir,tsdetect verify` | Testes aprovados; JaCoCo e PIT gerados. O build termina em falha na etapa tsDetect, que não reconhece testes em classes `@Nested` (ND). | [registro](evidencias/academico-sem-analise/registro.md) |

## Métricas por perfil

> Nota do grupo: os testes excluídos foram desativados com `@Disabled` antes da execução medida. Por isso eles aparecem também em Ignorados no Surefire: as duas colunas contam os mesmos testes. Testes parametrizados contam uma vez por invocação no Surefire.

Em testes executados, registrem o total do Surefire e informem falhas, erros e ignorados nas colunas próprias. Em exclusões, contem os testes removidos antes da execução. Para linhas e ramos, usem o contador da classe principal no XML JaCoCo. Para mutação, contem apenas `KILLED` como mortos e incluam todos os mutantes reportados no denominador. Em outros estados, discriminem os nomes e as contagens.

| Perfil | Testes no Surefire | Falhas | Erros | Ignorados | Exclusões | Linhas cobertas/total | Ramos cobertos/total | KILLED/total | SURVIVED | NO_COVERAGE | TIMED_OUT | Outros estados |
|---|---|---|---|---|---|---|---|---|---|---|---|---|
| aluguel-completa | 27 | 0 | 0 | 1 | 1 | 53/54 | 45/48 | 36/40 | 4 | 0 | 0 | 0 |
| aluguel-sem-codigo | 27 | 0 | 0 | 5 | 5 | 53/54 | 44/48 | 33/40 | 7 | 0 | 0 | 0 |
| aluguel-sem-especificacao | 23 | 0 | 0 | 2 | 2 | 54/54 | 45/48 | 35/40 | 5 | 0 | 0 | 0 |
| aluguel-sem-analise | 25 | 0 | 0 | 4 | 4 | 54/54 | 45/48 | 35/40 | 5 | 0 | 0 | 0 |
| poquer-completa | 21 | 0 | 0 | 1 | 1 | 45/45 | 46/46 | 36/36 | 0 | 0 | 0 | 0 |
| poquer-sem-codigo | 21 | 0 | 0 | 0 | 0 | 45/45 | 46/46 | 36/36 | 0 | 0 | 0 | 0 |
| poquer-sem-especificacao | 19 | 0 | 0 | 1 | 1 | 45/45 | 45/46 | 35/36 | 1 | 0 | 0 | 0 |
| poquer-sem-analise | 17 | 0 | 0 | 1 | 1 | 45/45 | 45/46 | 35/36 | 1 | 0 | 0 | 0 |
| academico-completa | 22 | 0 | 0 | 0 | 0 | 22/23 | 22/22 | 19/27 | 8 | 0 | 0 | 0 |
| academico-sem-codigo | 31 | 0 | 0 | 0 | 0 | 22/23 | 22/22 | 22/27 | 5 | 0 | 0 | 0 |
| academico-sem-especificacao | 22 | 0 | 0 | 1 | 1 | 22/23 | 22/22 | 19/27 | 8 | 0 | 0 | 0 |
| academico-sem-analise | 22 | 0 | 0 | 0 | 0 | 22/23 | 21/22 | 19/27 | 8 | 0 | 0 | 0 |

## Test smells por perfil

Usem o `summary.json` do tsDetect para registrar os métodos reconhecidos e as contagens. Listem os tipos com ocorrência positiva e indiquem a evidência. Se a medição estiver indisponível, usem `ND` e expliquem o motivo.

| Perfil | Métodos reconhecidos | Total de ocorrências | Tipos e contagens | Evidência ou justificativa de ND |
|---|---|---|---|---|
| aluguel-completa | ND | ND | ND | A suíte gerada agrupa os testes, no todo ou em parte, em classes `@Nested`. O tsDetect só reconhece métodos da classe de nível superior, e `scripts/quality.py` interrompe a medição ("Arquivo sem testes reconhecidos pelo tsDetect" ou abrangência divergente do Surefire). Reorganizar as classes aninhadas alteraria o código gerado além do ajuste mínimo. Ver [registro](evidencias/aluguel-completa/registro.md). |
| aluguel-sem-codigo | 27 | 48 | Lazy Test 27, Magic Number Test 21 | [summary.json](evidencias/aluguel-sem-codigo/tsdetect/summary.json) |
| aluguel-sem-especificacao | 23 | 29 | Assertion Roulette 2, Eager Test 1, Lazy Test 25, Magic Number Test 1 | [summary.json](evidencias/aluguel-sem-especificacao/tsdetect/summary.json) |
| aluguel-sem-analise | ND | ND | ND | A suíte gerada agrupa os testes, no todo ou em parte, em classes `@Nested`. O tsDetect só reconhece métodos da classe de nível superior, e `scripts/quality.py` interrompe a medição ("Arquivo sem testes reconhecidos pelo tsDetect" ou abrangência divergente do Surefire). Reorganizar as classes aninhadas alteraria o código gerado além do ajuste mínimo. Ver [registro](evidencias/aluguel-sem-analise/registro.md). |
| poquer-completa | ND | ND | ND | A suíte gerada agrupa os testes, no todo ou em parte, em classes `@Nested`. O tsDetect só reconhece métodos da classe de nível superior, e `scripts/quality.py` interrompe a medição ("Arquivo sem testes reconhecidos pelo tsDetect" ou abrangência divergente do Surefire). Reorganizar as classes aninhadas alteraria o código gerado além do ajuste mínimo. Ver [registro](evidencias/poquer-completa/registro.md). |
| poquer-sem-codigo | ND | ND | ND | A suíte gerada agrupa os testes, no todo ou em parte, em classes `@Nested`. O tsDetect só reconhece métodos da classe de nível superior, e `scripts/quality.py` interrompe a medição ("Arquivo sem testes reconhecidos pelo tsDetect" ou abrangência divergente do Surefire). Reorganizar as classes aninhadas alteraria o código gerado além do ajuste mínimo. Ver [registro](evidencias/poquer-sem-codigo/registro.md). |
| poquer-sem-especificacao | ND | ND | ND | A suíte gerada agrupa os testes, no todo ou em parte, em classes `@Nested`. O tsDetect só reconhece métodos da classe de nível superior, e `scripts/quality.py` interrompe a medição ("Arquivo sem testes reconhecidos pelo tsDetect" ou abrangência divergente do Surefire). Reorganizar as classes aninhadas alteraria o código gerado além do ajuste mínimo. Ver [registro](evidencias/poquer-sem-especificacao/registro.md). |
| poquer-sem-analise | ND | ND | ND | A suíte gerada agrupa os testes, no todo ou em parte, em classes `@Nested`. O tsDetect só reconhece métodos da classe de nível superior, e `scripts/quality.py` interrompe a medição ("Arquivo sem testes reconhecidos pelo tsDetect" ou abrangência divergente do Surefire). Reorganizar as classes aninhadas alteraria o código gerado além do ajuste mínimo. Ver [registro](evidencias/poquer-sem-analise/registro.md). |
| academico-completa | ND | ND | ND | A suíte gerada agrupa os testes, no todo ou em parte, em classes `@Nested`. O tsDetect só reconhece métodos da classe de nível superior, e `scripts/quality.py` interrompe a medição ("Arquivo sem testes reconhecidos pelo tsDetect" ou abrangência divergente do Surefire). Reorganizar as classes aninhadas alteraria o código gerado além do ajuste mínimo. Ver [registro](evidencias/academico-completa/registro.md). |
| academico-sem-codigo | ND | ND | ND | A suíte gerada agrupa os testes, no todo ou em parte, em classes `@Nested`. O tsDetect só reconhece métodos da classe de nível superior, e `scripts/quality.py` interrompe a medição ("Arquivo sem testes reconhecidos pelo tsDetect" ou abrangência divergente do Surefire). Reorganizar as classes aninhadas alteraria o código gerado além do ajuste mínimo. Ver [registro](evidencias/academico-sem-codigo/registro.md). |
| academico-sem-especificacao | ND | ND | ND | A suíte gerada agrupa os testes, no todo ou em parte, em classes `@Nested`. O tsDetect só reconhece métodos da classe de nível superior, e `scripts/quality.py` interrompe a medição ("Arquivo sem testes reconhecidos pelo tsDetect" ou abrangência divergente do Surefire). Reorganizar as classes aninhadas alteraria o código gerado além do ajuste mínimo. Ver [registro](evidencias/academico-sem-especificacao/registro.md). |
| academico-sem-analise | ND | ND | ND | A suíte gerada agrupa os testes, no todo ou em parte, em classes `@Nested`. O tsDetect só reconhece métodos da classe de nível superior, e `scripts/quality.py` interrompe a medição ("Arquivo sem testes reconhecidos pelo tsDetect" ou abrangência divergente do Surefire). Reorganizar as classes aninhadas alteraria o código gerado além do ajuste mínimo. Ver [registro](evidencias/academico-sem-analise/registro.md). |

## Comparação entre condições

Calculem Completa menos cada ablação a partir das frações e arredondem apenas o resultado. Justifiquem `ND` quando a comparação estiver indisponível.

| Funcionalidade | Comparação | Δ linhas (pp) | Δ ramos (pp) | Δ mutação (pp) | Justificativa para ND |
|---|---|---|---|---|---|
| aluguel | Completa − Sem código | 0.0 | +2.1 | +7.5 | não se aplica |
| aluguel | Completa − Sem especificação | -1.9 | 0.0 | +2.5 | não se aplica |
| aluguel | Completa − Sem análise | -1.9 | 0.0 | +2.5 | não se aplica |
| poquer | Completa − Sem código | 0.0 | 0.0 | 0.0 | não se aplica |
| poquer | Completa − Sem especificação | 0.0 | +2.2 | +2.8 | não se aplica |
| poquer | Completa − Sem análise | 0.0 | +2.2 | +2.8 | não se aplica |
| academico | Completa − Sem código | 0.0 | 0.0 | -11.1 | não se aplica |
| academico | Completa − Sem especificação | 0.0 | 0.0 | 0.0 | não se aplica |
| academico | Completa − Sem análise | 0.0 | +4.5 | 0.0 | não se aplica |

## Discussão

Para cada funcionalidade, citem IDs dos casos, métodos JUnit ou trechos das evidências. Comparem as quatro suítes lado a lado e expliquem as diferenças e o efeito da análise do grupo. Expliquem os test smells mais relevantes com exemplos das suítes. Identifiquem regras omitidas, redundâncias ou oráculos fracos quando observados e indiquem como revisariam os testes.

- aluguel: **[RASCUNHO, revisar]** Mutantes mortos: Completa 36/40 (90,0%), Sem código 33/40 (82,5%), Sem especificação 35/40 (87,5%) e Sem análise 35/40 (87,5%). Na comparação principal, Completa − Sem análise = +2,5 pp em mutação: um mutante, o limite `quilometrosExcedentes <= 300` (l. 114), que só a Completa matou. Como cada condição tem uma única consulta, diferenças de um ou dois mutantes podem refletir a variação da LLM e não apenas o bloco retirado.

  O efeito mais claro da análise está nos oráculos. Foram excluídos 12 testes: 1 na Completa, 5 na Sem código, 2 na Sem especificação e 4 na Sem análise. Os erros se repetem: em 6 testes a LLM esqueceu o desconto de 5% para 3–6 diárias (por exemplo, `SuiteSemAnalise$Quilometragem.semCustoQuandoDentroDaFranquia` esperava 540,00, e o correto é 513,00); em 3, cobrou o atraso de 2–3 h uma única vez, e não "por hora" (`SuiteSemAnalise$Atraso.atraso2HorasCusto20PorcentoPorHora` cita a regra no nome, mas calcula 216,00 em vez de 252,00). O único erro da Completa vai na direção oposta: `atrasoIntegral` aplicou 5% de desconto a 2 diárias, que estão na faixa sem desconto, e o próprio comentário mostra a dúvida (`sem desconto (<=2? no, <=6 =>5%)`). Há ainda dois oráculos sem relação com a regra, `descontoDuracaoZero` (2 diárias com o valor de 1) e `resultScaleAndRounding` (1077,30 em vez de 718,20). As exclusões também criaram lacunas: a Sem código perdeu os dois testes de atraso parcial, e por isso o limite `horasAtraso <= 3` (l. 145) sobrevive apenas nela.

  Fronteiras: em todas as condições sobrevivem os mutantes `ConditionalsBoundaryMutator` de `numeroDiarias <= 6` (l. 64), `<= 14` (l. 68), `quilometrosExcedentes <= 0` (l. 103) e `<= 100` (l. 110). Nenhuma suíte usa 6 nem 14 diárias, embora a análise liste 7 e 15 como valores-limite: a LLM testou valores do início e do interior das faixas, mas não o último valor da faixa anterior.

  Test smells: o tsDetect mediu apenas Sem código (27 métodos, 48 ocorrências: Lazy Test 27 e Magic Number Test 21) e Sem especificação (23 métodos, 29 ocorrências: Lazy Test 25, Assertion Roulette 2, Eager Test 1 e Magic Number Test 1). Lazy Test é esperado, porque todos os testes chamam o único método público `calcularCustoLocacao`. A diferença em Magic Number Test (21 contra 1) reflete a forma das asserções, não a ausência de valores fixos: as duas suítes comparam o resultado com literais `new BigDecimal("…")` calculados à mão e mantêm comentários com essas contas (20 na Sem especificação e 13 na Sem código). As Assertion Roulette e o Eager Test vêm de `shouldThrowNPEWhenAnyArgumentIsNull`, que testa os três nulos no mesmo método. Completa e Sem análise ficaram ND (`@Nested`). Na inspeção manual, a Completa tem 21 comentários com contas e nenhuma das quatro suítes usa mensagem nas asserções; os oráculos errados estão justamente nessas contas manuais.

  Revisão proposta: na análise, exigir o limite e o valor anterior (6/7 e 14/15 diárias; excedente de 0/1, 100/101 e 300/301 km) e explicitar na tabela de decisão que o desconto por duração vale para 3–6 diárias e que o atraso parcial é cobrado por hora; nos testes, trocar números mágicos por constantes nomeadas por regra.
- poquer: **[RASCUNHO, revisar]** Todas as condições ficam no teto ou perto dele: 45/45 linhas e 35 ou 36 de 36 mutantes mortos. Completa − Sem análise = +2,8 pp em mutação e +2,2 pp em ramos, um único mutante: o `RemoveConditionalMutator` em `this.valores.size() != 5 || this.naipes.size() != 5` (l. 15). A Completa tem um teste específico para a lista de naipes (`tamanhoInvalidoNaipesDeveLancarIllegalArgumentException`). Já a Sem especificação testa tamanhos inválidos só com as duas listas do mesmo tamanho (4 e 4, 6 e 6), de modo que a verificação dos naipes nunca decide sozinha, e a Sem análise também não isola esse caso. A análise do grupo lista os tamanhos das duas listas como valores-limite separados, mas a Sem especificação também recebeu a análise e não separou os casos, então o efeito não é sistemático.

  Exclusões: `SuiteCompleta$Classification.ordemArbitrariaMantemClassificacao` monta CINCO, AS, DEZ, VALETE, DAMA e espera sequência real; falta o REI, e o resultado correto é `CINCO_DO_MESMO_NAIPE`. `elementoNulo` falhou em Sem especificação e Sem análise porque monta a entrada com `List.of(..., null, ...)`, que lança NPE antes de chamar `new Mao`; a regra "elemento nulo provoca NPE" fica sem teste válido nessas suítes. Ajuste de compilação: Sem especificação usou `ValorCarta.SEVEN` duas vezes.

  Test smells: ND nas quatro suítes (`@Nested`). Na inspeção manual, nenhuma asserção tem mensagem, e `SuiteSemEspecificacao.sequenciaInvalida` chama o código de produção três vezes no mesmo teste (Eager Test). Os erros com `List.of` são defeitos do teste que o tsDetect não acusaria.

  Revisão proposta: acrescentar à análise a obrigação de cobrir cada operando da validação de tamanho isoladamente. Para comparar condições numa funcionalidade que satura, usar também a proporção de regras da tabela de decisão exercitadas por um caso válido.
- academico: **[RASCUNHO, revisar]** Linhas (22/23) são iguais nas quatro condições. Mutação: Completa 19/27 (70,4%), Sem código 22/27 (81,5%), Sem especificação 19/27 (70,4%) e Sem análise 19/27 (70,4%). Na comparação principal, Completa − Sem análise = 0,0 pp em mutação e +4,5 pp em ramos (Sem análise cobre 21/22 ramos). Nesta funcionalidade, a análise não aumentou a força da suíte completa.

  A explicação está nos valores escolhidos. A análise do grupo registra 0%, 75% e 100% como valores-limite da frequência, mas a Completa usa apenas −1, 70, 80, 90 e 101. Por isso sobrevivem os mutantes de `frequencia < 0 || frequencia > 100` (l. 24) e `frequencia < 75` (l. 35 e 37). A Sem código é a única suíte que testa 74 e 75 e mata o mutante da l. 37, além dos limites de média em `media >= 7` (l. 40) e `media >= 5` (l. 44), o que a deixa 11,1 pp acima da Completa. Ela recebeu a especificação e a análise, mas não o código; ou seja, a análise estava presente nas duas suítes, e a diferença está em a LLM ter ou não transformado o valor-limite em caso de teste. Em todas as condições sobrevivem os mutantes das l. 24, 35 e 52: nenhuma suíte usa frequência 0 ou 100, nota 0 ou 10, nem média abaixo de 3 com frequência 74/75.

  Exclusão: `SuiteSemEspecificacao$ArredondamentoMedia.mediaArredondaParaCimaIgualTres` espera REMF para notas 2,95 com frequência 70%. A média arredondada é 3,0, então o resultado é REPF. O próprio comentário do teste chega à regra certa (`Wait rule: media>=3 and freq<75 => REPF // corrigindo:`), mas a asserção ficou errada. Essa é também a única suíte em que sobrevive o limite `media < 3` (l. 34), possivelmente porque o caso excluído era o que exercitava a média 3,0 com frequência insuficiente.

  Test smells: ND nas quatro suítes (`@Nested`). Na inspeção manual: (a) rastreabilidade: Completa e Sem especificação, que receberam a análise com código, citam as 12 regras R01–R12 da tabela de decisão do grupo no `@DisplayName`; Sem código e Sem análise não citam nenhuma. (b) *Eager Test* e *Assertion Roulette*: `SuiteSemEspecificacao.notaNulaDeveLancarNPE` e `notaNaoFinitaDeveLancarIAE` agrupam três ou quatro casos num único `assertAll`, sem mensagens; `SuiteSemAnalise.notasNulasLancamNPE` repete o padrão. (c) Nenhuma asserção das quatro suítes tem mensagem.

  Revisão proposta: transformar cada valor-limite da análise em obrigação explícita de testar o limite e o vizinho (frequência 74/75, 0 e 100; notas 0 e 10; médias 2,9/3,0, 4,9/5,0 e 6,9/7,0), em vez de apenas descrever as classes que ele separa.
