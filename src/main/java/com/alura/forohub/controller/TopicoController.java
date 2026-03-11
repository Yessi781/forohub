package com.alura.forohub.controller;

import com.alura.forohub.dto.*;
import com.alura.forohub.model.Topico;
import com.alura.forohub.repository.TopicoRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoRepository topicoRepository;

    // ============================================
    // CREATE - POST /topicos
    // ============================================
    @PostMapping
    @Transactional
    public ResponseEntity<DatosRespuestaTopico> registrarTopico(
            @RequestBody @Valid DatosRegistroTopico datos,
            UriComponentsBuilder uriBuilder) {

        // Regla de negocio: no permitir tópicos duplicados (mismo título y mensaje)
        if (topicoRepository.existsByTituloAndMensaje(datos.titulo(), datos.mensaje())) {
            return ResponseEntity.badRequest().build();
        }

        Topico topico = new Topico();
        topico.setTitulo(datos.titulo());
        topico.setMensaje(datos.mensaje());
        topico.setAutor(datos.autor());
        topico.setCurso(datos.curso());

        topicoRepository.save(topico);

        URI url = uriBuilder.path("/topicos/{id}").buildAndExpand(topico.getId()).toUri();
        return ResponseEntity.created(url).body(new DatosRespuestaTopico(topico));
    }

    // ============================================
    // READ ALL - GET /topicos
    // ============================================
    @GetMapping
    public ResponseEntity<List<DatosListadoTopico>> listarTopicos() {
        // Ordenados por fecha de creación ascendente
        Sort sort = Sort.by(Sort.Direction.ASC, "fechaCreacion");
        List<DatosListadoTopico> topicos = topicoRepository.findAll(sort)
                .stream()
                .map(DatosListadoTopico::new)
                .toList();
        return ResponseEntity.ok(topicos);
    }

    // ============================================
    // READ ONE - GET /topicos/{id}
    // ============================================
    @GetMapping("/{id}")
    public ResponseEntity<DatosRespuestaTopico> obtenerTopico(@PathVariable Long id) {
        var optionalTopico = topicoRepository.findById(id);

        if (optionalTopico.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(new DatosRespuestaTopico(optionalTopico.get()));
    }

    // ============================================
    // UPDATE - PUT /topicos/{id}
    // ============================================
    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<DatosRespuestaTopico> actualizarTopico(
            @PathVariable Long id,
            @RequestBody @Valid DatosActualizarTopico datos) {

        var optionalTopico = topicoRepository.findById(id);

        if (optionalTopico.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Topico topico = optionalTopico.get();

        // Regla de negocio: no permitir duplicados al actualizar (excluyendo el tópico actual)
        if (datos.titulo() != null && datos.mensaje() != null) {
            if (topicoRepository.existsByTituloAndMensajeAndIdNot(datos.titulo(), datos.mensaje(), id)) {
                return ResponseEntity.badRequest().build();
            }
        }

        topico.actualizar(datos.titulo(), datos.mensaje(), datos.autor(), datos.curso(), datos.status());
        return ResponseEntity.ok(new DatosRespuestaTopico(topico));
    }

    // ============================================
    // DELETE - DELETE /topicos/{id}
    // ============================================
    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<Void> eliminarTopico(@PathVariable Long id) {
        var optionalTopico = topicoRepository.findById(id);

        if (optionalTopico.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        topicoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
