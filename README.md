# Evidencia GA7-220501096-AA2-EV01 - Codificación de módulos del software

## Proyecto
**Mordiscos - Sistema de gestión de pedidos de comidas rápidas**

## Aprendiz
Jazmín Andrea Orjuela Quijano

## Tecnología
- Java 17
- Maven
- MySQL
- JDBC
- Git/GitHub
- Arquitectura por capas: modelo, DAO, servicio y vista

## Módulo desarrollado
Módulo de productos con operaciones CRUD:
- Inserción
- Consulta
- Actualización
- Eliminación

También se incluye el modelo básico de pedidos para dejar preparada la conexión con el proyecto formativo.

## Requisitos
1. JDK 17 o superior.
2. MySQL 8.
3. Maven 3.8+.
4. IntelliJ IDEA, NetBeans o Eclipse.
5. Git.

## Base de datos
Ejecutar `database/mordiscos.sql` en MySQL Workbench.

Luego revisar `src/main/java/co/mordiscos/config/DatabaseConnection.java` y ajustar:
- URL
- usuario
- contraseña

## Ejecución
Desde la carpeta del proyecto:

```bash
mvn clean compile
mvn exec:java
```

También puede abrirse como proyecto Maven desde el IDE.

## Versionamiento
Comandos utilizados:

```bash
git init
git add .
git commit -m "Estructura inicial del proyecto Mordiscos"
git branch -M main
git remote add origin https://github.com/TU-USUARIO/Mordiscos.git
git push -u origin main
```

El archivo `REPOSITORIO.txt` contiene el espacio para colocar el enlace definitivo del repositorio.
