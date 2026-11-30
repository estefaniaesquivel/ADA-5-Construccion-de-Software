package com.ada5;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GestorInventarioTest {

    private GestorInventario gestor;

    @BeforeEach
    void setUp() {
        gestor = new GestorInventario();
    }

    @Test
    void calcularPrecioFinal_conDescuentoCeroYNoFrecuente_retornaPrecioBase() {
        //arrange
        double precioBase = 250.0;
        double descuento = 0.0;
        boolean esFrecuente = false;
        //act
        double resultado = gestor.calcularPrecioFinal(precioBase, descuento, esFrecuente);
        //assert
        assertEquals(250.0, resultado, 0.0001);
    }

    @Test
    void calcularPrecioFinal_conDescuentoCienYClienteFrecuente_retornaCero() {
        //arrange
        double precioBase = 500.0;
        double descuento = 100.0;
        boolean esFrecuente = true;
        //act
        double resultado = gestor.calcularPrecioFinal(precioBase, descuento, esFrecuente);
        //assert
        assertEquals(0.0, resultado, 0.0001);
    }



    @Test
    void hayStockSuficiente_stockMenorACantidadSolicitada_retornaFalse() {
        //arrange
        int stockActual = 4;
        int cantidadSolicitada = 10;
        //act
        boolean resultado = gestor.hayStockSuficiente(stockActual, cantidadSolicitada);
        //assert
        assertFalse(resultado);
    }

    
}