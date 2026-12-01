# Registro de execução

- Perfil: aluguel-sem-codigo
- Consulta e tentativas: [`tentativas/001/metadados.json`](tentativas/001/metadados.json), [`tentativas/002/metadados.json`](tentativas/002/metadados.json)
- Estado final da geração: ok
- Ocorrências e decisões do grupo: A tentativa 001 recebeu HTTP 429 (limite de tokens por minuto do plano Free); o script aguardou o intervalo indicado e a tentativa 002 retornou HTTP 200 com `finish_reason` `stop`. A suíte foi transcrita da tentativa 002. 5 teste(s) excluído(s) com `@Disabled` por oráculo incorreto ou erro de construção; política única nas quatro condições (excluir, sem corrigir o resultado esperado). Execução anterior às exclusões em [`execucao-original.log`](execucao-original.log).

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
| Nome da classe | `class CalculadoraCustoLocacaoTest` | class SuiteSemCodigo | Integração: o perfil Maven seleciona a classe da condição. |
| arredondamentoHalfUp | `assertEquals(RoundingMode.HALF_UP, result.round(new MathContext(0, RoundingMode.HALF_UP)).roundingMode());` | Asserção removida; o teste mantém assertEquals(2, result.scale()) | Compilação: faltava o import de MathContext e BigDecimal não possui o método roundingMode(); o modo de arredondamento não é uma propriedade observável do resultado. Única asserção do teste que não compila. |
| atrasoParcial | `Esperava 144.00; obtido 168.00` | Excluído com @Disabled (código original preservado) | Oráculo incorreto: o atraso de 2–3 h cobra 20% da diária sem desconto por hora; 2 h → R$ 48. 120 + 48 = 168,00. |
| fidelidadePrataSemDesconto | `Esperava 600.00; obtido 570.00` | Excluído com @Disabled (código original preservado) | Oráculo incorreto: omitiu o desconto por duração de 5% para 3–6 diárias previsto na especificação. 600 × 0,95 = 570,00. |
| combinacaoCompleta | `Esperava 2974.00; obtido 3086.00` | Excluído com @Disabled (código original preservado) | Oráculo incorreto: o atraso de 2–3 h cobra 20% da diária sem desconto por hora; 3 h → 3 × 56 = R$ 168. 2268 + 450 + 200 + 168 = 3086,00. |
| fidelidadeOuroSemDesconto | `Esperava 720.00; obtido 684.00` | Excluído com @Disabled (código original preservado) | Oráculo incorreto: omitiu o desconto por duração de 5% para 3–6 diárias previsto na especificação. 720 × 0,95 = 684,00. |
| descontoDuracaoZero | `Esperava 120.00; obtido 240.00` | Excluído com @Disabled (código original preservado) | Oráculo incorreto: o teste usa 2 diárias e espera o valor de 1 diária. 2 × 120 = 240,00. |
