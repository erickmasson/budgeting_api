package api.budgeting;

import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.ai.audio.transcription.AudioTranscriptionPrompt;
import org.springframework.ai.openai.OpenAiAudioTranscriptionModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.ClassPathResource;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsString;


@SpringBootTest
@EnabledIfEnvironmentVariable(named = "OPENAI_API_KEY", matches = ".+")
public class OpenAiTranscriptionModelIT {

    @Autowired
    private OpenAiAudioTranscriptionModel openAiAudioTranscriptionModel;

    @ParameterizedTest
    @CsvSource({
            "audio1.m4a, 180 reais",
            "audio2.m4a, 79.90 reais",
            "audio3.m4a, 57 reais"
    })
    public void should_contain_ExpectedKeywords_when_audioFilesAreProcessed(String fileName, String expectedKeyWord){
        var recording = new ClassPathResource("audio/" + fileName);

        var response = openAiAudioTranscriptionModel.call(new AudioTranscriptionPrompt(recording));

        String textoTranscritor = response.getResult().getOutput();

        assertThat(textoTranscritor, containsString(expectedKeyWord));

        System.out.println(textoTranscritor);
    }
}