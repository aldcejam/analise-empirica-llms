# Registro de execução

- Perfil: aluguel-sem-analise
- Consulta e tentativas: [`tentativas/001/metadados.json`](tentativas/001/metadados.json)
- Estado final da geração: ok
- Ocorrências e decisões do grupo: 4 teste(s) excluído(s) com `@Disabled` por oráculo incorreto ou erro de construção; política única nas quatro condições (excluir, sem corrigir o resultado esperado). Execução anterior às exclusões em [`execucao-original.log`](execucao-original.log).

## Arquivos do perfil

| Evidência | Caminho relativo a este registro |
|---|---|
| Prompt enviado | `prompt.md` |
| Corpo completo da requisição enviada, com instruções de sistema quando usadas e sem credenciais | `requisicao.json` |
| Respostas e metadados por tentativa | `tentativas/NNN/` |
| Saída da execução Maven | `execucao.log` |
| Surefire | `surefire/` |
| JaCoCo | `jacoco/` |
| PIT | `pit/` |
| tsDetect | `tsdetect/test-smells.csv` e `tsdetect/summary.json` |

Copiem os relatórios gerados mantendo os nomes originais. Listem abaixo os arquivos ou relatórios indisponíveis e os motivos.

tsDetect: `ND`. A suíte gerada agrupa os testes, no todo ou em parte, em classes `@Nested`. O tsDetect só reconhece métodos da classe de nível superior, e `scripts/quality.py` interrompe a medição ("Arquivo sem testes reconhecidos pelo tsDetect" ou abrangência divergente do Surefire). Reorganizar as classes aninhadas alteraria o código gerado além do ajuste mínimo. `tsdetect/test-smells.csv` foi preservado como saída parcial, mas não há `summary.json`.

## Histórico de ajustes

| Caso ou método | Situação original | Alteração ou exclusão | Motivo e regra da especificação, se aplicável |
|---|---|---|---|
| Nome da classe | `class CalculadoraCustoLocacaoTest` | class SuiteSemAnalise | Integração: o perfil Maven seleciona a classe da condição. |
| atraso2HorasCusto20PorcentoPorHora | `Esperava 216.00; obtido 252.00` | Excluído com @Disabled (código original preservado) | Oráculo incorreto: o atraso de 2–3 h cobra 20% da diária sem desconto por hora; 2 h → 2 × 36 = R$ 72. 180 + 72 = 252,00 (o nome do teste cita a regra, mas o cálculo não). |
| seguroCompletoCustoPorDiaria | `Esperava 975.00; obtido 933.00` | Excluído com @Disabled (código original preservado) | Oráculo incorreto: omitiu o desconto por duração de 5% para 3–6 diárias previsto na especificação. 840 × 0,95 + 135 = 933,00. |
| semCustoQuandoDentroDaFranquia | `Esperava 540.00; obtido 513.00` | Excluído com @Disabled (código original preservado) | Oráculo incorreto: omitiu o desconto por duração de 5% para 3–6 diárias previsto na especificação. 540 × 0,95 = 513,00. |
| tarifa1_50AcimaDe300Excedente | `Esperava 1080.00; obtido 1056.00` | Excluído com @Disabled (código original preservado) | Oráculo incorreto: omitiu o desconto por duração de 5% para 3–6 diárias previsto na especificação. 480 × 0,95 + 600 = 1056,00. |
