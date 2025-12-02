package com.SpotifyAPI.SPOTIFY.repository;

import com.SpotifyAPI.SPOTIFY.entity.Playlist;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PlaylistRepository extends Neo4jRepository<Playlist, Long> {

    // Buscar playlists por nome
    List<Playlist> findByNomeContainingIgnoreCase(String nome);

    // Buscar playlists de um usuário específico
    @Query("MATCH (u:User)-[:CRIOU]->(p:Playlist) WHERE id(u) = $usuarioId RETURN p")
    List<Playlist> findByUsuarioId(@Param("usuarioId") Long usuarioId);

    // Buscar playlist com músicas
    @Query("MATCH (p:Playlist)-[:CONTEM]->(s:Song) WHERE id(p) = $id RETURN p, collect(s)")
    Optional<Playlist> findByIdWithMusicas(@Param("id") Long id);

    // Buscar playlists que contêm uma música específica
    @Query("MATCH (p:Playlist)-[:CONTEM]->(s:Song) WHERE id(s) = $musicaId RETURN p")
    List<Playlist> findByMusicaId(@Param("musicaId") Long musicaId);

    // Buscar playlists por usuário com músicas
    @Query("MATCH (u:User)-[:CRIOU]->(p:Playlist)-[:CONTEM]->(s:Song) WHERE id(u) = $usuarioId RETURN p, collect(s)")
    List<Playlist> findByUsuarioIdWithMusicas(@Param("usuarioId") Long usuarioId);
}