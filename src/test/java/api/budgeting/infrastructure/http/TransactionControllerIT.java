package api.budgeting.infrastructure.http;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@EnabledIfEnvironmentVariable(named = "GEMINI_API_KEY", matches = ".+")
public class TransactionControllerIT {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void should_processAudio_executeTool_and_returnMp3File() throws Exception {
        MockMultipartFile fakeAudioFile = new MockMultipartFile(
                "file",
                "audio1.m4a",
                "audio/m4a",
                "bytes-falsos-de-audio-para-teste".getBytes()
        );

        mockMvc.perform(multipart("/transactions/ai")
                        .file(fakeAudioFile)
                        .contentType(MediaType.MULTIPART_FORM_DATA))
                .andExpect(status().isOk())
                .andExpect(header().string("Content-Disposition", "attachment; filename=\"resposta_sistema.mp3\""));
    }
}