package com.sena;

import java.util.Scanner;

public class Hamburguesa {
    // 1. Atributos {encapsulamiento, private}
    private String pan;
    private String cebolla;
    private String tomate;
    private String salsa;
    private String queso;
    private String carne;

    // 2. Constructor vacío
    public Hamburguesa() {
    }

    // 3. Constructor con parámetros
    public Hamburguesa(String pan, String cebolla, String tomate, String salsa, String queso, String carne) {
        this.pan = pan;
        this.cebolla = cebolla;
        this.tomate = tomate;
        this.salsa = salsa;
        this.queso = queso;
        this.carne = carne;
    }

    // 4) GETTERS
    public String getTipoPan() {
        return pan;
    }

    public String getCebolla() {
        return cebolla;
    }

    public String getTomate() {
        return tomate;
    }

    public String getSalsa() {
        return salsa;
    }

    public String getQueso() {
        return queso;
    }

    public String getCarne() {
        return carne;
    }

    // 5) SETTERS + Validaciones
    public void setTipoPan(String tipo) {
        if (tipo == null || tipo.trim().isEmpty()) {
            throw new IllegalArgumentException("ERROR: Debes seleccionar una opción (blanco o integral).");
        }
        String tipoNormalizado = tipo.toLowerCase().trim();
        if (!tipoNormalizado.equals("blanco") && !tipoNormalizado.equals("integral")) {
            throw new IllegalArgumentException("ERROR: Opción no válida. Solo puedes elegir 'blanco' o 'integral'.");
        }
        this.pan = tipoNormalizado;
    }

    public String presentarse() {
        return "Ingrediente seleccionado: " + this.pan + ", " + this.cebolla + ", " + this.tomate;
    }
}

// 2. Clase principal para probar el código
public class TiendaDePan {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Hamburguesa miHamburguesa = new Hamburguesa();

        System.out.println("--- Bienvenido a la BURGUERMANIA ---");
        System.out.println("Por favor, elige el tipo de pan:");
        System.out.println("1. Pan Blanco");
        System.out.println("2. Pan Integral");
        System.out.print("Escribe tu opción aquí: ");

        String opcionUsuario = scanner.nextLine();

        try {
            miHamburguesa.setTipoPan(opcionUsuario);
            System.out.println("\n¡Éxito! Tu pan seleccionado es: " + miHamburguesa.getTipoPan());
        } catch (IllegalArgumentException e) {
            System.out.println("\n" + e.getMessage());
        }
        
        scanner.close();
    }
}