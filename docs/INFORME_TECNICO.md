# Informe técnico - GA7-220501096-AA2-EV01

## 1. Introducción
La evidencia desarrolla la codificación del módulo de gestión de productos del proyecto formativo **Mordiscos**, un sistema orientado a la administración de productos de un negocio de comidas rápidas.

El módulo implementa una conexión a MySQL mediante JDBC y permite realizar las operaciones CRUD requeridas: insertar, consultar, actualizar y eliminar registros.

## 2. Objetivo
Construir un módulo funcional en Java que permita gestionar productos de Mordiscos mediante una conexión segura y organizada con una base de datos relacional.

## 3. Tecnologías seleccionadas
- Java 17.
- Maven.
- MySQL 8.
- JDBC.
- Git y GitHub.
- IDE compatible con proyectos Maven.

## 4. Arquitectura
Se emplea una separación por capas:

**Modelo:** representa las entidades del sistema.

**DAO:** contiene las operaciones de acceso a datos y las sentencias SQL.

**Servicio:** contiene validaciones y reglas básicas de negocio.

**Configuración:** centraliza la conexión JDBC.

**Vista/prueba:** clase Main para demostrar las operaciones.

## 5. Módulo de productos
El producto contiene:
- idProducto
- nombre
- descripcion
- precio
- disponible
- idCategoria

Las categorías contempladas corresponden al proyecto Mordiscos: hamburguesas, perros, salchipapas, papas y bebidas.

## 6. Operaciones CRUD

### Inserción
Se utiliza `INSERT INTO` mediante `PreparedStatement`.

### Consulta
Se utiliza `SELECT` y `ResultSet` para recuperar los productos.

### Actualización
Se utiliza `UPDATE` mediante el identificador del producto.

### Eliminación
Se utiliza `DELETE` mediante el identificador.

## 7. Conexión JDBC
La clase `DatabaseConnection` utiliza `DriverManager` para establecer la conexión con MySQL.

La contraseña se deja como `TU_PASSWORD` para evitar publicar credenciales reales.

## 8. Estándares de codificación
Se aplican las siguientes convenciones:
- Clases: PascalCase.
- Métodos y variables: camelCase.
- Paquetes: minúsculas.
- Constantes: MAYÚSCULAS_CON_GUION_BAJO.
- Nombres descriptivos.
- Uso de `PreparedStatement`.
- Cierre automático de recursos mediante try-with-resources.

## 9. Versionamiento
El proyecto está preparado para Git. El flujo recomendado es:

```text
Repositorio local -> commit -> repositorio remoto GitHub
```

Se incluye `.gitignore` para evitar subir archivos generados por el IDE, Maven o información sensible.

## 10. Pruebas
Para comprobar el funcionamiento:
1. Ejecutar el script SQL.
2. Configurar usuario y contraseña de MySQL.
3. Ejecutar `mvn clean compile`.
4. Ejecutar `mvn exec:java`.
5. Verificar la inserción y consulta en consola.
6. Probar actualización y eliminación utilizando un ID existente.

## 11. Conclusión
El módulo desarrollado cumple con la conexión a base de datos mediante JDBC y con las operaciones CRUD solicitadas. La estructura por capas facilita el mantenimiento, reutilización y posterior ampliación del software de Mordiscos.
