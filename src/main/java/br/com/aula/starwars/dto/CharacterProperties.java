package br.com.aula.starwars.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CharacterProperties {
    public String name;
    public String height;
    public String mass;
    public String gender;

    @JsonProperty("birth_year") // Mapeia o padrão snake_case do JSON para o camelCase do Java
    public String birthYear;

    public String homeworld; // Contém a URL completa do planeta (ex: "https://swapi.tech/api/planets/1")
}