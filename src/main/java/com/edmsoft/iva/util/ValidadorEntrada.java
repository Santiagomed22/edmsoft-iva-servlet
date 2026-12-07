package com.edmsoft.iva.util;

import java.math.BigDecimal;

public class ValidadorEntrada {

    public boolean esTextoValido(String texto) {
        return texto != null && !texto.trim().isEmpty();
    }

    public BigDecimal parsearCostoPositivo(String costoRaw) {
        if (costoRaw == null) {
            throw new IllegalArgumentException("El costo del producto es obligatorio.");
        }

        String limpio = costoRaw.trim().replace(",", ".");
        if (limpio.isEmpty()) {
            throw new IllegalArgumentException("El costo del producto no puede estar vacío.");
        }

        if (!limpio.matches("\\d+(\\.\\d{1,2})?")) {
            throw new IllegalArgumentException(
                "No se permiten letras ni caracteres no válidos en el costo del producto."
            );
        }

        BigDecimal valor = new BigDecimal(limpio);
        if (valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El costo del producto debe ser mayor que cero.");
        }

        return valor;
    }
}