# Registro de execução

- Perfil: poquer-sem-especificacao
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
| Nome da classe | `class MaoTest` | class SuiteSemEspecificacao | Integração: o perfil Maven seleciona a classe da condição. |
| Constantes de ValorCarta | `ValorCarta.SEVEN (2 ocorrências)` | ValorCarta.SETE | Compilação: a constante não existe; o prompt informa os nomes em português. Mesmo valor de carta pretendido. |
| elementoNulo | `NullPointerException lançada fora do assertThrows` | Excluído com @Disabled (código original preservado) | Erro de construção do teste: List.of rejeita null ao montar a entrada, antes de chamar o construtor de Mao. A regra de elemento nulo não é exercitada. |
