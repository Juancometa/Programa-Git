import modelo.Producto;
import dao.ProductoDAO;

public class Mainrespaldo {

    public static void main(String[] args) {

        ProductoDAO dao = new ProductoDAO();

        System.out.println("ANTES DEL DELETE");

        dao.eliminarProducto(9);

        System.out.println("DESPUÉS DEL DELETE");

        dao.listarProductos();
    }
}