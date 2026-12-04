package modelos;

import excepciones.EdadInvalidaException;

public class Persona {
    private String nombre;
    private int    edad;

    public Persona(String nombre, int edad) throws EdadInvalidaException {
        if (edad < 0 || edad > 120) {
            throw new EdadInvalidaException(
                "Edad invalida: " + edad + ". Debe estar entre 0 y 120."
            );
        }
        this.nombre = nombre;
        this.edad   = edad;
    }

    public String getNombre() { return nombre; }
    public int    getEdad()   { return edad; }

    @Override
    public String toString() {
        return nombre + " (" + edad + " años)";
    }
}