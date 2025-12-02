package com.SpotifyAPI.SPOTIFY.entity;

import org.springframework.data.neo4j.core.schema.*;
import jakarta.validation.constraints.NotBlank;
import java.util.ArrayList;
import java.util.List;

@Node("Song")
public class Song {
    @Id
    @GeneratedValue
    private Long id;

    @NotBlank(message = "Nome da música é obrigatório")
    private String nome;

    @NotBlank(message = "Artista é obrigatório")
    private String artista;

    @Relationship(type = "CONTEM", direction = Relationship.Direction.INCOMING)
    private List<Playlist> playlists = new ArrayList<>();

    // Construtores, Getters e Setters
    public Song() {}

    public Song(String nome, String artista) {
        this.nome = nome;
        this.artista = artista;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getArtista() { return artista; }
    public void setArtista(String artista) { this.artista = artista; }

    public List<Playlist> getPlaylists() { return playlists; }
    public void setPlaylists(List<Playlist> playlists) { this.playlists = playlists; }
}