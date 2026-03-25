package com.ruben;

import entities.Alumno;

public class Main {

    public static void main(String[] args) {

        // 1) Crear objeto con constructor vacío
        Alumno alumno1 = new Alumno();
        alumno1.setId(1);
        alumno1.setNombre("David");
        alumno1.setApellido("Evil");
        alumno1.setEdad(20);
        alumno1.setEmail("david@email.com");
        alumno1.setNotaMedia(6.5);
        alumno1.setRepetidor(false);
        alumno1.setCurso("DAM");

        // 2) Crear objeto con constructor completo
        Alumno alumno2 = new Alumno(
                2,
                "Ana",
                "Lopez",
                22,
                "ana@email.com",
                8.2,
                false,
                "DAW"
        );

        // 3) Usar getters
        System.out.println("Nombre alumno 1: " + alumno1.getNombre());
        System.out.println("Email alumno 2: " + alumno2.getEmail());

        // 4) Usar métodos estáticos
        System.out.println("Alumno 1 aprobado: " +
                Alumno.aprobado(alumno1.getNotaMedia()));

        System.out.println("Media calculada: " +
                Alumno.calcularMedia(7, 8, 9));
    }
}
