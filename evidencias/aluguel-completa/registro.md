# Registro de execução

- Perfil: aluguel-completa
- Consulta e tentativas: [`tentativas/001/metadados.json`](tentativas/001/metadados.json)
- Estado final da geração: ok
- Ocorrências e decisões do grupo: 1 teste(s) excluído(s) com `@Disabled` por oráculo incorreto ou erro de construção; política única nas quatro condições (excluir, sem corrigir o resultado esperado). Execução anterior às exclusões em [`execucao-original.log`](execucao-original.log).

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
| Nome da classe | `class CalculadoraCustoLocacaoTest` | class SuiteCompleta | Integração: o perfil Maven seleciona a classe da condição. |
| atrasoIntegral | `Esperava 522.00; obtido 540.00` | Excluído com @Disabled (código original preservado) | Oráculo incorreto: aplicou 5% de desconto a 2 diárias, faixa sem desconto (1–2). 360 + 180 de atraso integral = 540,00. |
