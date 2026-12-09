# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Contexto do projeto

Antigo desafio técnico de processo seletivo (Android), reaproveitado como projeto pessoal de estudo de **desenvolvimento agêntico com Claude Code**. O desafio original usava a Marvel API, que foi descontinuada; o app agora lista **campeões de League of Legends** com dados da Riot Games (daí o pacote `champions`). Os "personagens" do README são os campeões.

Estado atual: apenas o template "Empty Compose Activity" do Android Studio (`MainActivity` com `Greeting`), sem nenhuma feature implementada.

### Requisitos

O `README.md` é a fonte da verdade. Ele compara os requisitos e diferenciais **antigos** (do desafio de 2020: minSdk 21, MVVM/Clean, RxJava/Coroutines, AAC, testes unitários, cache de imagens, tratamento de erros, offline, DI, constraints) com uma coluna de **novos requisitos** modernizados, ainda parcialmente "a definir". Quando os novos estiverem definidos, eles prevalecem; até lá, consulte o usuário em vez de presumir.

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

O `champion.json` retorna a lista inteira de uma vez, sem paginação no servidor: o scroll infinito precisa paginar localmente (ex.: a partir do cache em banco). Só as APIs autenticadas da Riot exigem `X-Riot-Token`; se forem usadas, a chave vai em `local.properties` (exposta via `BuildConfig`), nunca no código.

### Outros pontos

- Projeto pessoal e acadêmico, sem relação com a empresa do desafio original: não use o nome nem a marca dessa empresa no código, nas strings ou nos recursos do app.
- Branches: desenvolvimento em `develop` e PRs para `main`.
- O plano de etapas, a stack proposta e as decisões em aberto estão em `docs/PLANEJAMENTO.md`. Marque as tarefas concluídas lá e, ao fim de cada etapa, registre um novo "Passo N" na seção **Documentação** do README (o que foi feito, como e por quê).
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

Testes unitários ficam em `app/src/test/`, instrumentados/Compose UI em `app/src/androidTest/`.
