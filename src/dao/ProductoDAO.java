package dao;

import conexion.ConexionBD;
import modelo.Producto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet; 


public class ProductoDAO {

    public void insertarProducto(Producto producto) {

        String sql =
            "INSERT INTO productos " +
            "(nombre_producto, precio, stock, descripcion) " +
            "VALUES (?, ?, ?, ?)";

        try {

            Connection conexion =
                    ConexionBD.conectar();

            PreparedStatement ps =
                    conexion.prepareStatement(sql);

            ps.setString(1,
                    producto.getNombreProducto());

            ps.setDouble(2,
                    producto.getPrecio());

            ps.setInt(3,
                    producto.getStock());

            ps.setString(4,
                    producto.getDescripcion());

            ps.executeUpdate();

            System.out.println(
                    "Producto insertado correctamente");

        } catch (Exception e) {

            System.out.println(
                    "Error: " + e.getMessage());
        }
    }
    public void listarProductos() {

    String sql = "SELECT * FROM productos";

    try {

        Connection conexion = ConexionBD.conectar();

        PreparedStatement ps = conexion.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        System.out.println("\n===== LISTA DE PRODUCTOS =====");

        while (rs.next()) {

            System.out.println("----------------------------");
            System.out.println("ID: " + rs.getInt("id_producto"));
            System.out.println("Nombre: " + rs.getString("nombre_producto"));
            System.out.println("Precio: " + rs.getDouble("precio"));
            System.out.println("Stock: " + rs.getInt("stock"));
            System.out.println("Descripción: " + rs.getString("descripcion"));
        }

    } catch (Exception e) {

        System.out.println("Error: " + e.getMessage());

    }

}
public void actualizarProducto(int id, double nuevoPrecio, int nuevoStock) {
    

    String sql = "UPDATE productos SET precio = ?, stock = ? WHERE id_producto = ?";

    try {

        Connection conexion = ConexionBD.conectar();

        PreparedStatement ps = conexion.prepareStatement(sql);

        ps.setDouble(1, nuevoPrecio);
        ps.setInt(2, nuevoStock);
        ps.setInt(3, id);

        int filas = ps.executeUpdate();

        if (filas > 0) {
            System.out.println("Producto actualizado correctamente");
        } else {
            System.out.println("No existe un producto con ese ID");
        }

    } catch (Exception e) {

        System.out.println("Error: " + e.getMessage());

    }

}
public void eliminarProducto(int id) {
    System.out.println("Entré al método eliminarProducto");

    String sql = "DELETE FROM productos WHERE id_producto = ?";

    try {

        Connection conexion = ConexionBD.conectar();

        PreparedStatement ps = conexion.prepareStatement(sql);

        ps.setInt(1, id);

        int filas = ps.executeUpdate();

        if (filas > 0) {

            System.out.println("Producto eliminado correctamente");

        } else {

            System.out.println("No existe un producto con ese ID");

        }

    } catch (Exception e) {

        System.out.println("Error: " + e.getMessage());

    }

}
}