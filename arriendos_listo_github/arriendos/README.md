# Gestión de Arriendos de Vehículos (`arriendos`)

Aplicación de escritorio hecha con JavaFX y vistas FXML, conectada a MySQL/MariaDB mediante JDBC y patrón DAO para registrar, listar, editar y eliminar arriendos de autos (con 10% de descuento desde 7 días).

## Requisitos
- JDK 17 o superior (sugerido JDK 21)
- IntelliJ IDEA (Community o Ultimate) con Maven
- XAMPP (MySQL/MariaDB en puerto 3306, usuario `root` sin contraseña por defecto)

## Configuración de la base de datos
1. Abre XAMPP Control Panel e inicia **Apache** y **MySQL**.
2. Entra a `http://localhost/phpmyadmin` y abre la pestaña **SQL**.
3. Ejecuta primero `src/main/resources/db/schema.sql` y luego `src/main/resources/db/data.sql`.
4. (Opcional) Si tu MySQL tiene contraseña, escríbela en la constante `CLAVE` de `src/main/java/ayudantia/ejercicio/arriendos/config/Conexion.java`.
5. Ejecuta `TestConexion.java` para comprobar que la conexión funciona.

## Cómo ejecutar
- Desde IntelliJ IDEA: clic derecho en `src/main/java/ayudantia/ejercicio/arriendos/Launcher.java` → **Run 'Launcher.main()'**.
- Desde terminal (con Maven instalado):
  ```bash
  mvn clean javafx:run
  ```
