package com.alura.forohub.dto;

import jakarta.validation.constraints.NotBlank;

// DTO para autenticación
public record DatosAutenticacion(
        @NotBlank(message = "El correo es obligatorio")
        String correo,

        @NotBlank(message = "La contraseña es obligatoria")
        String contrasena
) {}
