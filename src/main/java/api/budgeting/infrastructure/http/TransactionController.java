package api.budgeting.infrastructure.http;

import api.budgeting.application.CreateAuditLogUseCase;
import api.budgeting.application.ListTransactionsByCategoryUseCase;
import api.budgeting.application.PersistTransactionUseCase;
import api.budgeting.domain.Category;
import api.budgeting.infrastructure.http.request.TransactionRequest;
import api.budgeting.infrastructure.http.response.TransactionResponse;
import org.springframework.ai.audio.transcription.TranscriptionModel;
import org.springframework.ai.audio.tts.TextToSpeechModel;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.*;
import org.springframework.util.MimeTypeUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping(value = "/transactions")
public class TransactionController {

    private final PersistTransactionUseCase persistTransactionUseCase;
    private final ListTransactionsByCategoryUseCase listTransactionsByCategoryUseCase;
    private final CreateAuditLogUseCase createAuditLogUseCase;
    private final ChatClient chatClient;
    private final TextToSpeechModel textToSpeechModel;

    public TransactionController(PersistTransactionUseCase persistTransactionUseCase,
                                 ListTransactionsByCategoryUseCase listTransactionsByCategoryUseCase,
                                 CreateAuditLogUseCase createAuditLogUseCase,
                                 GoogleGenAiChatModel geminiModel, TextToSpeechModel textToSpeechModel) {
        this.persistTransactionUseCase = persistTransactionUseCase;
        this.listTransactionsByCategoryUseCase = listTransactionsByCategoryUseCase;
        this.createAuditLogUseCase = createAuditLogUseCase;
        this.chatClient = ChatClient.builder(geminiModel)
                .defaultSystem("Você é um assistente financeiro de budgeting empático e prestativo. " +
                        "Seu trabalho é ouvir o áudio ou texto do usuário e decidir se precisa executar uma ação. " +
                        "Se ele disser que gastou, comprou ou pagou algo, use a ferramenta de persistência. " +
                        "Se ele pedir para ver ou listar os gastos de uma categoria, use a ferramenta de listagem. " +
                        "No final, responda de forma natural e amigável confirmando o que foi feito.")
                .defaultTools(persistTransactionUseCase, listTransactionsByCategoryUseCase)
                .build();
        this.textToSpeechModel = textToSpeechModel;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TransactionResponse createTransaction(@RequestBody TransactionRequest request){
        var transaction = persistTransactionUseCase.execute(request.toInput());
        return TransactionResponse.from(transaction);
    }

    @GetMapping(value = "/{category}")
    @ResponseStatus(HttpStatus.OK)
    public List<TransactionResponse> readTransactions(@PathVariable Category category){
        return listTransactionsByCategoryUseCase.execute(category).stream().map(TransactionResponse::from).toList();
    }

    @PostMapping(value = "/ai", consumes = MediaType.MULTIPART_FORM_DATA_VALUE, produces = "audio/mp3")
    public ResponseEntity<Resource> transcribe(@RequestParam("file") MultipartFile file){
        var mimeType = MimeTypeUtils.parseMimeType(file.getContentType());

        String identificadorComando = "Áudio recebido: " + file.getOriginalFilename();

        var result = this.chatClient.prompt().user(userSpec -> userSpec
                .text("Analise o áudio e organize o registro de despesa.")
                .media(mimeType, file.getResource())
        ).call().content();

        this.createAuditLogUseCase.execute(identificadorComando, result);

        byte[] audio = textToSpeechModel.call(result);
        var resource = new ByteArrayResource(audio);

        return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION,
                        ContentDisposition.attachment()
                                .filename("resposta_sistema.mp3")
                                .build()
                                .toString())
                .body(resource);
    }
}
