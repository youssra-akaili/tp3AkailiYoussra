package ma.emsi.akailiyoussra.tp3akailiyoussra.llm;

import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.request.ResponseFormat;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;
import dev.langchain4j.service.AiServices;
import jakarta.enterprise.context.Dependent;

import java.io.Serializable;

@Dependent
public class LlmClientForGuideTouristique implements Serializable {

    private GuideTouristique guideTouristique;

    public LlmClientForGuideTouristique() {
        String cle = System.getenv("GEMINI_KEY");

        // Modèle qui représente le LLM ; la réponse est forcée au format JSON
        ChatModel model = GoogleGenAiChatModel.builder()
                .apiKey(cle)
                .modelName("gemini-3.5-flash-lite")
                .responseFormat(ResponseFormat.JSON)
                .build();
        this.guideTouristique = AiServices.builder(GuideTouristique.class)
                .chatModel(model)
                .chatMemory(MessageWindowChatMemory.withMaxMessages(10))
                .build();
    }
    public String endroitsDeVisite(String villeOuPays) {
        return this.guideTouristique.chat(villeOuPays);
    }
}