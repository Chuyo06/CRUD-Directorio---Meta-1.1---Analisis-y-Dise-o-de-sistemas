package com.jesusmanjarrez.crud;

import java.util.List;

public class PersonaValidarDatos {

    private final PersonaAcciones repositorio;

    // Inyeccion de dependedncia
    public PersonaValidarDatos(PersonaAcciones repositorio) {
        this.repositorio = repositorio;
    }

    public List<Persona> obtenerTodas() {
        return repositorio.listarTodo();
    }

    public boolean guardarPersona(Persona persona) {
        if (!esValida(persona)) return false;
        return repositorio.insertar(persona);
    }

    public boolean actualizarPersona(Persona persona) {
        if (!esValida(persona)) return false;
        return repositorio.actualizar(persona);
    }

    public boolean eliminarPersona(int id) {
        if (id <= 0) return false;
        return repositorio.eliminar(id);
    }

    // SRP
    private boolean esValida(Persona p) {
        if (p == null) return false;
        if (p.getNombre() == null || p.getNombre().trim().isEmpty()) {
            System.out.println("Validación fallida: Nombre vacío");
            return false;
        }
        return true;
    }
}