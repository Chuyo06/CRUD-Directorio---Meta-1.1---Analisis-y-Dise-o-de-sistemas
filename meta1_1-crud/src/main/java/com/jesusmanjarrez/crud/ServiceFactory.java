package com.jesusmanjarrez.crud;

public class ServiceFactory {
    
    private static PersonaValidarDatos servicio;

    public static PersonaValidarDatos getPersonaService() {
        if (servicio == null) {
            // 1. Crear Conexión (Infraestructura)
            ConexionBD conexion = new MySQLConexion();
            
            // 2. Crear Repositorio (Persistencia) inyectando conexión
            PersonaAcciones repositorio = new PersonaDatos(conexion);
            
            // 3. Crear Servicio (Negocio) inyectando repositorio
            servicio = new PersonaValidarDatos(repositorio);
        }
        return servicio;
    }
}