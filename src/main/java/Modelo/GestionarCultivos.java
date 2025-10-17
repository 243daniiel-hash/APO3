package Modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;

public class GestionarCultivos {
    
    /**
     * RF-02: Registra un nuevo Cultivo en la base de datos.
     */
    public boolean registrarCultivo(Cultivo cultivo) {
        String sql = "INSERT INTO Cultivos (fechaSiembra, nombrePlanta, tipoCultivo, zona, municipio, nombreCliente, direccionCliente, tieneMembresia) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            // Conversión de java.util.Date a java.sql.Date
            java.sql.Date fechaSQL = new java.sql.Date(cultivo.getFechaSiembra().getTime());
            ps.setDate(1, fechaSQL);
            ps.setString(2, cultivo.getNombrePlanta());
            ps.setString(3, cultivo.getTipoCultivo());
            ps.setString(4, cultivo.getZona());
            ps.setString(5, cultivo.getMunicipio());
            ps.setString(6, cultivo.getNombreCliente());
            ps.setString(7, cultivo.getDireccionCliente());
            ps.setBoolean(8, cultivo.isTieneMembresia());
            
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            System.err.println("Error al registrar cultivo: " + e.getMessage());
            return false;
        }
    }

    /**
     * RF-Nuevo: Edita un Cultivo existente.
     */
    public boolean editarCultivo(Cultivo cultivo) {
        // Por implementar
        return false; 
    }
    
    /**
     * RF-03: Elimina un Cultivo.
     */
    public boolean eliminarCultivo(int idCultivo) {
        // Por implementar
        return false; 
    }
    
    /**
     * Lista todos los Cultivos.
     */
    public List<Cultivo> listarCultivos() {
        // Por implementar
        return new ArrayList<>(); 
    }

    // Método para obtener conexión - SIMULADO
    private Connection obtenerConexion() throws SQLException {
        // ESTO ES SIMULADO - Debes implementar tu propia conexión
        // Por ahora devuelve null para que compile
        return null;
        
        // Cuando tengas tu clase de conexión, reemplaza con:
        // return TuClaseConexion.getConnection();
    }
}