package cr.telita.ai.day1;

import org.springframework.ai.anthropic.AnthropicChatModel;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.metadata.Usage;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Dia01TokenTrackerApplication {

    public static void main(String[] args) {
        SpringApplication.run(Dia01TokenTrackerApplication.class, args);
    }

    @Bean
    CommandLineRunner runDay1(
            GoogleGenAiChatModel geminiModel,
            ObjectProvider<AnthropicChatModel> claudeModelProvider,
            @Value("${spring.ai.google.genai.api-key:}") String geminiKey,
            @Value("${spring.ai.anthropic.api-key:}") String anthropicKey) {

        return args -> {
            String prompt = "Explica en exactamente 2 oraciones qué es un token en un LLM.";

            if (!geminiKey.isBlank()) {
                ChatClient geminiClient = ChatClient.create(geminiModel);
                executeAndLogTokens("Google Gemini", geminiClient, prompt);
            } else {
                System.out.println("[SKIP] GEMINI_API_KEY no definida.");
            }

            AnthropicChatModel claudeModel = claudeModelProvider.getIfAvailable();
            if (claudeModel != null && !anthropicKey.isBlank()) {
                ChatClient claudeClient = ChatClient.create(claudeModel);
                executeAndLogTokens("Anthropic Claude Haiku", claudeClient, prompt);
            } else {
                System.out.println("[SKIP] Anthropic desactivado o ANTHROPIC_API_KEY no definida.");
            }
        };
    }

    private void executeAndLogTokens(String provider, ChatClient client, String prompt) {
        long start = System.currentTimeMillis();

        ChatResponse response = client.prompt()
                .user(prompt)
                .call()
                .chatResponse();

        long elapsedMs = System.currentTimeMillis() - start;
        String text = response.getResult().getOutput().getText();
        Usage usage = response.getMetadata().getUsage();

        System.out.println("\n=== " + provider + " ===");
        System.out.println("Modelo real:     " + response.getMetadata().getModel());
        System.out.println("Respuesta:       " + text);
        System.out.println("Tokens entrada:  " + usage.getPromptTokens());
        System.out.println("Tokens salida:   " + usage.getCompletionTokens());
        System.out.println("Tokens totales:  " + usage.getTotalTokens());
        System.out.println("Latencia:        " + elapsedMs + " ms");
    }
}
