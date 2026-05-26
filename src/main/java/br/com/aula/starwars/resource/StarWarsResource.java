package br.com.aula.starwars.resource;

import br.com.aula.starwars.model.CharacterCard;
import br.com.aula.starwars.model.CharacterSummary;
import br.com.aula.starwars.service.StarWarsService;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

/**
 * Controller JAX-RS que expõe e gerencia as rotas HTTP da aplicação.
 */
@Path("/api/starwars")
@Produces(MediaType.APPLICATION_JSON) // Garante que todas as saídas deste Resource usem cabeçalho application/json
public class StarWarsResource {

    @Inject // Injeção de dependência do serviço gerenciado
    StarWarsService starWarsService;

    /**
     * Rota Básica: GET /api/starwars/characters/{id}/summary
     */
    @GET
    @Path("/characters/{id}/summary")
    public Response getSummary(@PathParam("id") String id) {
        CharacterSummary summary = starWarsService.getCharacterSummary(id);
        return Response.ok(summary).build(); // Retorna Status 200 OK com o JSON completo
    }

    /**
     * Desafio Extra: GET /api/starwars/characters/{id}/card
     */
    @GET
    @Path("/characters/{id}/card")
    public Response getCard(@PathParam("id") String id) {
        CharacterCard card = starWarsService.getCharacterCard(id);
        return Response.ok(card).build(); // Retorna Status 200 OK com o JSON compacto do card
    }
}