package api.budgeting;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api")
public class ChatClientController {
    private final ChatClient chatClient;

    public ChatClientController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder
                //.defaultSystem("Você é um especialista em finanças e contabilidade.")
                .build();
    }

    @GetMapping(value = "/chat")
    public String chat(String prompt){
        return this.chatClient.prompt().user(prompt).call().content();
    }
}
