
package com.biopulse;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class MuestraDAO {

    public void crearTabla() {
        String sql = """
            CREATE TABLE IF NOT EXISTS muestras_microbiologicas (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                codigo TEXT NOT NULL UNIQUE,
                tipo_muestra TEXT NOT NULL,
                fecha_recepcion TEXT NOT NULL,
                estado TEXT NOT NULL,
                observaciones TEXT
            )
            """;

        try (Connection conexion = ConexionBD.conectar();
             Statement sentencia = conexion.createStatement()) {

            sentencia.execute(sql);
            System.out.println("Tabla creada correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al crear la tabla: " + e.getMessage());
        }
    }

    public void insertar(Muestra muestra) {
        String sql = """
            INSERT INTO muestras_microbiologicas
            (codigo, tipo_muestra, fecha_recepcion, estado, observaciones)
            VALUES (?, ?, ?, ?, ?)
            """;

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, muestra.getCodigo());
            sentencia.setString(2, muestra.getTipoMuestra());
            sentencia.setString(3, muestra.getFechaRecepcion());
            sentencia.setString(4, muestra.getEstado());
            sentencia.setString(5, muestra.getObservaciones());

            sentencia.executeUpdate();
            System.out.println("Muestra registrada correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al registrar la muestra: " + e.getMessage());
        }
    }
    
    // Consultar todas las muestras
    public List<Muestra> consultarTodas() {
        List<Muestra> muestras = new ArrayList<>();

        String sql = "SELECT * FROM muestras_microbiologicas";

        try (Connection conexion = ConexionBD.conectar();
             Statement sentencia = conexion.createStatement();
             ResultSet resultado = sentencia.executeQuery(sql)) {

            while (resultado.next()) {
                Muestra muestra = new Muestra(
                    resultado.getInt("id"),
                    resultado.getString("codigo"),
                    resultado.getString("tipo_muestra"),
                    resultado.getString("fecha_recepcion"),
                    resultado.getString("estado"),
                    resultado.getString("observaciones")
                );

                muestras.add(muestra);
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar: " + e.getMessage());
        }

        return muestras;
    }

    // Actualizar el estado de una muestra
    public void actualizarEstado(String codigo, String nuevoEstado) {
        String sql = "UPDATE muestras_microbiologicas SET estado = ? WHERE codigo = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, nuevoEstado);
            sentencia.setString(2, codigo);

            int filas = sentencia.executeUpdate();

            System.out.println(filas > 0
                ? "Muestra actualizada correctamente."
                : "No se encontró la muestra.");

        } catch (SQLException e) {
            System.out.println("Error al actualizar: " + e.getMessage());
        }
    }

    // Eliminar una muestra
    public void eliminar(String codigo) {
        String sql = "DELETE FROM muestras_microbiologicas WHERE codigo = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, codigo);

            int filas = sentencia.executeUpdate();

            System.out.println(filas > 0
                ? "Muestra eliminada correctamente."
                : "No se encontró la muestra.");

        } catch (SQLException e) {
            System.out.println("Error al eliminar: " + e.getMessage());
        }
    }

}
