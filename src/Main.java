import dao.ProductoDAO;

public class Main {

    public static void main(String[] args) {

        ProductoDAO dao = new ProductoDAO();

        System.out.println("ANTES DEL DELETE");

        dao.eliminarProducto(11);

        System.out.println("DESPUÉS DEL DELETE");

        dao.listarProductos();
    }
}