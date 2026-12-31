# Estudos-Android

Projeto de **estudos** de Android. É um app sample que aplica na prática o conhecimento de artigos lidos. Cada tema estudado vira um exemplo na lista da tela inicial.

## Stack

- Kotlin + Jetpack Compose
- Clean Architecture (princípio KISS)
- Injeção de dependência com Koin (Dagger/Hilt só quando o artigo for sobre isso)

## Recursos

| Recurso | Descrição | Código | Artigo |
|---------|-----------|--------|--------|
| computedStateOf vs derivedStateOf | Quando pular o cache do `derivedStateOf` compensa. Quatro demos: scroll, formulário, catálogo e combinado. | [`computedstate/`](app/src/main/java/com/app4funbr/estudosandroid/computedstate) | [Skip the Cache: When computedStateOf Beats derivedStateOf in Compose](https://proandroiddev.com/skip-the-cache-when-computedstateof-beats-derivedstateof-in-compose-699df7098af5) |

## Como rodar

1. Abra o projeto no Android Studio.
2. Sincronize o Gradle.
3. Execute o módulo `app` em um emulador ou dispositivo.
