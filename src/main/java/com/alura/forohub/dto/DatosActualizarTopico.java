package com.alura.forohub.dto;

import com.alura.forohub.model.StatusTopico;

// DTO para actualizar tópico (todos los campos son opcionales)
public record DatosActualizarTopico(
        String titulo,
        String mensaje,
        String autor,
        String curso,
        StatusTopico status
) {}
