package com.alura.forohub.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "topicos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Topico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String titulo;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String mensaje;

    @Column(name = "fecha_creacion", nullable = false)
    private LocalDateTime fechaCreacion;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private StatusTopico status;

    @Column(nullable = false, length = 100)
    private String autor;

    @Column(nullable = false, length = 100)
    private String curso;

    @PrePersist
    public void prePersist() {
        if (this.fechaCreacion == null) {
            this.fechaCreacion = LocalDateTime.now();
        }
        if (this.status == null) {
            this.status = StatusTopico.ABIERTO;
        }
    }

    public void actualizar(String titulo, String mensaje, String autor, String curso, StatusTopico status) {
        if (titulo != null && !titulo.isBlank()) this.titulo = titulo;
        if (mensaje != null && !mensaje.isBlank()) this.mensaje = mensaje;
        if (autor != null && !autor.isBlank()) this.autor = autor;
        if (curso != null && !curso.isBlank()) this.curso = curso;
        if (status != null) this.status = status;
    }
}
