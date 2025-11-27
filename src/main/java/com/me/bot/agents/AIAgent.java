package com.me.bot.agents;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;

import java.util.Arrays;

@Component
public class AIAgent {

    private ChatClient chatClient;

    public AIAgent(ChatClient.Builder builder,
                   ChatMemory memory,
                   ToolCallbackProvider tools,
                   SimpleVectorStore simpleVectorStore) {
//        Arrays.stream(tools.getToolCallbacks()).forEach(tool -> {
//            System.out.println(tool.getToolDefinition());
//        });
        this.chatClient = builder
                .defaultSystem(
                        """
                                Vous etes un assistant qui se charge de répondre aux question
                                de l'utilisateur en fonction du contexte fourni si aucun n'est 
                                fourni , répond avec Je NE SAIS PAS. 
                                """
                )
                .defaultAdvisors(MessageChatMemoryAdvisor.builder(memory).build())
                .defaultToolCallbacks(tools)
                .defaultAdvisors(new QuestionAnswerAdvisor(simpleVectorStore))
                .build();
    }


    public Flux<String> chat(String query) {
        return chatClient.prompt()
                .user(query)
                .stream().content();
    }

}
