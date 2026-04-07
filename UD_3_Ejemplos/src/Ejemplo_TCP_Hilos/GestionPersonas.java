package Ejemplo_TCP_Hilos;

import java.util.ArrayList;

public class GestionPersonas {

    private ArrayList<Persona> personas = new ArrayList<Persona>();

    // Constructor
    public GestionPersonas() {

        cargaInicial();
    }

    private void cargaInicial() {

        personas.add(new Persona("Javier", "Sánchez", 35));
        personas.add(new Persona("Iván", "Monge", 39));
        personas.add(new Persona("Pedro", "López", 40));
    }

    public synchronized Persona getPersona(int id) {

        for ( Persona p : personas) {
            if (p.getId() == id) {
                return p;
            }
        }

        return null;
    }

    public ArrayList<Persona> getTodos() {
        return new ArrayList<>(personas);
    }

    public synchronized void addPersona(String nombre, String apellido, int edad) {
        personas.add(new Persona(nombre, apellido, edad));
    }


    public synchronized boolean eliminarPersona(int idPersona) {

        return personas.removeIf(p -> p.getId() == idPersona);
    }

    public synchronized ArrayList<Persona> mayoresEdad() {
        ArrayList<Persona> mayoresEdad = new ArrayList<>();

        for (Persona p : personas) {
            if (p.getEdad() >= 18) {
                mayoresEdad.add(p);
            }
        }

        return mayoresEdad;
    }

}
