package com.example.discography.controller;

import com.example.discography.entity.Album;
import com.example.discography.service.AlbumService;
import com.example.discography.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;
import java.util.Optional;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

@RestController
@RequestMapping("/api/albums")
public class AlbumController {
    @Autowired
    private AlbumService albumService;

    @GetMapping
    public ResponseEntity<List<Album>> listarAlbumes() {
        return ResponseEntity.ok(albumService.ObtenerTodos()); // 200
    }

    @PostMapping
    public ResponseEntity<Album> crearAlbum(@Valid @RequestBody Album album) {
        Album nuevo = albumService.guardarAlbum(album);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo); // 201
    }

    @GetMapping("/{id}")
    public ResponseEntity<Album> obtenerAlbum(@PathVariable Long id) {
        Album album = albumService.obtenerPorId(id)
            .orElseThrow(() -> new ResourceNotFoundException("Álbum con ID " + id + " no encontrado"));
        return ResponseEntity.ok(album); // 200
    }

    @PutMapping("/{id}")
    public ResponseEntity<Album> actualizarAlbum(@PathVariable Long id, @Valid @RequestBody Album album) {
        albumService.obtenerPorId(id)
            .orElseThrow(() -> new ResourceNotFoundException("Álbum con ID " + id + " no encontrado"));
        
        album.setId(id);
        return ResponseEntity.ok(albumService.guardarAlbum(album)); // 200
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarAlbum(@PathVariable Long id) {
        albumService.obtenerPorId(id)
            .orElseThrow(() -> new ResourceNotFoundException("Álbum con ID " + id + " no encontrado"));
        albumService.eliminarAlbum(id);
        return ResponseEntity.noContent().build(); // 204
    }
} 



