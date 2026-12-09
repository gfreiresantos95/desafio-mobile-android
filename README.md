# Champions

## Sobre
Este projeto nasceu de um desafio técnico usado em um processo seletivo para avaliar qualidade, arquitetura e organização de código no git. O objetivo era desenvolver um aplicativo Android nativo que mostrasse os personagens da Marvel. Hoje, uso o projeto para estudar desenvolvimento agêntico com o Claude Code.

Como a API da Marvel foi descontinuada, optei por usar os dados de League of Legends disponibilizados pela Riot Games. No lugar dos personagens da Marvel, o app mostra os campeões do jogo.

Mais informações: [Riot Games Developer Portal](https://developer.riotgames.com/docs/portal)

## Requisitos
Abaixo estão os requisitos básicos do desafio original. Como alguns deles estão desatualizados, a coluna da direita registra os requisitos atuais, para fins de comparação. Os itens marcados como "a definir" serão fechados na etapa de planejamento.

| Requisitos Antigos | Novos Requisitos |
|--------------------|------------------|
| Versão mínima do SDK: 21 | Versão mínima do SDK: 24 (mínimo das versões atuais do Jetpack Compose e do Android Gradle Plugin) |
| Tela deve ajustar em devices menores | A definir |
| Utilizar Kotlin | Kotlin 2.2 |
| Boa arquitetura, pode ser (mvc, mvp, mvvm, clean etc) | A definir |
| RxJava ou Coroutines | A definir |
| Testes unitários | A definir |
| Cache de imagens | A definir |
| Tratamentos de erros | A definir |
| Padrão de Projeto e boas práticas de Orientação a Objetos | A definir |
| Google AAC (Android Architecture Components) | A definir |

## Diferenciais
| Diferenciais Antigos | Novos Diferenciais |
|----------------------|--------------------|
| Construir layouts com Constraints | Interface em Jetpack Compose |
| Trabalhar offline (cache dos dados) | A definir |
| Injeção de dependência (dagger, koin, kodein) | A definir |

## Itens Obrigatórios
* Carrossel superior com 5 campeões
* Uma lista vertical abaixo do carrossel com os campeões seguintes, sem repetir
* Scroll infinito
* As informações exibidas ficam a critério, por exemplo: nome, descrição, imagens ou outras informações dos campeões

## Documentação
Registro de cada etapa do desenvolvimento: o que foi feito, como e por quê.

### Passo 0: Preparação
- Projeto Android criado no Android Studio com o template *Empty Compose Activity* (Android Gradle Plugin 9, Kotlin 2.2, Material 3).
- `CLAUDE.md` gerado com o comando `/init` do Claude Code e ajustado com o contexto do projeto. Ele orienta as próximas sessões do agente.
- `.gitignore` revisado: ficam fora do repositório as saídas de build, configurações locais e da IDE, artefatos de release e arquivos com chaves.

### Passo 1: Planejamento
- O desenvolvimento foi dividido em etapas e tarefas no documento [docs/PLANEJAMENTO.md](docs/PLANEJAMENTO.md), que também traz a stack proposta e as decisões em aberto.
- A fonte de dados escolhida é o **Data Dragon**, a CDN pública da Riot, que não exige chave de API. Como ele devolve todos os campeões de uma vez, o scroll infinito será feito com paginação local sobre um cache no banco de dados. O mesmo cache permite usar o app offline.

## Importante
**Este projeto é de uso acadêmico e pessoal e não tem nenhuma relação com a empresa responsável pelo repositório original nem com qualquer outra organização privada ou pública.**
