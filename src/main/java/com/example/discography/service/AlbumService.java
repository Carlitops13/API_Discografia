package com.example.discography.service;

import com.example.discography.entity.Album;
import com.example.discography.repository.AlbumRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class AlbumService {

    @Autowired
    private AlbumRepository albumRepository;

    public List<Album> ObtenerTodos() {
        return albumRepository.findAll();
    }

    public Album guardarAlbum(Album album) {
        return albumRepository.save(album);
    }

    public Optional<Album> obtenerPorId(Long id) {
        return albumRepository.findById(id);
    }

    public void eliminarAlbum(Long id) {
        albumRepository.deleteById(id);
    }
}
