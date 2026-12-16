package com.ouahidi.demospringai.web;


import com.ouahidi.demospringai.Country;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RestController;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
//@RequestMapping("/api")
public class ChatController {

    private final ChatClient chatClient;

    private final String  Message_System ="""
            Réponds en français, au format Markdown :
                    - un titre commençant par ##
                    - des paragraphes de 2 à 3 phrases, séparés par une ligne vide
                    - une liste à puces pour les points importants
                    ""\")
                """;


    public ChatController(ChatClient.Builder builder) {      // (1)
        this.chatClient = builder
               .defaultSystem (Message_System)
                .build();
    }
    //@GetMapping(value = "/simple", produces = "text/plain;charset=UTF-8")
    @GetMapping(value = "/question", produces = "text/markdown;charset=UTF-8")
    public String chat(@RequestParam String q) {
        return chatClient.prompt()                           // (3)
                .user(q)
                .call()
                .content();                                      // (4)
    }

    @GetMapping("/chat-response")
    public ChatResponse chatResponse(@RequestParam String q) {
       return  chatClient.prompt().user(q).call().chatResponse();

    }


    @GetMapping("/response-entity/{country}")
    public Country responseEntity(@PathVariable String country) {
        return chatClient.prompt()
                .user("Donne moi le nom, la population, " +
                        "le flagColors  du "+country)
                .call().entity(Country.class);
    }

@GetMapping("/list-response-entity/{message}")
// message vaut soit le plus soit le moins
    public List<Country> responseListEntity( @PathVariable String message) {
        return chatClient.prompt().user("donne les deux payes les" + message+ " peuplés " +
                "en afrique chacun avec son nom , sa population sa flagColors").call()
                .entity(new ParameterizedTypeReference<List<Country>>(){});

}


}

