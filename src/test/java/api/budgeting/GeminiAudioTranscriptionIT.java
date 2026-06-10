package api.budgeting;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.ClassPathResource;
import org.springframework.util.MimeTypeUtils;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@EnabledIfEnvironmentVariable(named = "GEMINI_API_KEY", matches = ".+")
public class GeminiAudioTranscriptionIT {

    @Autowired
    private GoogleGenAiChatModel geminiModel;

    @Test
    void should_extractBudgetData_directlyFromAudioWithGemini() {
        ChatClient chatClient = ChatClient.builder(geminiModel).build();

        var recording = new ClassPathResource("audio/audio1.m4a");

        String resposta = chatClient.prompt()
                .user(u -> u
                        .text("Ouça este áudio de despesa e extraia: descrição do gasto, valor em reais e local.")
                        .media(MimeTypeUtils.parseMimeType("audio/m4a"), recording)
                )
                .call()
                .content();

        System.out.println("=== RESPOSTA DO GEMINI ===");
        System.out.println(resposta);

        assertThat(resposta).contains("180");
    }
}