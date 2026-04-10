package com.programacion.avanzada;

import com.programacion.avanzada.servicios.Operaciones;
import jakarta.enterprise.inject.se.SeContainer;
import jakarta.enterprise.inject.se.SeContainerInitializer;

public class EjemploMain1 {
    public static void main(String[] args) {
        
    try(SeContainer container = SeContainerInitializer.newInstance().initialize()) {
        
        Operaciones operaciones = container.select(Operaciones.class).get();
        System.out.println("Contenedor inicializado");
        int resultado = operaciones.sumar(5, 3);
        System.out.println("Resultado: " + resultado);
        //container.close();

    }catch (Exception ex){
        ex.printStackTrace();
    }
    }

}
