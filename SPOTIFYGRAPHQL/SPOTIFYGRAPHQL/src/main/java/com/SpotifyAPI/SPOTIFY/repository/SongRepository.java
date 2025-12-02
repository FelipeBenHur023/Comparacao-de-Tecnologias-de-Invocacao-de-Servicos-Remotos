package com.SpotifyAPI.SPOTIFY.repository;

import com.SpotifyAPI.SPOTIFY.entity.Song;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SongRepository extends Neo4jRepository<Song, Long> {

    // Buscar músicas por nome
    List<Song> findByNomeContainingIgnoreCase(String nome);

    // Buscar músicas por artista
    List<Song> findByArtistaContainingIgnoreCase(String artista);

    // Buscar músicas por nome e artista
    List<Song> findByNomeContainingIgnoreCaseAndArtistaContainingIgnoreCase(String nome, String artista);

    // Buscar música com playlists
    @Query("MATCH (s:Song)<-[:CONTEM]-(p:Playlist) WHERE id(s) = $id RETURN s, collect(p)")
    Optional<Song> findByIdWithPlaylists(@Param("id") Long id);
}