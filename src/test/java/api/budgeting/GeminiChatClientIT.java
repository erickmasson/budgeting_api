package api.budgeting;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@EnabledIfEnvironmentVariable(named = "GEMINI_API_KEY", matches = ".+")
public class GeminiChatClientIT {
    @Autowired
    GoogleGenAiChatModel chatModel;

    @Test
    void should_executeSum_when_prompted(){
        var chatClient = ChatClient.builder(chatModel).defaultSystem("Você é um matemático").build();

        var response = chatClient.prompt("Some 10 mais 20, depois retorne o valor subtraído por 30. Seja direto, não use introduções ou saudações, vá direto ao registro.").call().content();

        assertThat(response).isNotEmpty();
        System.out.println(response);
    }
}
