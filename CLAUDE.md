# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Contexto do projeto

Antigo desafio técnico de processo seletivo (Android), reaproveitado como projeto pessoal de estudo de **desenvolvimento agêntico com Claude Code**. O desafio original usava a Marvel API, que foi descontinuada; o app agora lista **campeões de League of Legends** com dados da Riot Games (daí o pacote `champions`). Os "personagens" do README são os campeões.

Estado atual: apenas o template "Empty Compose Activity" do Android Studio (`MainActivity` com `Greeting`), sem nenhuma feature implementada.

### Requisitos

O `README.md` é a fonte da verdade. Ele compara os requisitos e diferenciais **antigos** (do desafio de 2020) com os **novos**, que prevalecem: Compose, MVVM com camadas `data`/`domain`/`ui`, Coroutines + Flow, Hilt, Room (offline-first), Paging 3, Coil 3, Android Lint + detekt e CI no GitHub Actions.

### Escopo por versão

- **Versão 1 (atual):** só a tela principal. Campeões na **ordem em que vêm da API**, dados em **`pt_BR` fixo**, **módulo único** `:app`.
- **Versão 2:** tela de detalhe (e Navigation Compose), ordenação baseada em análises e mudanças no idioma. Não implemente nada disso na versão 1.
- **Versão 3:** modularização. Até lá, não crie novos módulos Gradle; organize o código por pacotes.

Itens obrigatórios da tela principal:
- Carrossel superior com **5** campeões
- Lista **vertical** abaixo com os campeões seguintes, **sem repetir** os do carrossel
- Scroll infinito
- Informações exibidas ficam a critério (nome, título, descrição, imagens etc.)

### Fonte de dados

Portal da Riot: https://developer.riotgames.com/docs/portal. Os dados estáticos de campeões vêm do **Data Dragon** (CDN pública, sem API key):
- `https://ddragon.leagueoflegends.com/api/versions.json` → versão mais recente do patch
- `https://ddragon.leagueoflegends.com/cdn/{version}/data/pt_BR/champion.json` → todos os campeões (há também `champion/{id}.json` com detalhes)
- Imagens: `cdn/{version}/img/champion/{id}.png` (ícone), `cdn/img/champion/splash/{id}_0.jpg` e `cdn/img/champion/loading/{id}_0.jpg`

O `champion.json` retorna a lista inteira de uma vez, sem paginação no servidor: o scroll infinito pagina localmente a partir do cache no Room. O campo `data` é um objeto JSON (mapa), então guarde a posição original de cada campeão para preservar a ordem da API. Só as APIs autenticadas da Riot exigem `X-Riot-Token`; se forem usadas, a chave vai em `local.properties` (exposta via `BuildConfig`), nunca no código.

### Outros pontos

- Projeto pessoal e acadêmico, sem relação com a empresa do desafio original: não use o nome nem a marca dessa empresa no código, nas strings ou nos recursos do app.
- Branches: desenvolvimento em `develop` e PRs para `main`.
- O plano de etapas, a stack, as decisões (com justificativas) e o roadmap estão em `docs/PLANEJAMENTO.md`. Marque as tarefas concluídas lá e, ao fim de cada etapa, registre um novo "Passo N" na seção **Documentação** do README (o que foi feito, como e por quê).
- O README antigo pedia minSdk 21; o projeto usa `minSdk = 24` (mínimo das versões atuais do Compose/AGP).

## Stack e build

- Módulo único `:app`, pacote `com.gabrielfreire.champions`, UI em **Jetpack Compose** + Material 3 (tema em `ui/theme/`).
- **AGP 9.x** com Kotlin embutido: não há plugin `org.jetbrains.kotlin.android`; apenas `kotlin.compose` é aplicado. Não adicione o plugin Kotlin Android manualmente.
- Dependências e plugins centralizados no version catalog `gradle/libs.versions.toml` — adicione libs lá e referencie via `libs.*`.
- `compileSdk`/`targetSdk` 37, Java 11, Gradle 9.5, configuration cache habilitado.
- Regras R8 ficam em `app/src/main/keepRules/` (convenção do AGP 9, não `proguard-rules.pro`); minificação está desligada no release.

## Comandos

Use `./gradlew` (Git Bash) ou `.\gradlew.bat` (PowerShell).

```bash
./gradlew assembleDebug                 # build do APK debug
./gradlew installDebug                  # instala no device/emulador conectado
./gradlew testDebugUnitTest             # testes unitários (JVM)
./gradlew testDebugUnitTest --tests "com.gabrielfreire.champions.ExampleUnitTest"            # uma classe
./gradlew testDebugUnitTest --tests "com.gabrielfreire.champions.ExampleUnitTest.addition_isCorrect"  # um teste
./gradlew connectedDebugAndroidTest     # testes instrumentados (requer device/emulador)
./gradlew lintDebug                     # Android Lint
```

O detekt (com `detekt-formatting` e Compose Rules) será configurado na Etapa 2; quando estiver pronto, adicione o comando aqui.

Testes unitários ficam em `app/src/test/`, instrumentados/Compose UI em `app/src/androidTest/`.
