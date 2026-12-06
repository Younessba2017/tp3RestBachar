package ma.emsi.bachar.tp3restbachar;

import jakarta.ws.rs.Path;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
@Path("/guide")
public class GuideTouristiqueResource {
    /**
     * @param lieu de ville ou de pays
     * @return le lieu que je reçois
     */
    @GET
    @Path("lieu/{ville_ou_pays}")
    @Produces("application/json")
    public String[] endroitsDeVisite(@PathParam("ville_ou_pays") String lieu) {
        return new String[]{lieu};
    }
}