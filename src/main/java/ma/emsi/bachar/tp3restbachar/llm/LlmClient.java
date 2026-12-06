package ma.emsi.bachar.tp3restbachar.llm;

import jakarta.enterprise.context.Dependent;
import java.io.Serializable;
import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.service.AiServices;
@Dependent
public class LlmClient implements Serializable {
    private GuideTouristique assistant;
    private ChatMemory chatMemory;
    public LlmClient() {
        String cle = System.getenv("GEMINI_KEY");

        ChatModel model = GoogleGenAiChatModel.builder()
                .apiKey(cle)
                .modelName("gemini-3.5-flash-lite")
                .build();

        this.chatMemory = MessageWindowChatMemory.withMaxMessages(20);
        this.assistant = AiServices.builder(GuideTouristique.class)
                .chatModel(model)
                .chatMemory(chatMemory)
                .build();
    }

    public String envoyerRequete(String question) {
        return this.assistant.chat(question);
    }
}