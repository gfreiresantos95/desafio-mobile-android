# Planejamento

Este documento divide o desenvolvimento do app em etapas e tarefas pequenas. Cada tarefa vira uma branch `feature/*` (ou `chore/*`, `docs/*`) a partir da `develop`, com um PR de volta para a `develop`. Ao final de cada etapa, a seção **Documentação** do README recebe um resumo do que foi feito e das decisões tomadas.

## Visão geral da solução

```
Data Dragon (CDN da Riot) ──► Retrofit/serialização ──► Repository ──► Room (cache offline)
                                                            │
                                                            ▼
                                     Paging 3 (paginação local sobre o Room)
                                                            │
                                                            ▼
                                          ViewModel (StateFlow / PagingData)
                                                            │
                                                            ▼
                                    Compose: carrossel (5) + lista vertical infinita
```

- **Fonte de dados:** Data Dragon (`versions.json` e `champion.json`). É pública e não exige API key.
- **Paginação:** o `champion.json` traz todos os campeões de uma vez. A lista inteira é salva no Room e o Paging 3 pagina a partir do banco. Isso atende ao scroll infinito e ao uso offline ao mesmo tempo.
- **Carrossel x lista:** o carrossel mostra os 5 primeiros campeões da ordenação escolhida e a lista começa no 6º, então nenhum campeão se repete.
- **Atualização:** a versão do patch (`versions.json`) é guardada junto com o cache. Os dados só são baixados de novo quando sai um patch novo.

## Stack proposta

| Tema | Escolha proposta | Observação |
|------|------------------|------------|
| UI | Jetpack Compose + Material 3 | Já configurado no template |
| Arquitetura | MVVM + camadas `data` / `domain` / `ui` | Clean Architecture enxuta, módulo único no início |
| Assincronia | Coroutines + Flow | Substitui a opção RxJava |
| Injeção de dependência | Hilt | Integração nativa com ViewModel e Compose |
| Rede | Retrofit + OkHttp + kotlinx.serialization | |
| Cache de dados | Room | Base do modo offline |
| Paginação | Paging 3 (`paging-compose`) | |
| Imagens | Coil 3 | Cache em memória e em disco |
| Navegação | Navigation Compose | Só se houver tela de detalhe |
| Testes | JUnit, MockK, Turbine, kotlinx-coroutines-test, MockWebServer, Compose UI Test | |
| Qualidade | Android Lint + ktlint ou detekt | |
| CI | GitHub Actions (build, testes, lint) | |

As escolhas desta tabela são propostas e serão confirmadas na Etapa 1.

## Etapas

### Etapa 0: preparação ✅
- [x] Criar o projeto Android (template Compose)
- [x] Gerar o `CLAUDE.md` com o contexto do projeto
- [x] Revisar o `.gitignore`
- [x] Commit inicial na `develop`

### Etapa 1: planejamento e requisitos
- [x] Escrever este plano (`docs/PLANEJAMENTO.md`)
- [ ] Preencher as colunas de novos requisitos e diferenciais no README
- [ ] Fechar as decisões em aberto (ver abaixo)

### Etapa 2: fundação técnica
- [ ] Adicionar as dependências da stack ao `libs.versions.toml`
- [ ] Configurar o Hilt (`Application`, `@AndroidEntryPoint`)
- [ ] Criar a estrutura de pacotes (`data`, `domain`, `ui`, `di`)
- [ ] Configurar o ktlint/detekt
- [ ] Criar o pipeline de CI no GitHub Actions (build, testes unitários, lint)

### Etapa 3: camada de rede
- [ ] Criar o cliente do Data Dragon (`versions.json`, `champion.json` em `pt_BR`)
- [ ] Criar os DTOs e os mappers DTO → modelo de domínio
- [ ] Montar as URLs de imagem (ícone, splash, loading)
- [ ] Testes com MockWebServer (sucesso, erro HTTP, JSON inválido)

### Etapa 4: cache offline
- [ ] Criar a entidade e o DAO do Room para os campeões e a versão do patch
- [ ] Implementar o repository offline-first: lê do banco e atualiza da rede quando a versão muda
- [ ] Testes do repository e do DAO

### Etapa 5: paginação
- [ ] Criar o `PagingSource` do Room começando depois dos 5 do carrossel
- [ ] Criar o caso de uso que expõe o carrossel (5 itens) e a lista paginada
- [ ] Testes garantindo que nenhum campeão aparece nos dois

### Etapa 6: tela principal
- [ ] Carrossel superior com 5 campeões (`HorizontalPager`)
- [ ] Lista vertical com scroll infinito (`LazyColumn` + `collectAsLazyPagingItems`)
- [ ] Card do campeão: imagem, nome, título e tags
- [ ] Estados de carregamento, erro (com "tentar novamente"), lista vazia e offline
- [ ] Layout que se adapta a telas pequenas e grandes e a fontes aumentadas
- [ ] Testes do ViewModel e testes de UI do Compose

### Etapa 7: tela de detalhe (diferencial)
- [ ] Navegação lista → detalhe
- [ ] Detalhe com lore, habilidades e skins (`champion/{id}.json`)

### Etapa 8: acabamento
- [ ] Revisar acessibilidade (content descriptions, contraste)
- [ ] Ícone e nome do app
- [ ] README final: screenshots, bibliotecas e versões, roadmap e melhorias

## Decisões em aberto

1. **Ordenação e critério do carrossel:** ordem alfabética, aleatória a cada abertura ou campeões "em destaque"?
2. **Idioma dos dados:** `pt_BR` fixo ou seguir o idioma do aparelho?
3. **Tela de detalhe:** entra no escopo ou fica no roadmap?
4. **Lint:** ktlint ou detekt?
5. **Modularização:** manter módulo único ou separar por camadas/features mais adiante?
