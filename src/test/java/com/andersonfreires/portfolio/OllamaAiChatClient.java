package com.andersonfreires.portfolio;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class OllamaAiChatClient {

    @Autowired
    private ChatClient.Builder chatClientBuilder;

    @Test
    void deveGerarDespesaComChatClient() {

        ChatClient chatClient = chatClientBuilder.build();

        String resposta = chatClient.prompt()
                .user("""
                    Gere um registro fictício de despesa
                    para um sistema de controle financeiro.

                    Informe:
                    - Descrição do gasto
                    - Valor em reais
                    - Local da compra

                    Responda em português do Brasil.
                    """)
                .call()
                .content();

        assertThat(resposta).isNotEmpty();

        System.out.println("=== RESPOSTA DO CHATCLIENT ===");
        System.out.println(resposta);
    }
}