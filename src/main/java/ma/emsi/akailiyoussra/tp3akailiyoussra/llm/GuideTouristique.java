package ma.emsi.akailiyoussra.tp3akailiyoussra.llm;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;
public interface GuideTouristique {
    @SystemMessage("""
            Tu es un guide touristique.
            Quand l'utilisateur te donne le nom d'une ville ou d'un pays, tu indiques
            les {{nb}} principaux endroits à visiter dans ce lieu, ainsi que le prix moyen
            d'un repas dans la devise du pays.
            N'utilise pas Markdown, réponds uniquement avec du JSON.
            Ta réponse doit avoir exactement ce format :
            {
              "ville_ou_pays": "nom de la ville ou du pays",
              "endroits_a_visiter": ["endroit 1", "endroit 2", ...],
              "prix_moyen_repas": "<prix> <devise du pays>"
            }
            Le tableau "endroits_a_visiter" doit contenir exactement {{nb}} endroits.
            """)
    String chat(@UserMessage String villeOuPays, @V("nb") int nb);
}