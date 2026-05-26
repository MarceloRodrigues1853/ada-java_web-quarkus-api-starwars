package br.com.aula.starwars.client;

import br.com.aula.starwars.dto.CharacterResponse;
import br.com.aula.starwars.dto.PlanetResponse;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

/**
 * Interface que define as chamadas HTTP para a API externa do Star Wars (swapi.tech).
 * O Quarkus usa a extensão MicroProfile Rest Client para gerar a implementação automaticamente.
 */
@RegisterRestClient(baseUri = "https://swapi.tech/api")
@Produces(MediaType.APPLICATION_JSON)
public interface SwapiClient {

    /**
     * Busca os dados brutos de um personagem pelo seu ID numérico.
     */
    @GET
    @Path("/people/{id}")
    CharacterResponse getCharacterById(@PathParam("id") String id);

    /**
     * Busca os dados brutos de um planeta pelo seu ID numérico.
     */
    @GET
    @Path("/planets/{id}")
    PlanetResponse getPlanetById(@PathParam("id") String id);
}