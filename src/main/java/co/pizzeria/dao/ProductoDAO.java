package co.pizzeria.dao;
import co.pizzeria.config.DatabaseConnection;
import co.pizzeria.model.Producto;
import java.sql.*;
import java.util.*;
public class ProductoDAO {
    public void insertar(Producto p) throws SQLException {
        String sql="INSERT INTO producto(nombre,descripcion,precio,categoria) VALUES(?,?,?,?)";
        try(Connection c=DatabaseConnection.getConnection(); PreparedStatement s=c.prepareStatement(sql)) {
            s.setString(1,p.getNombre()); s.setString(2,p.getDescripcion()); s.setBigDecimal(3,p.getPrecio()); s.setString(4,p.getCategoria()); s.executeUpdate();
        }
    }
    public List<Producto> obtenerTodos() throws SQLException {
        List<Producto> lista=new ArrayList<>();
        try(Connection c=DatabaseConnection.getConnection(); PreparedStatement s=c.prepareStatement("SELECT * FROM producto ORDER BY id"); ResultSet r=s.executeQuery()) {
            while(r.next()) lista.add(new Producto(r.getInt("id"),r.getString("nombre"),r.getString("descripcion"),r.getBigDecimal("precio"),r.getString("categoria")));
        }
        return lista;
    }
    public boolean actualizar(Producto p) throws SQLException {
        String sql="UPDATE producto SET nombre=?,descripcion=?,precio=?,categoria=? WHERE id=?";
        try(Connection c=DatabaseConnection.getConnection(); PreparedStatement s=c.prepareStatement(sql)) {
            s.setString(1,p.getNombre()); s.setString(2,p.getDescripcion()); s.setBigDecimal(3,p.getPrecio()); s.setString(4,p.getCategoria()); s.setInt(5,p.getId()); return s.executeUpdate()>0;
        }
    }
    public boolean eliminar(int id) throws SQLException {
        try(Connection c=DatabaseConnection.getConnection(); PreparedStatement s=c.prepareStatement("DELETE FROM producto WHERE id=?")) {
            s.setInt(1,id); return s.executeUpdate()>0;
        }
    }
}
