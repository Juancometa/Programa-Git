import dao.ProductoDAO;
import modelo.Producto;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        ProductoDAO dao = new ProductoDAO();
        Scanner scanner = new Scanner(System.in);

        int opcion;

        do {

            System.out.println("\n==================================");
            System.out.println("       DISTRICAST - CRUD");
            System.out.println("==================================");
            System.out.println("1. Insertar producto");
            System.out.println("2. Listar productos");
            System.out.println("3. Actualizar producto");
            System.out.println("4. Eliminar producto");
            System.out.println("5. Salir");
            System.out.println("==================================");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {

                case 1:

                    System.out.println("\n===== INSERTAR PRODUCTO =====");

                    System.out.print("Nombre: ");
                    String nombre = scanner.nextLine();

                    System.out.print("Precio: ");
                    double precio = scanner.nextDouble();

                    System.out.print("Stock: ");
                    int stock = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Descripción: ");
                    String descripcion = scanner.nextLine();

                    Producto producto = new Producto(
                            nombre,
                            precio,
                            stock,
                            descripcion
                    );

                    dao.insertarProducto(producto);

                    break;

                case 2:

                    System.out.println("\n===== LISTA DE PRODUCTOS =====");

                    dao.listarProductos();

                    break;

                case 3:

                    System.out.println("\n===== ACTUALIZAR PRODUCTO =====");

                    System.out.print("ID del producto: ");
                    int idActualizar = scanner.nextInt();

                    System.out.print("Nuevo precio: ");
                    double nuevoPrecio = scanner.nextDouble();

                    System.out.print("Nuevo stock: ");
                    int nuevoStock = scanner.nextInt();

                    dao.actualizarProducto(
                            idActualizar,
                            nuevoPrecio,
                            nuevoStock
                    );

                    break;

                case 4:

                    System.out.println("\n===== ELIMINAR PRODUCTO =====");

                    System.out.print("ID del producto: ");
                    int idEliminar = scanner.nextInt();

                    dao.eliminarProducto(idEliminar);

                    break;

                case 5:

                    System.out.println("\nPrograma finalizado.");

                    break;

                default:

                    System.out.println("\nOpción no válida.");

            }

        } while (opcion != 5);

        scanner.close();
    }
}