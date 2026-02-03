package com.jesusmanjarrez.crud;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PersonaDatos {

    //Crear una persona con su informacion en la BD
    public boolean insertar(Persona persona) {
        String sqlQueryP = "INSERT INTO Personas (nombre, direccion) VALUES (?, ?)";
        String sqlQueryT = "INSERT INTO Telefonos (telefono, id_persona) VALUES (?, ?)";

        try (Connection con = Conexion.getConexion()) {
            con.setAutoCommit(false); 

            PreparedStatement psP = con.prepareStatement(sqlQueryP, Statement.RETURN_GENERATED_KEYS);
            psP.setString(1, persona.getNombre());
            psP.setString(2, persona.getDireccion());
            psP.executeUpdate();

            // Obtener id
            ResultSet rs = psP.getGeneratedKeys();
            int idGenerado = rs.next() ? rs.getInt(1) : 0;

            PreparedStatement psT = con.prepareStatement(sqlQueryT);
            for (String tel : persona.getTelefonos()) {
                psT.setString(1, tel);
                psT.setInt(2, idGenerado);
                psT.addBatch();
            }
            psT.executeBatch();

            con.commit();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    //Leer la informacion de la BD
public List<Persona> listarTodo() {
    List<Persona> lista = new ArrayList<>();
    String sql = "SELECT * FROM Personas";
    try (Connection con = Conexion.getConexion();
         Statement st = con.createStatement();
         ResultSet rs = st.executeQuery(sql)) {
        
while (rs.next()) {
    Persona p = new Persona(rs.getString("nombre"), rs.getString("direccion"));
    p.setId(rs.getInt("id")); 
    
    String sqlT = "SELECT telefono FROM Telefonos WHERE id_persona = ?";
    try (PreparedStatement psT = con.prepareStatement(sqlT)) {
        psT.setInt(1, p.getId()); 
        try (ResultSet rsT = psT.executeQuery()) {
            while (rsT.next()) {
                p.setTelefono(rsT.getString("telefono"));
            }
        }
    }
    lista.add(p);
}
    } catch (SQLException e) { e.printStackTrace(); }
    return lista;
}
    //Actualizar alguna persona mediante su id en la BD
    public boolean actualizar(Persona p) {
    String sqlUpdateP = "UPDATE Personas SET nombre = ?, direccion = ? WHERE id = ?";
    String sqlDeleteT = "DELETE FROM Telefonos WHERE id_persona = ?";
    String sqlInsertT = "INSERT INTO Telefonos (telefono, id_persona) VALUES (?, ?)";

    try (Connection con = Conexion.getConexion()) {
        con.setAutoCommit(false); 

        try (PreparedStatement psP = con.prepareStatement(sqlUpdateP)) {
            psP.setString(1, p.getNombre());
            psP.setString(2, p.getDireccion());
            psP.setInt(3, p.getId());
            psP.executeUpdate();
        }

        try (PreparedStatement psD = con.prepareStatement(sqlDeleteT)) {
            psD.setInt(1, p.getId());
            psD.executeUpdate();
        }

        try (PreparedStatement psI = con.prepareStatement(sqlInsertT)) {
            for (String tel : p.getTelefonos()) {
                psI.setString(1, tel);
                psI.setInt(2, p.getId());
                psI.addBatch();
            }
            psI.executeBatch();
        }

        con.commit();
        return true;
    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}
    //Eliminar la infromacion de la persona de la BD
    public boolean eliminar(int id) {
        String sqlquery = "DELETE FROM Personas WHERE id = ?";

        try (Connection con = Conexion.getConexion() ;
            PreparedStatement ps = con.prepareStatement(sqlquery)){

                ps.setInt(1,id);
                return ps.executeUpdate() > 0;
            } catch(SQLException e)
            {
                return false;
            }
    }
}
