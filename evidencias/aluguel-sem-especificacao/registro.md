# Registro de execução

- Perfil: aluguel-sem-especificacao
- Consulta e tentativas: [`tentativas/001/metadados.json`](tentativas/001/metadados.json)
- Estado final da geração: ok
- Ocorrências e decisões do grupo: 2 teste(s) excluído(s) com `@Disabled` por oráculo incorreto ou erro de construção; política única nas quatro condições (excluir, sem corrigir o resultado esperado). Execução anterior às exclusões em [`execucao-original.log`](execucao-original.log).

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

Nenhum.

## Histórico de ajustes

| Caso ou método | Situação original | Alteração ou exclusão | Motivo e regra da especificação, se aplicável |
|---|---|---|---|
| Declaração de pacote | `package br.com.aluguelcarros.test;` | package br.com.aluguelcarros; | Integração: o perfil Maven executa a classe no pacote da funcionalidade. |
| Nome da classe | `class CalculadoraCustoLocacaoTest` | class SuiteSemEspecificacao | Integração: o perfil Maven seleciona a classe da condição. |
| fullInsuranceCost | `Esperava 675.00; obtido 648.00` | Excluído com @Disabled (código original preservado) | Oráculo incorreto: omitiu o desconto por duração de 5% para 3–6 diárias previsto na especificação. 540 × 0,95 + 135 = 648,00. |
| resultScaleAndRounding | `Esperava 1077.30; obtido 718.20` | Excluído com @Disabled (código original preservado) | Oráculo incorreto: valor sem relação com as regras. ECONOMICO, PRATA, 7 diárias: 840 × 0,90 × 0,95 = 718,20. |
