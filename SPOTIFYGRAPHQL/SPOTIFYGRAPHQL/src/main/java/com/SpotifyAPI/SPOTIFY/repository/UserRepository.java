package com.SpotifyAPI.SPOTIFY.repository;

import com.SpotifyAPI.SPOTIFY.entity.User;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends Neo4jRepository<User, Long> {

    // Buscar usuário por nome (case insensitive)
    List<User> findByNomeContainingIgnoreCase(String nome);

    // Buscar usuários por faixa etária
    List<User> findByIdadeBetween(Integer idadeMin, Integer idadeMax);

    // Buscar usuário com suas playlists
    @Query("MATCH (u:User)-[:CRIOU]->(p:Playlist) WHERE id(u) = $id RETURN u, collect(p)")
    Optional<User> findByIdWithPlaylists(@Param("id") Long id);
}