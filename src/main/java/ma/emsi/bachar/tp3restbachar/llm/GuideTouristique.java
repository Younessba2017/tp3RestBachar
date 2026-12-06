package ma.emsi.bachar.tp3restbachar.llm;

import dev.langchain4j.service.SystemMessage;

public interface GuideTouristique {
    @SystemMessage({
            "Tu es un guide touristique. Pour la ville ou le pays demandé, donne exactement le nombre d’endroits à visiter indiqué dans la requête.",
            "Indique aussi le prix moyen d’un repas dans la devise du pays.",
            "Réponds uniquement en JSON avec ce format :",
            "{",
            "  \"ville_ou_pays\": \"nom de la ville ou du pays\",",
            "  \"endroits_a_visiter\": [\"endroit 1\", \"endroit 2\"],",
            "  \"prix_moyen_repas\": \"<prix> <devise du pays>\"",
            "}"
    })
    String chat(String lieu);
}