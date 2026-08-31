package co.mordiscos.dao;

import co.mordiscos.model.Producto;
import co.mordiscos.config.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {

    public boolean insertar(Producto producto) {
        String sql = "INSERT INTO producto(nombre, descripcion, precio, disponible, id_categoria) VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, producto.getNombre());
            statement.setString(2, producto.getDescripcion());
            statement.setBigDecimal(3, producto.getPrecio());
            statement.setBoolean(4, producto.isDisponible());
            statement.setInt(5, producto.getIdCategoria());

            return statement.executeUpdate() > 0;
        } catch (SQLException exception) {
            System.err.println("Error al insertar producto: " + exception.getMessage());
            return false;
        }
    }

    public List<Producto> consultarTodos() {
        List<Producto> productos = new ArrayList<>();
        String sql = "SELECT id_producto, nombre, descripcion, precio, disponible, id_categoria FROM producto ORDER BY id_producto";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                productos.add(mapearProducto(resultSet));
            }
        } catch (SQLException exception) {
            System.err.println("Error al consultar productos: " + exception.getMessage());
        }

        return productos;
    }

    public boolean actualizar(Producto producto) {
        String sql = "UPDATE producto SET nombre=?, descripcion=?, precio=?, disponible=?, id_categoria=? WHERE id_producto=?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, producto.getNombre());
            statement.setString(2, producto.getDescripcion());
            statement.setBigDecimal(3, producto.getPrecio());
            statement.setBoolean(4, producto.isDisponible());
            statement.setInt(5, producto.getIdCategoria());
            statement.setInt(6, producto.getIdProducto());

            return statement.executeUpdate() > 0;
        } catch (SQLException exception) {
            System.err.println("Error al actualizar producto: " + exception.getMessage());
            return false;
        }
    }

    public boolean eliminar(int idProducto) {
        String sql = "DELETE FROM producto WHERE id_producto=?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, idProducto);
            return statement.executeUpdate() > 0;
        } catch (SQLException exception) {
            System.err.println("Error al eliminar producto: " + exception.getMessage());
            return false;
        }
    }

    private Producto mapearProducto(ResultSet resultSet) throws SQLException {
        return new Producto(
                resultSet.getInt("id_producto"),
                resultSet.getString("nombre"),
                resultSet.getString("descripcion"),
                resultSet.getBigDecimal("precio"),
                resultSet.getBoolean("disponible"),
                resultSet.getInt("id_categoria")
        );
    }
}
