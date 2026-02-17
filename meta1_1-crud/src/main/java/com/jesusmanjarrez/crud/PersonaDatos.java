package com.jesusmanjarrez.crud;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PersonaDatos implements PersonaAcciones
{

        private final ConexionBD dbConnection;

        public PersonaDatos(ConexionBD dbConnection)
        {
            this.dbConnection = dbConnection;
        }

    //Crear una persona con su informacion en la BD
    @Override
    public boolean insertar(Persona persona) {
        String sqlQueryP = "INSERT INTO Personas (nombre) VALUES (?)";
        String sqlQueryT = "INSERT INTO Telefonos (telefono, id_persona) VALUES (?, ?)";
        String sqlQueryPD = "INSERT INTO Personas_Direcciones (id_persona, id_direccion) VALUES (?, ?)";

        try (Connection con = dbConnection.getConnection()) {
            con.setAutoCommit(false); 

            PreparedStatement psP = con.prepareStatement(sqlQueryP, Statement.RETURN_GENERATED_KEYS);
            psP.setString(1, persona.getNombre());
            psP.executeUpdate();

            // Obtener id
            ResultSet rs = psP.getGeneratedKeys();
            int idPersona = rs.next() ? rs.getInt(1) : 0;

            if(idPersona == 0)
            {
                con.rollback();
                return false;
            }

            if (!persona.getTelefonos().isEmpty()) {
                try (PreparedStatement psT = con.prepareStatement(sqlQueryT)) {
                    for (String tel : persona.getTelefonos()) {
                        psT.setString(1, tel);
                        psT.setInt(2, idPersona);
                        psT.addBatch();
                    }
                    psT.executeBatch();
                }
            }

            if (!persona.getDirecciones().isEmpty()) {
                try (PreparedStatement psRel = con.prepareStatement(sqlQueryPD)) {
                    for (String dir : persona.getDirecciones()) {
                        int idDireccion = obtenerOInsertarDireccion(con, dir);
                        
                        psRel.setInt(1, idPersona);
                        psRel.setInt(2, idDireccion);
                        psRel.addBatch();
                    }
                    psRel.executeBatch();
                }
            }

            con.commit();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    //Leer la informacion de la BD
@Override
public List<Persona> listarTodo() {
    List<Persona> lista = new ArrayList<>();
    String sql = "SELECT * FROM Personas";
    try (Connection con = dbConnection.getConnection();
         Statement st = con.createStatement();
         ResultSet rs = st.executeQuery(sql)) {
        
while (rs.next()) {
    Persona p = new Persona(rs.getString("nombre"));
    p.setId(rs.getInt("id")); 
    cargarTelefonos(con, p);
    cargarDirecciones(con, p);
    lista.add(p);
}
    } catch (SQLException e) { e.printStackTrace(); }
    return lista;
}
    //Actualizar alguna persona mediante su id en la BD
    @Override
    public boolean actualizar(Persona p) {
    String sqlUpdateP = "UPDATE Personas SET nombre = ? WHERE id = ?";
    String sqlDeleteT = "DELETE FROM Telefonos WHERE id_persona = ?";
    String sqlDeleteRelD = "DELETE FROM Personas_Direcciones WHERE id_persona = ?";
    String sqlInsertT = "INSERT INTO Telefonos (telefono, id_persona) VALUES (?, ?)";
    String sqlInsertRelD = "INSERT INTO Personas_Direcciones (id_persona, id_direccion) VALUES (?, ?)";

    try (Connection con = dbConnection.getConnection()) {
        con.setAutoCommit(false); 

        try (PreparedStatement psP = con.prepareStatement(sqlUpdateP)) {
            psP.setString(1, p.getNombre());
            psP.setInt(2, p.getId());
            psP.executeUpdate();
        }

        try (PreparedStatement psD = con.prepareStatement(sqlDeleteT)) {
            psD.setInt(1, p.getId());
            psD.executeUpdate();
        }
        try (PreparedStatement ps = con.prepareStatement(sqlDeleteRelD)) {
                ps.setInt(1, p.getId());
                ps.executeUpdate();
            }
        try (PreparedStatement psI = con.prepareStatement(sqlInsertT)) {
            for (String tel : p.getTelefonos()) {
                psI.setString(1, tel);
                psI.setInt(2, p.getId());
                psI.addBatch();
            }
            psI.executeBatch();
        }

        try (PreparedStatement ps = con.prepareStatement(sqlInsertRelD)) {
                for (String dir : p.getDirecciones()) {
                    int idDir = obtenerOInsertarDireccion(con, dir);
                    ps.setInt(1, p.getId());
                    ps.setInt(2, idDir);
                    ps.addBatch();
                }
                ps.executeBatch();
            }

        con.commit();
        return true;
    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}
    //Eliminar la infromacion de la persona de la BD
    @Override
    public boolean eliminar(int id) {
        String sqlquery = "DELETE FROM Personas WHERE id = ?";

        try (Connection con = dbConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sqlquery)){

                ps.setInt(1,id);
                return ps.executeUpdate() > 0;
            } catch(SQLException e)
            {
                return false;
            }
    }

    private int obtenerOInsertarDireccion(Connection con, String calle) throws SQLException {
        String sqlBuscar = "SELECT id FROM Direcciones WHERE calle = ?";
        try (PreparedStatement ps = con.prepareStatement(sqlBuscar)) {
            ps.setString(1, calle);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("id"); // Ya existe, retornar ID
            }
        }

        String sqlInsertar = "INSERT INTO Direcciones (calle) VALUES (?)";
        try (PreparedStatement ps = con.prepareStatement(sqlInsertar, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, calle);
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1); // Retornar nuevo ID
            }
        }
        throw new SQLException("Error con direccionn");
    }

    private void cargarTelefonos(Connection con, Persona p) throws SQLException {
        String sql = "SELECT telefono FROM Telefonos WHERE id_persona = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, p.getId());
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                p.setTelefono(rs.getString("telefono"));
            }
        }
    }

    private void cargarDirecciones(Connection con, Persona p) throws SQLException {
        //obtener la dreccion con la tabla creada de la relacion persona-direccion
        String sql = "SELECT d.calle FROM Direcciones d " +
                     "JOIN Personas_Direcciones pd ON d.id = pd.id_direccion " +
                     "WHERE pd.id_persona = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, p.getId());
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                p.setDireccion(rs.getString("calle"));
            }
        }
    }
}
