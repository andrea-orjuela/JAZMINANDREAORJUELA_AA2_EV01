# Diagrama de clases - representación textual

```text
+----------------------+
|      Producto        |
+----------------------+
| - idProducto:int     |
| - nombre:String      |
| - descripcion:String |
| - precio:BigDecimal  |
| - disponible:boolean |
| - idCategoria:int    |
+----------------------+

             |
             | es gestionado por
             v

+----------------------+
|    ProductoService   |
+----------------------+
| - productoDAO        |
+----------------------+
| + registrarProducto()|
| + listarProductos()  |
| + modificarProducto()|
| + eliminarProducto() |
+----------------------+
             |
             v
+----------------------+
|     ProductoDAO      |
+----------------------+
| + insertar()         |
| + consultarTodos()   |
| + actualizar()       |
| + eliminar()         |
+----------------------+
             |
             | JDBC
             v
+----------------------+
| DatabaseConnection   |
+----------------------+
| + getConnection()    |
+----------------------+
             |
             v
       MySQL / mordiscos
```

Este esquema puede reconstruirse en Draw.io, Lucidchart o la herramienta de diagramación que haya utilizado previamente.
