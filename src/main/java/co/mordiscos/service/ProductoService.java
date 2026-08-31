package co.mordiscos.service;

import co.mordiscos.dao.ProductoDAO;
import co.mordiscos.model.Producto;
import java.math.BigDecimal;
import java.util.List;

public class ProductoService {
    private final ProductoDAO productoDAO = new ProductoDAO();

    public boolean registrarProducto(Producto p) { 
        return productoDAO.insertar(p); 
    }
    public List<Producto> listarProductos() { 
        return productoDAO.consultarTodos(); 
    }
    public boolean modificarProducto(Producto p) { 
        return productoDAO.actualizar(p); 
    }
    public boolean eliminarProducto(int id) { 
        return productoDAO.eliminar(id); 
    }
    public Producto buscarPorId(int id) {
        for (Producto p : productoDAO.consultarTodos()) {
            if (p.getIdProducto() == id) return p;
        }
        return null;
    }
    
    // ESTE ES EL QUE TU MAIN NECESITA EN LA LINEA 53
  public boolean actualizarProducto(int id, String nombre, String descripcion, BigDecimal precio, boolean activo, int categoriaId) {
    Producto p = buscarPorId(id);
    if (p == null) return false;
    p.setNombre(nombre);
    p.setDescripcion(descripcion);
    p.setPrecio(precio);
    p.setDisponible(activo);
    p.setIdCategoria(categoriaId);
    return productoDAO.actualizar(p);
}
  }