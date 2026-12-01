# Passos do trabalho: o que foi feito e o que falta

Grupo: Aldcejam Junior, Maria Luiza, Felipe Coutinho
Entrega final: **08/12**

Este arquivo resume o andamento para o grupo. O que vale para a correção está em [`relatorio-llm.md`](relatorio-llm.md) e em `evidencias/`.

## Resumo rápido

| Etapa | Situação | Onde está |
|---|---|---|
| 1. Acesso à LLM (Groq Free) e piloto | ✅ Feito | `evidencias-piloto/` |
| 2. Análises caixa-preta e caixa-branca | ✅ Feito | `analises/` |
| 3. 12 prompts congelados e manifesto | ✅ Feito | `plano-llm/` |
| 4. 12 consultas à LLM | ✅ Feito | `evidencias/<perfil>/tentativas/` |
| 5. Transcrição das suítes | ✅ Feito | `src/test/java/br/com/*/Suite*.java` |
| 6. Revisão dos testes e exclusões | ✅ Feito | `evidencias/<perfil>/registro.md` |
| 7. Medições (Surefire, JaCoCo, PIT, tsDetect) | ✅ Feito | `evidencias/<perfil>/` |
| 8. Relatório: dados e tabelas | ✅ Feito | `relatorio-llm.md` |
| 9. Relatório: discussão | ⚠️ **Rascunho, precisa ser revisado** | `relatorio-llm.md`, seção Discussão |
| 10. Entrega | ⏳ Pendente | ver "O que falta" |

Cada etapa tem um commit próprio no histórico do repositório (`git log`).

## O que foi feito

### 1. Acesso à LLM
- API da Groq no **plano Free**, com o script do professor sem alterações (`scripts/gerar_testes_llm.py`).
- Modelo `openai/gpt-oss-120b`, temperatura 0, limite de 4.096 tokens de conclusão e esforço de raciocínio baixo.
- A chave fica no arquivo `.env`, que **não vai para o Git**. Use `.env.example` como modelo e peça a chave ao Aldcejam.
- O piloto respondeu `piloto: ok`.

### 2. Análises
- Os arquivos `analises/aluguel.md`, `analises/poquer.md` e `analises/academico.md` têm as classes de equivalência, os valores-limite, as tabelas de decisão e as obrigações de cobertura feitas pelo grupo.

### 3. Prompts
- `python3 scripts/gerar_testes_llm.py preparar` gerou os 12 prompts (4 condições × 3 funcionalidades) e o `manifesto.json` com os hashes.
- `verificar` confirmou os 12. O plano foi congelado antes das consultas.

### 4. Consultas
- `python3 scripts/gerar_testes_llm.py gerar` fez as 12 consultas. Todas terminaram com HTTP 200 e sem truncamento.
- O aluguel sem código recebeu um HTTP 429 (limite de tokens por minuto do plano Free) na primeira tentativa. O script esperou e a segunda tentativa funcionou. Isso está registrado.

### 5. Transcrição
Cada resposta foi copiada para a classe `Suite*` do perfil, só com ajustes mínimos para compilar:
- nome da classe nas 12 suítes, e o pacote nas que vieram com `.test`;
- `ValorCarta.SEVEN` trocado por `SETE` no pôquer sem especificação;
- no aluguel sem código, foi removida uma asserção que chamava `roundingMode()`, método que não existe no `BigDecimal`. O resto do teste foi mantido.

Cada ajuste está registrado no `registro.md` do perfil.

### 6. Revisão dos testes
- 16 testes falharam. Em **todos** o erro estava no teste, não no código de produção. Cada caso foi conferido contra a especificação.
  - aluguel: 12, principalmente pelo desconto de 5% para 3 a 6 diárias e pelo atraso cobrado "por hora";
  - pôquer: 3, sendo 1 mão sem REI tratada como sequência real e 2 erros com `List.of(null)`;
  - acadêmico: 1.
