package com.programacion.avanzada.servicios;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class OperacionesImpl implements Operaciones {

    @Override
    public int sumar(int a, int b) {
        var resultado = a + b;
        System.out.println("Sumando " + a + " + "+b+ " = " + resultado);
        return resultado;
    }

}
