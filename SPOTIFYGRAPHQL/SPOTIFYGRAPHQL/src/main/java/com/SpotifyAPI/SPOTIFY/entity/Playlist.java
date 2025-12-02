package com.SpotifyAPI.SPOTIFY.entity;

import org.springframework.data.neo4j.core.schema.*;
import jakarta.validation.constraints.NotBlank;
import java.util.ArrayList;
import java.util.List;

@Node("Playlist")
public class Playlist {
    @Id
    @GeneratedValue
    private Long id;

    @NotBlank(message = "Nome da playlist é obrigatório")
    private String nome;

    @Relationship(type = "CRIOU", direction = Relationship.Direction.INCOMING)
    private User usuario;

    @Relationship(type = "CONTEM", direction = Relationship.Direction.OUTGOING)
    private List<Song> musicas = new ArrayList<>();


    public Playlist() {}

    public Playlist(String nome, User usuario) {
        this.nome = nome;
        this.usuario = usuario;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public User getUsuario() { return usuario; }
    public void setUsuario(User usuario) { this.usuario = usuario; }

    public List<Song> getMusicas() { return musicas; }
    public void setMusicas(List<Song> musicas) { this.musicas = musicas; }

    // Métodos utilitários (mantenha iguais)
    public void adicionarMusica(Song musica) {
        this.musicas.add(musica);
    }

    public void removerMusica(Song musica) {
        this.musicas.remove(musica);
    }
}