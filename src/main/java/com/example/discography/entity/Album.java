package com.example.discography.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;



@Entity
@Data
@Table(name = "albums")

public class Album {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private LocalDate  fechaLanzamiento;
    private String genero;

    @Column(length = 1000)
    private String imagenUrl;
    

}
