# Registro de execução

- Perfil: academico-sem-especificacao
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
| Declaração de pacote | `package br.com.academico.test;` | package br.com.academico; | Integração: o perfil Maven executa a classe no pacote da funcionalidade. |
| Nome da classe | `class ConsolidacaoParcialTest` | class SuiteSemEspecificacao | Integração: o perfil Maven seleciona a classe da condição. |
| mediaArredondaParaCimaIgualTres | `Esperava REMF; obtido REPF` | Excluído com @Disabled (código original preservado) | Oráculo incorreto: notas 2.95 → 3.0, média 3.0 (não < 3) e frequência 70% → REPF. O próprio comentário do teste aponta a regra correta. |
