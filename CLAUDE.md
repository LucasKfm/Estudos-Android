# EstudosAndroid

## Sobre o projeto

Projeto de **estudos** de Android. O objetivo é aplicar na prática o conhecimento de artigos lidos.

É um aplicativo **sample**, que cresce conforme novos artigos/temas são implementados. Cada tema vira um exemplo independente dentro do app.

- Pacote/namespace: `com.app4funbr.estudosandroid`
- Linguagem: Kotlin
- UI: Jetpack Compose

## Estrutura do app

- A tela inicial é uma **lista de exemplos**. Cada item da lista leva para o sample correspondente.
- Cada novo artigo estudado = um novo item na lista + uma nova feature isolada.
- Os exemplos não devem depender uns dos outros. Código compartilhado fica em uma área comum (ex.: `core`/`common`).
- Ao adicionar um exemplo, registre-o na lista da tela inicial.

## Arquitetura

- Usar **Clean Architecture**, separando as camadas:
  - `presentation`: composables, ViewModels e estados de UI
  - `domain`: modelos, casos de uso e interfaces de repositório
  - `data`: implementações de repositório e fontes de dados
- Organizar por feature (um pacote por exemplo), cada uma com suas camadas.
- A dependência aponta sempre para dentro: `presentation` -> `domain` <- `data`. O `domain` não conhece Android nem frameworks.
- Aplicar o princípio **KISS**: a solução mais simples que demonstre o conceito do artigo.
  - Não criar abstrações, camadas ou casos de uso sem necessidade real.
  - Se o exemplo é pequeno, a estrutura também deve ser pequena. O foco é o conceito estudado, não a arquitetura.

## Injeção de dependência

- Usar **Koin** por padrão.
- Usar **Dagger/Hilt** apenas quando o artigo estudado for sobre Dagger/Hilt.
- Módulos Koin organizados por feature.

## Compose: composables pequenos

Evitar composables grandes. Quebrar a tela em composables pequenos, com nomes claros, que são compostos dentro de outros.

Exemplo:

```kotlin
@Composable
fun ExampleScreen() {
    Column {
        Header()
        Body()
        Footer()
    }
}
```

Regras:
- Cada composable tem **uma responsabilidade** e um nome que diz o que ele faz (`Header()`, `Body()`, `Footer()`, `TabBar()`, `Button()` etc.).
- A tela principal apenas **compõe** os blocos; o detalhe fica nos composables filhos.
- Composables filhos recebem dados e callbacks por parâmetro (state hoisting) e aceitam `modifier: Modifier = Modifier`.
- **Toda screen precisa de um `@Preview`** (função `private`, com o sufixo `Preview`, envolta no `EstudosTheme`). Composables filhos reutilizáveis também devem ter preview quando o visual não for trivial.

## Documentação

- Documentar com **KDoc** as classes, funções e composables relevantes.
- Os comentários devem explicar o **porquê** e o conceito do artigo aplicado, não repetir o que o código já diz.
- No topo de cada exemplo, uma KDoc curta com o tema e, se houver, o link/nome do artigo de origem.

## Convenções gerais

- Código em Kotlin idiomático; nomes de classes, funções e variáveis em inglês.
- Comentários, KDoc e comunicação em português.
- Dependências declaradas no version catalog (`gradle/libs.versions.toml`).
- Mudanças pequenas e focadas; um exemplo por vez.

## Fluxo de trabalho (Git)

O repositório já está conectado ao GitHub (`origin`). Conforme cada recurso/exemplo é desenvolvido:

1. Criar uma branch a partir da `main` (ex.: `feature/nome-do-exemplo`). Nunca commitar direto na `main`.
2. Fazer commits pequenos e descritivos, em português.
3. Dar push da branch e abrir um **Pull Request** (MR) com `gh pr create`, descrevendo o tema/artigo estudado.
4. Um recurso = uma branch = um PR. Não fazer merge sem o usuário pedir.
5. Não commitar arquivos de configuração local (`local.properties`, `.idea/` não versionado, segredos).

## README

O `README.md` deve apontar para os recursos desenvolvidos. Ao concluir um exemplo, atualizar a tabela **Recursos** do README no mesmo PR, com nome, descrição curta, link para o código (pasta da feature) e link do artigo de origem.
