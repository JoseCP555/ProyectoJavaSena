package com.sena;

import java.util.ArrayList;

public class App {

    public static void main(String[] args) {

        // CREAR OBJETOS

        Aprendiz aprendiz1 = new Aprendiz("1019993683", "Jose Caicedo", "cpjosedavid@gmail.com", 18);
        Aprendiz aprendiz2 = new Aprendiz("1987654321", "Juan Perez", "juan@gmail.com", 19);
        Aprendiz aprendiz3 = new Aprendiz("1456789123", "Maria Gomez", "maria@gmail.com", 20);

        // CREAR LISTA
        ArrayList<Aprendiz> ficha = new ArrayList<>();

        ficha.add(aprendiz1);
        ficha.add(aprendiz2);
        ficha.add(aprendiz3);

        // MOSTRAR INFORMACIÓN
        for (Aprendiz aprendiz : ficha) {
            aprendiz.mostrarInfo();
        }

        // ACTUALIZAR CORREO
        aprendiz1.setCorreo("cpjosedavid@gmail.com");

        System.out.println("Información actualizada:");
        aprendiz1.mostrarInfo();

        // PRUEBA DE VALIDACIÓN
        aprendiz2.setCorreo("mariagmail.com"); // correo inválido
    }
}