- **Política única nas 12 suítes:** desativar o teste com `@Disabled("motivo")` e manter o código gerado, sem corrigir o valor esperado.
- A execução anterior às exclusões está em `evidencias/<perfil>/execucao-original.log`.

### 7. Medições
- Os 12 perfis foram medidos com `./mvnw -P<perfil>,medir,tsdetect verify`, a partir de um `target/` limpo.
- Os relatórios foram copiados para `evidencias/<perfil>/`: `surefire/`, `jacoco/`, `pit/`, `tsdetect/`, `execucao.log` e `registro.md`.
- **tsDetect:** mediu aluguel sem código e aluguel sem especificação. Nos outros 10 perfis ficou **ND**, porque as suítes usam classes `@Nested`, que a ferramenta não reconhece. O README manda registrar `ND` com justificativa e preservar a suíte medida, e foi o que fizemos. A discussão traz uma inspeção manual de smells.

Resultado principal (mutantes mortos):

| | Completa | Sem código | Sem especificação | Sem análise | Completa − Sem análise |
|---|---|---|---|---|---|
| aluguel | 90,0% | 82,5% | 87,5% | 87,5% | +2,5 pp |
| poquer | 100% | 100% | 97,2% | 97,2% | +2,8 pp |
| academico | 70,4% | 81,5% | 70,4% | 70,4% | 0,0 pp |

### 8. Relatório
- Identificação, ambiente, execuções, métricas, smells e comparação entre condições estão preenchidos.
- O `artifactId` no `pom.xml` é `AldcejamJunior-MariaLuiza-FelipeCoutinho`.

## O que falta

### 1. Revisar e reescrever a discussão do relatório (todos) ⚠️
É a parte que o professor avalia como contribuição do grupo. Hoje ela é um rascunho marcado com **[RASCUNHO, revisar]**.
- [ ] Ler a discussão de aluguel, pôquer e acadêmico.
- [ ] Conferir os casos citados nas suítes e nos registros (métodos, linhas e valores).
- [ ] Reescrever com as palavras do grupo e acrescentar a opinião de vocês.
- [ ] Retirar as marcações **[RASCUNHO, revisar]**.

Sugestão de divisão: uma funcionalidade por pessoa e uma leitura cruzada no final.

Ideias principais do rascunho:
- No aluguel, o efeito mais claro da análise está nos oráculos: a Completa teve 1 teste excluído, contra 4 na Sem análise e 5 na Sem código.
- Na mutação, a análise ajudou pouco: +2,5 pp no aluguel, +2,8 pp no pôquer e 0,0 pp no acadêmico.
- No acadêmico, a análise lista 75% como limite, mas a Completa nunca testa 74 ou 75. A Sem código testou e foi a melhor (81,5%).
- A LLM quase nunca testa o próprio limite, como 6 ou 14 diárias, ou frequência 0, 75 e 100. Isso explica a maioria dos mutantes sobreviventes.
- Melhoria proposta: na análise, exigir que o teste use o próprio limite e o valor vizinho.

### 2. Confirmar a forma de entrega com o professor (Aldcejam)
- [ ] Não temos permissão de envio no GitLab do IMD. Perguntar se o link deste repositório no GitHub serve.

### 3. Conferência final antes de entregar (todos)
- [ ] `./mvnw -Paluguel-completa test` (ou outro perfil) roda sem erro na máquina de cada um.
- [ ] Os links do relatório abrem os arquivos certos.
- [ ] Não há segredos no repositório. O `.env` nunca deve ser enviado.

## Como rodar

```sh
# uma suíte
./mvnw -Paluguel-completa test

# medição completa de um perfil (gera os relatórios em target/)
./mvnw -Paluguel-completa,medir,tsdetect verify
```

**Não** rode `gerar` nem `preparar` de novo: isso refaria as consultas ou mudaria o plano congelado e quebraria a rastreabilidade das evidências.
