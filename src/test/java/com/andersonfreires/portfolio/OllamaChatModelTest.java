package com.andersonfreires.portfolio;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class OllamaChatModelTest {

    @Autowired
    private OllamaChatModel chatModel;

    @Test
    void deveGerarRegistroDeGasto() {

        String response = chatModel.call(
            "Gere um registro de budgeting com descrição, valor em reais e local."
        );

        assertThat(response).isNotEmpty();

        System.out.println(response);
    }
}