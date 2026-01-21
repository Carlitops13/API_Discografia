package com.example.discography.controller;

import com.example.discography.entity.Album;
import com.example.discography.service.AlbumService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api/albums")
public class AlbumController {
    @Autowired
    private AlbumService albumService;

    @GetMapping
    public List<Album> listarAlbumes() {
        return albumService.ObtenerTodos();
    }

    @PostMapping
    public Album crearAlbum(@RequestBody Album album) {
        return albumService.guardarAlbum(album);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Album> obtenerAlbum(@PathVariable Long id) {
        Optional<Album> album = albumService.obtenerPorId(id);
        return album.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Album> actualizarAlbum(@PathVariable Long id, @RequestBody Album album) {
        Optional<Album> albumExistente = albumService.obtenerPorId(id);

        if (albumExistente.isPresent()) {
            album.setId(id); //el ID sea el de la URL
            return ResponseEntity.ok(albumService.guardarAlbum(album));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarAlbum(@PathVariable Long id) {
        albumService.eliminarAlbum(id);
        return ResponseEntity.noContent().build(); 
    }

}
