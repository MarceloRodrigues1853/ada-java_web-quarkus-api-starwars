package br.com.aula.starwars.service;

import br.com.aula.starwars.client.SwapiClient;
import br.com.aula.starwars.dto.CharacterResponse;
import br.com.aula.starwars.dto.PlanetResponse;
import br.com.aula.starwars.model.CharacterCard;
import br.com.aula.starwars.model.CharacterSummary;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import jakarta.ws.rs.ClientErrorException;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;

@ApplicationScoped // Define que o ciclo de vida desta classe é único por aplicação (CDI)
public class StarWarsService {

    @Inject
    @RestClient // Injeta o cliente reativo que criamos para bater na API externa
    SwapiClient swapiClient;

    /**
     * Consome a API do Star Wars de forma agregada, tratando erros conforme o Slide 60.
     */
    public CharacterSummary getCharacterSummary(String id) {
        try {
            // 1. Faz o disparo HTTP externo para buscar o Personagem pelo ID informado
            CharacterResponse charResponse = swapiClient.getCharacterById(id);

            // Validação manual de segurança caso o objeto chegue nulo de alguma forma
            if (charResponse == null || charResponse.result == null) {
                throw new WebApplicationException("Personagem não encontrado", Response.Status.NOT_FOUND);
            }

            var charProp = charResponse.result.properties;

            // 2. Extrai a URL do planeta (ex: "https://swapi.tech/api/planets/1") e aplica regex
            String planetUrl = charProp.homeworld;
            String planetId = planetUrl.replaceAll("[^0-9]", ""); // Deixa apenas os números, virando o ID do planeta

            // 3. Faz o segundo disparo HTTP externo para buscar as informações do planeta natal
            PlanetResponse planetResponse = swapiClient.getPlanetById(planetId);
            var planetProp = (planetResponse != null && planetResponse.result != null)
                    ? planetResponse.result.properties
                    : null;

            // 4. Cria e retorna o modelo consolidado exigido no exercício básico
            return new CharacterSummary(
                    id,
                    charProp.name,
                    charProp.height,
                    charProp.mass,
                    charProp.gender,
                    charProp.birthYear,
                    planetProp != null ? planetProp.name : "Desconhecido",
                    planetProp != null ? planetProp.climate : "Desconhecido",
                    planetProp != null ? planetProp.terrain : "Desconhecido",
                    planetProp != null ? planetProp.population : "Desconhecido"
            );

        } catch (jakarta.ws.rs.WebApplicationException e) {
            // Captura qualquer exceção de Web/API, incluindo os erros do Rest Client reativo do Quarkus

            // Se o status retornado da API externa (SWAPI) for 404, tratamos como solicitado no slide 60
            if (e.getResponse() != null && e.getResponse().getStatus() == 404) {
                throw new jakarta.ws.rs.WebApplicationException(
                        "Personagem inexistente na base do Star Wars.",
                        jakarta.ws.rs.core.Response.Status.NOT_FOUND
                );
            }

            // Se for qualquer outro erro de API (como 500 da SWAPI), vira 502 Bad Gateway
            throw new jakarta.ws.rs.WebApplicationException(
                    "Erro ao consumir a API externa SWAPI.",
                    jakarta.ws.rs.core.Response.Status.BAD_GATEWAY
            );

        } catch (Exception e) {
            // Captura falhas inesperadas de código e joga o erro 500 limpo
            throw new jakarta.ws.rs.WebApplicationException(
                    "Erro interno no servidor de aplicação.",
                    jakarta.ws.rs.core.Response.Status.INTERNAL_SERVER_ERROR
            );
        }
    }

    /**
     * Monta o formato de Card solicitado no Desafio Extra.
     */
    public CharacterCard getCharacterCard(String id) {
        // Reaproveita a lógica tratada do método principal. Se o ID for 111, já estoura o 404 aqui automaticamente.
        CharacterSummary summary = this.getCharacterSummary(id);

        // Monta as Strings formatadas e concatenadas conforme o exemplo do PDF
        String title = summary.name + " - " + summary.homeworldName;
        String description = summary.gender + " born in " + summary.birthYear;
        String planetInfo = summary.homeworldName + " | Climate: " + summary.homeworldClimate + " | Terrain: " + summary.homeworldTerrain;

        return new CharacterCard(title, description, planetInfo);
    }
}