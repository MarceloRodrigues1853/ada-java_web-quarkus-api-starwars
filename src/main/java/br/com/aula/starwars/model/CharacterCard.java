package br.com.aula.starwars.model;

/**
 * Representa o JSON compacto e formatado exigido no Desafio Extra da API.
 */
public class CharacterCard {
    public String title;
    public String description;
    public String planetInfo;

    public CharacterCard() {}

    public CharacterCard(String title, String description, String planetInfo) {
        this.title = title;
        this.description = description;
        this.planetInfo = planetInfo;
    }
}