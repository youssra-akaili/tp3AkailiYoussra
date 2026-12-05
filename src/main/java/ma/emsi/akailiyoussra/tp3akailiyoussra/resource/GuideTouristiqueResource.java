package ma.emsi.akailiyoussra.tp3akailiyoussra.resource;

import jakarta.inject.Inject;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import ma.emsi.akailiyoussra.tp3akailiyoussra.llm.LlmClientForGuideTouristique;
@Path("/guide")
public class GuideTouristiqueResource {
    @Inject
    private LlmClientForGuideTouristique llmClient;
    @GET
    @Path("lieu/{ville_ou_pays}")
    @Produces(MediaType.APPLICATION_JSON)
    public String endroitsDeVisite(@PathParam("ville_ou_pays") String villeOuPays,
                                   @QueryParam("nb") @DefaultValue("2") int nb) {
        return llmClient.endroitsDeVisite(villeOuPays, nb);
    }
}