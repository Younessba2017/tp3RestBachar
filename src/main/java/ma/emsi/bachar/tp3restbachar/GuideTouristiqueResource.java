package ma.emsi.bachar.tp3restbachar;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import ma.emsi.bachar.tp3restbachar.llm.LlmClient;

@Path("/guide")
public class GuideTouristiqueResource {

    @Inject
    private LlmClient llmClient;

    /**
     * @param lieu ville ou pays demandé
     * @return la réponse du guide au format JSON
     */
    @GET
    @Path("lieu/{ville_ou_pays}")
    @Produces("application/json")
    public String endroitsDeVisite(@PathParam("ville_ou_pays") String lieu) {
        return llmClient.envoyerRequete(lieu);
    }
}