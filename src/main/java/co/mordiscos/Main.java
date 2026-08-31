package co.mordiscos;

import co.mordiscos.model.Producto;
import co.mordiscos.service.ProductoService;
import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {
        ProductoService servicio = new ProductoService();
        
        // Aseguramos que exista la categoría 1
        try {
            java.sql.Connection con = java.sql.DriverManager.getConnection("jdbc:mysql://localhost:3306/mordiscos", "root", "");
            java.sql.Statement st = con.createStatement();
            st.executeUpdate("INSERT IGNORE INTO categoria (idCategoria, nombre) VALUES (1, 'Hamburguesas')");
            st.close();
            con.close();
            System.out.println("Categoría 1 asegurada");
        } catch (Exception e) {
            System.out.println("Aviso categoría: " + e.getMessage());
        }

        Producto producto = new Producto(
                0,
                "Hamburguesa Mordiscos",
                "Hamburguesa especial de la casa",
                new BigDecimal("15000"),
                true,
                1
        );

        System.out.println("=== MORDISCOS - PRUEBA JDBC ===");

        // INSERTAR
        try {
            boolean insertado = servicio.registrarProducto(producto);
            System.out.println("Inserción: " + (insertado ? "OK" : "ERROR"));
        } catch (Exception e) {
            System.out.println("Error al insertar: " + e.getMessage());
        }

        // LISTAR
        System.out.println("\nProductos registrados:");
        for (Producto p : servicio.listarProductos()) {
            System.out.println(p.getIdProducto() + " - " + p.getNombre() + " - $" + p.getPrecio());
        }

        // ACTUALIZAR EL PRIMERO QUE EXISTA
        var lista = servicio.listarProductos();
        if (!lista.isEmpty()) {
            int idReal = lista.get(0).getIdProducto();
           boolean actualizado = servicio.actualizarProducto(idReal, "Hamburguesa Doble Mordiscos", "Hamburguesa especial de la casa doble", new BigDecimal("18000"), true, 1);
            System.out.println("\nActualización del ID " + idReal + ": " + (actualizado ? "OK" : "ERROR"));
        }
    }
}





