package com.jesusmanjarrez.crud;

import java.util.ArrayList;
import java.util.List;

public class Persona {
    private int id;
    private String nombre;
    private List<String> direcciones;
    private List<String> telefonos;

    public Persona(String nombre)
    {
        this.nombre = nombre;
        this.direcciones = new ArrayList<>();
        this.telefonos = new ArrayList<>();
    }

    public Persona(String nombre, List<String> direcciones, List<String> telefonos) {
        this.nombre = nombre;
        this.direcciones = direcciones != null ? direcciones : new ArrayList<>();
        this.telefonos = telefonos != null ? telefonos : new ArrayList<>();
    }

    public int getId()
    {
        return id;
    }

     public void setId(int id)
    {
        this.id = id;
    }

    public String getNombre()
    {
        return nombre;
    }

    public void setNombre(String nombre)
    {
        this.nombre = nombre;
    }

    public List<String> getDirecciones()
    {
        return direcciones;
    }

    public void setDireccion(String direccion)
    {
        this.direcciones.add(direccion);
    }

    public List<String> getTelefonos()
    {
        return telefonos;
    }

    public void setTelefono(String phoneNumber)
    {
        this.telefonos.add(phoneNumber);
    }

}
