package br.com.aula.starwars.model;

/**
 * Representa a resposta unificada exigida no Exercício 1 principal.
 */
public class CharacterSummary {
    public String id;
    public String name;
    public String height;
    public String mass;
    public String gender;
    public String birthYear;
    public String homeworldName;
    public String homeworldClimate;
    public String homeworldTerrain;
    public String homeworldPopulation;

    // Construtor padrão necessário para serialização do Jackson
    public CharacterSummary() {}

    // Construtor completo para facilitar a instanciação no Service
    public CharacterSummary(String id, String name, String height, String mass, String gender, String birthYear,
                            String homeworldName, String homeworldClimate, String homeworldTerrain, String homeworldPopulation) {
        this.id = id;
        this.name = name;
        this.height = height;
        this.mass = mass;
        this.gender = gender;
        this.birthYear = birthYear;
        this.homeworldName = homeworldName;
        this.homeworldClimate = homeworldClimate;
        this.homeworldTerrain = homeworldTerrain;
        this.homeworldPopulation = homeworldPopulation;
    }
}