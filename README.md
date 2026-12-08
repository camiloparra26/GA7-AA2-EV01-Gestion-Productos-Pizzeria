# Modulo CRUD de productos - Pizzeria
**Evidencia:** GA7-220501096-AA2-EV01  
**Aprendiz:** Juan Camilo Parra Lopez

## Descripcion
Aplicacion Java de escritorio (Swing) para registrar, consultar, actualizar y eliminar productos de una pizzeria. La persistencia se realiza con JDBC y MySQL.

## Seleccion de base de datos
La guia exige JDBC, pero no especifica el motor utilizado en clase. Como no recuerdas cual usaron, este proyecto propone MySQL como alternativa tecnica. No se afirma que sea la base de datos enseñada por el SENA.

## Requisitos
- JDK 17 o superior.
- Maven 3.9 o superior.
- MySQL Server 8.0 o superior.
- Git.

## Preparacion
1. Inicia MySQL.
2. Ejecuta `database/schema.sql` desde MySQL Workbench o consola.
3. Configura las variables de entorno:
   - `DB_URL`: por defecto `jdbc:mysql://localhost:3306/pizzeria_db?useSSL=false&serverTimezone=UTC`
   - `DB_USER`: por defecto `root`
   - `DB_PASSWORD`: contrasena de MySQL.
4. Desde la carpeta del proyecto ejecuta `mvn clean package`.
5. Ejecuta la clase `co.pizzeria.app.Main` desde tu IDE (NetBeans, IntelliJ o Eclipse).

## CRUD
- Insertar: registra nombre, descripcion, precio y categoria.
- Consultar: lista productos de la base de datos.
- Actualizar: selecciona una fila, edita los campos y pulsa Actualizar.
- Eliminar: selecciona una fila y confirma la eliminacion.

## Arquitectura y estandares
- `model`: clase de entidad Producto.
- `dao`: consultas SQL y operaciones CRUD.
- `config`: conexion JDBC.
- `ui`: interfaz Swing.
- `app`: punto de entrada.
- Paquetes en minuscula; clases en PascalCase; metodos y variables en camelCase.
- `PreparedStatement` para consultas parametrizadas y `try-with-resources` para cerrar recursos JDBC.

## Git y GitHub
El proyecto incluye un repositorio Git local inicializado y un commit. Para publicarlo:
1. Crea en GitHub un repositorio vacio llamado `GA7-AA2-EV01-Gestion-Productos-Pizzeria`.
2. Copia la URL HTTPS real.
3. Ejecuta `git remote add origin URL_REAL` y `git push -u origin main`.
4. Pega la URL real en `ENLACE_REPOSITORIO.txt`.

No se inventa una URL de GitHub: debes crear el repositorio en tu propia cuenta y completar ese archivo antes de entregar.

## Documentacion
JDBC: https://docs.oracle.com/javase/tutorial/jdbc/
MySQL Connector/J: https://dev.mysql.com/doc/connector-j/en/
Git: https://git-scm.com/docs
