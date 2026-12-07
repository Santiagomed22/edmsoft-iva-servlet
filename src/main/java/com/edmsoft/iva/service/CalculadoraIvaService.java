package com.edmsoft.iva.service;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class CalculadoraIvaService {

    public record ResultadoIva(
            String nombreProducto,
            BigDecimal costoOriginal,
            BigDecimal porcentajeIva,
            BigDecimal valorIva,
            BigDecimal costoFinal
    ) {}

    public ResultadoIva calcular(String nombreProducto, BigDecimal costoOriginal, BigDecimal porcentajeIva) {
        BigDecimal tasa = porcentajeIva.divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_UP);
        BigDecimal valorIva = costoOriginal.multiply(tasa).setScale(2, RoundingMode.HALF_UP);
        BigDecimal costoFinal = costoOriginal.add(valorIva).setScale(2, RoundingMode.HALF_UP);

        return new ResultadoIva(
                nombreProducto.trim(),
                costoOriginal.setScale(2, RoundingMode.HALF_UP),
                porcentajeIva,
                valorIva,
                costoFinal
        );
    }
}