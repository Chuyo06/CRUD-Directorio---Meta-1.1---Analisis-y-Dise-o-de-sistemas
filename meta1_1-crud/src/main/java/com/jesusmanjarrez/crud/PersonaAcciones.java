package com.jesusmanjarrez.crud;

import java.util.List;

public interface PersonaAcciones {
    boolean insertar(Persona persona);
    List<Persona> listarTodo();
    boolean actualizar(Persona persona);
    boolean eliminar(int id);
}