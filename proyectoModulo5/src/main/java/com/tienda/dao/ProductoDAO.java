package com.tienda.dao;

import com.tienda.config.Conexion;
import com.tienda.model.Producto;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {

    // Consulta base: Unimos con categories para traer el nombre de la categoría si lo necesitas
    private static final String SQL_SELECT = 
        "SELECT id, name, description, price, stock, category_id FROM products WHERE name ILIKE ? AND (category_id = ? OR ? = 0)";

    public List<Producto> listar(String busqueda, int idCategoria) {
        List<Producto> productos = new ArrayList<>();
        
        // try-with-resources: Cierra automáticamente la conexión y el statement
        try (Connection conn = Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(SQL_SELECT)) {
            
            // ILIKE en Postgres es para búsqueda insensible a mayúsculas
            ps.setString(1, "%" + busqueda + "%"); 
            ps.setInt(2, idCategoria);
            ps.setInt(3, idCategoria); // Si idCategoria es 0, trae todos

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Producto p = new Producto();
                    p.setId(rs.getInt("id"));
                    p.setNombre(rs.getString("name"));
                    p.setDescripcion(rs.getString("description"));
                    p.setPrecio(rs.getDouble("price"));
                    p.setStock(rs.getInt("stock"));
                    p.setCategoriaId(rs.getInt("category_id"));
                    productos.add(p);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return productos;
    }
    public boolean insertar(Producto p) {
        String sql = "INSERT INTO products (name, description, price, stock, category_id) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getDescripcion());
            ps.setDouble(3, p.getPrecio());
            ps.setInt(4, p.getStock());
            ps.setInt(5, p.getCategoriaId());

            return ps.executeUpdate() > 0; // Retorna true si se insertó el registro
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public boolean eliminar(int id) {
        String sql = "DELETE FROM products WHERE id = ?";
        try (Connection conn = Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
 // Para buscar un producto y precargar el formulario
    public Producto obtenerPorId(int id) {
        String sql = "SELECT * FROM products WHERE id = ?";
        try (Connection conn = Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Producto p = new Producto();
                    p.setId(rs.getInt("id"));
                    p.setNombre(rs.getString("name"));
                    p.setDescripcion(rs.getString("description"));
                    p.setPrecio(rs.getDouble("price"));
                    p.setStock(rs.getInt("stock"));
                    p.setCategoriaId(rs.getInt("category_id"));
                    return p;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Para guardar los cambios realizados
    public boolean actualizar(Producto p) {
        String sql = "UPDATE products SET name=?, description=?, price=?, stock=?, category_id=? WHERE id=?";
        try (Connection conn = Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getDescripcion());
            ps.setDouble(3, p.getPrecio());
            ps.setInt(4, p.getStock());
            ps.setInt(5, p.getCategoriaId());
            ps.setInt(6, p.getId());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}