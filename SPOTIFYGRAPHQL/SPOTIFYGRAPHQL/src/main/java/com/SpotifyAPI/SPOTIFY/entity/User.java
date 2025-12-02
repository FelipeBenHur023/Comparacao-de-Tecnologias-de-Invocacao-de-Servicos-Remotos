package com.SpotifyAPI.SPOTIFY.entity;

import org.springframework.data.neo4j.core.schema.*;
import jakarta.validation.constraints.*;
import java.util.ArrayList;
import java.util.List;

@Node("User")
public class User {
    @Id
    @GeneratedValue
    private Long id;

    @NotBlank(message = "Nome é obrigatório")
    private String nome;

    @Min(value = 1, message = "Idade deve ser maior que 0")
    @Max(value = 120, message = "Idade deve ser menor que 120")
    private Integer idade;

    @Relationship(type = "CRIOU", direction = Relationship.Direction.OUTGOING)
    private List<Playlist> playlists = new ArrayList<>();

    // Construtores, Getters e Setters (mantenha iguais)
    public User() {}

    public User(String nome, Integer idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public Integer getIdade() { return idade; }
    public void setIdade(Integer idade) { this.idade = idade; }

    public List<Playlist> getPlaylists() { return playlists; }
    public void setPlaylists(List<Playlist> playlists) { this.playlists = playlists; }
}