package com.sena;

import java.util.ArrayList;

public class App {
    public static void main(String[] args) {
        // 1. Creamos objetos usando el constructor
        Ingrediente ingrediente1 = new Ingrediente("Juan Perez", "151532552", "juan@correo.com", 20);
        Ingrediente ingrediente2 = new Ingrediente("Maria Gomez", "151532553", "maria@correo.com", 22);

        Ingrediente ingrediente3 = new Ingrediente(); // objeto creado con constructor vacío
        ingrediente3.setNombre("Carlos Rodriguez");
        ingrediente3.setDocumento("151532554");
        ingrediente3.setCorreo("carlos@correo.com");
        ingrediente3.setEdad(25);

        // 2. Creamos una lista para almacenar los ingredientes
        ArrayList<Ingrediente> aprendices = new ArrayList<>();
        
        // 3. Agregamos los ingredientes a la lista
        aprendices.add(ingrediente1);
        aprendices.add(ingrediente2);
        aprendices.add(ingrediente3);

        // 4. Imprimimos los datos de los aprendices
        for (Ingrediente aprendiz : aprendices) {
            System.out.println(aprendiz.presentarse());
            System.out.println("Nombre: " + aprendiz.getNombre());
            System.out.println("Documento: " + aprendiz.getDocumento());
            System.out.println("Correo: " + aprendiz.getCorreo());
            System.out.println("Edad: " + aprendiz.getEdad());
            System.out.println("-------------------------");
        }

        // 5. Ejemplo de validación del pan
        System.out.println("\n--- Probando validación del pan ---");
        Ingrediente prueba = new Ingrediente();
        try {
            prueba.setTipoPan("blanco");
            System.out.println("Pan válido: " + prueba.getTipoPan());
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}