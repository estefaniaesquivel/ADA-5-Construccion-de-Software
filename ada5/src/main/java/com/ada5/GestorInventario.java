package com.ada5;

public class GestorInventario {

    private static final double DESCUENTO_CLIENTE_FRECUENTE = 0.05;

    /**
     * Calcula el precio final aplicando primero un descuento porcentual sobre el precio base
     * y, si corresponde, un descuento adicional del 5% por cliente frecuente.
     *
     * @param precioBase           precio inicial del producto; debe ser mayor o igual a 0
     * @param porcentajeDescuento  porcentaje de descuento inicial en el rango [0, 100]
     * @param esClienteFrecuente   indica si aplica el beneficio adicional del 5% sobre el subtotal
     * @return precio final calculado tras aplicar los descuentos correspondientes
     * @throws IllegalArgumentException si {@code precioBase} es negativo o si
     *                                  {@code porcentajeDescuento} está fuera del rango [0, 100]
     */
    public double calcularPrecioFinal(double precioBase, double porcentajeDescuento, boolean esClienteFrecuente) {
        if (precioBase < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        if (porcentajeDescuento < 0 || porcentajeDescuento > 100) {
            throw new IllegalArgumentException("El porcentaje de descuento debe estar entre 0 y 100");
        }

        double descuento = precioBase * (porcentajeDescuento / 100.0);
        double total = precioBase - descuento;

        if (esClienteFrecuente) {
            total = total - (total * DESCUENTO_CLIENTE_FRECUENTE);
        }
        return total;
    }

    /**
     * Determina si el inventario actual cubre al menos la cantidad solicitada.
     * Se considera válida la igualdad exacta para no rechazar pedidos que agotan el stock.
     *
     * @param stockActual        unidades disponibles actualmente en almacén
     * @param cantidadSolicitada unidades requeridas; debe ser mayor que 0 para ser válida
     * @return {@code true} si el stock actual es válido y mayor o igual a la cantidad solicitada;
     *         {@code false} en caso contrario
     */
    public boolean hayStockSuficiente(int stockActual, int cantidadSolicitada) {
        if (stockActual < 0 || cantidadSolicitada <= 0) {
            return false;
        }
        return stockActual >= cantidadSolicitada;
    }

    /**
     * Construye un identificador de lote normalizado con el formato {@code CATEGORIA-NUMERO}.
     *
     * @param categoria nombre de la categoría del producto; no puede ser nulo ni estar en blanco
     * @param numero    consecutivo del lote; debe ser mayor que 0
     * @return código de lote en mayúsculas sin espacios extremos, o {@code null} si la categoría
     *         es nula o está en blanco
     * @throws IllegalArgumentException si {@code numero} es menor o igual a 0
     */
    public String generarCodigoLote(String categoria, int numero) {
        if (categoria == null || categoria.isBlank()) {
            return null;
        }
        if (numero <= 0) {
            throw new IllegalArgumentException("El número de lote debe ser mayor que cero");
        }
        return categoria.trim().toUpperCase() + "-" + numero;
    }
}