package com.sena;

public class Aprendiz {

    // ATRIBUTOS (ENCAPSULAMIENTO)
    private String documento;
    private String nombre;
    private String correo;
    private int edad;

    // CONSTRUCTOR VACÍO
    public Aprendiz() {}

    // CONSTRUCTOR CON PARÁMETROS
    public Aprendiz(String documento, String nombre, String correo, int edad) {
        this.documento = documento;
        this.nombre = nombre;
        setCorreo(correo);
        setEdad(edad);
    }

    // GETTERS (OBTENER DATOS)

    public String getDocumento() {
        return documento;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public int getEdad() {
        return edad;
    }

    // SETTERS (MODIFICAR DATOS CON VALIDACIÓN)

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCorreo(String correo) {
        if (correo.contains("@")) {
            this.correo = correo;
        } else {
            System.out.println("Correo no válido. Debe contener '@'.");
        }
    }

    public void setEdad(int edad) {
        if (edad > 0) {
            this.edad = edad;
        } else {
            System.out.println("Edad no válida. Debe ser positiva.");
        }
    }

    // MÉTODO PARA MOSTRAR INFORMACIÓN
    public void mostrarInfo() {
        System.out.println("Documento: " + documento);
        System.out.println("Nombre: " + nombre);
        System.out.println("Correo: " + correo);
        System.out.println("Edad: " + edad);
        System.out.println("------------------------");
    }
}