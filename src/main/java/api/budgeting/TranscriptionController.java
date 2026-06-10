package api.budgeting;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.http.MediaType;
import org.springframework.util.MimeTypeUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.awt.*;

@RestController
@RequestMapping(value = "/api")
public class TranscriptionController {
    private final ChatClient chatClient;

    public TranscriptionController(GoogleGenAiChatModel geminiModel) {
        this.chatClient = ChatClient.builder(geminiModel)
                .defaultSystem("Você é um assistente financeiro especializado em budgeting. " +
                        "Seu trabalho é ouvir o áudio fornecido, extrair a descrição do gasto, " +
                        "o valor em reais e o local. Seja direto e retorne apenas os dados estruturados.")
                .build();
    }

    @PostMapping(value = "/transcribe", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public String transcribe(@RequestParam("file") MultipartFile file){
        var resource = file.getResource();
        var mimeType = MimeTypeUtils.parseMimeType(file.getContentType());

        return this.chatClient.prompt().user(userSpec -> userSpec
                .text("Analise o áudio e organize o registro de despesa.")
                .media(mimeType, resource)
        ).call().content();
    }

}
