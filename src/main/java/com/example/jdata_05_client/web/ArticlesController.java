package com.example.jdata_05_client.web;

import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.annotation.RegisteredOAuth2AuthorizedClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;

import static org.springframework.security.oauth2.client.web.reactive.function.client.ServletOAuth2AuthorizedClientExchangeFilterFunction.oauth2AuthorizedClient;

@RestController
public class ArticlesController {
    private final WebClient webClient;

    public ArticlesController(WebClient webClient) {
        this.webClient = webClient;
    }

    @GetMapping(value = "/articles")
    public String[] getArticles(
            // доступ будем иметь только в том случае, если авторизованы
            // Как мы это поймем (признак авторизации) - нам передадут бин OAuth2AuthorizedClient
            // Причем зарегистрированный на имя "articles-client-authorization-code"
            @RegisteredOAuth2AuthorizedClient("articles-client-authorization-code") OAuth2AuthorizedClient autorizedClient
    ) {
        // Что делаем:
        return this.webClient  // отправляем с помощью вебКлиента
                .get() // гет-запрос
                .uri("http://127.0.0.1:8090/articles") // по адресу сервера ресурсов
                .attributes(oauth2AuthorizedClient(autorizedClient)) // в аттрибуты добавляем OAuth2AuthorizedClient
                .retrieve() // отправляем наконец сформированный запрос
                .bodyToMono(String[].class) // возвращаемый тип отправленного запроса (для парсинга используется - сервер ресурсов возвращает список строк)
                .block(); // т.к. у нас реактивный подход к асинхронному программированию, block позволяет асинхронный запрос выполнить синхронно
        // т.е. мы заблокируемся, пока не вернется ответ, и в ответе распарсим и вернем строки из сигнатуры public String[] getArticles
    }
}
