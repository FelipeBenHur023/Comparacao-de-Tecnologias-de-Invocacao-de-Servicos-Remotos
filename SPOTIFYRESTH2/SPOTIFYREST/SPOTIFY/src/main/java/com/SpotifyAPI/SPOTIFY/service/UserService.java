package com.SpotifyAPI.SPOTIFY.service;


import com.SpotifyAPI.SPOTIFY.entity.User;
import com.SpotifyAPI.SPOTIFY.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public List<User> findAll() {
        return userRepository.findAll();
    }

    public Optional<User> findById(Long id) {
        return userRepository.findById(id);
    }

    public Optional<User> findByIdWithPlaylists(Long id) {
        return userRepository.findByIdWithPlaylists(id);
    }

    public User save(User user) {
        return userRepository.save(user);
    }

    public User update(Long id, User userDetails) {
        return userRepository.findById(id)
                .map(user -> {
                    user.setNome(userDetails.getNome());
                    user.setIdade(userDetails.getIdade());
                    return userRepository.save(user);
                })
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado com id: " + id));
    }

    public void deleteById(Long id) {
        userRepository.deleteById(id);
    }

    public List<User> findByNome(String nome) {
        return userRepository.findByNomeContainingIgnoreCase(nome);
    }

    public List<User> findByIdadeBetween(Integer idadeMin, Integer idadeMax) {
        return userRepository.findByIdadeBetween(idadeMin, idadeMax);
    }

    public boolean existsById(Long id) {
        return userRepository.existsById(id);
    }
}
