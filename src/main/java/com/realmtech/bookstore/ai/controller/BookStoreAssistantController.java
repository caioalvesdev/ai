package com.realmtech.bookstore.ai.controller;

import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("bookstore")
public class BookStoreAssistantController {

    private final OpenAiChatModel openAiChatModel;

    public BookStoreAssistantController(OpenAiChatModel openAiChatModel) {
        this.openAiChatModel = openAiChatModel;
    }

//    @GetMapping("informations")
//    public String bookStoreChat(@RequestParam(value = "message", defaultValue = "Quais são os livros best sellers dos ultimos anos?") String message) {
//        return openAiChatModel.call(message);
//    }

    @GetMapping("informations")
    public ChatResponse bookStoreChatEx2(@RequestParam(value = "message", defaultValue = "Quais são os livros best sellers dos ultimos anos?") String message) {
        return openAiChatModel.call(new Prompt(message));
    }

    @GetMapping("reviews")
    public String bookStoreReview(@RequestParam(value = "book", defaultValue = "Dom Quixote") String book) {
        PromptTemplate promptTemplate = new PromptTemplate("""
                Por favor, me forneça
                um breve resumo do livro {book}
                e também a biografia de seu autor.
                """);

        promptTemplate.add("book", book);
        return this.openAiChatModel.call(promptTemplate.create().getContents());
    }

    @GetMapping(value = "/stream/informations", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> bookStoreChatStream(@RequestParam(value = "message", defaultValue = "Quais são os livros best sellers dos ultimos anos?") String message) {
        return openAiChatModel.stream(message);
    }
}
