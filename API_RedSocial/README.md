Api Red Social (Backend)

Este repositorio contiene el backend de una red social simplificada, desarrollado con **Java** y **Spring Boot**. La API gestiona usuarios, publicaciones, comentarios, "me gusta" y URLs de imágenes, implementando una arquitectura RESTful completa.

## 🛠️ Tecnologías Utilizadas

* **Java:** 25
* **Framework:** Spring Boot 3.5.7
* **Gestor de Dependencias:** Maven
* **Base de Datos:** MySQL
* **ORM:** Spring Data JPA / Hibernate
* **Herramientas Adicionales:** Spring Boot DevTools, Lombok (si aplica).

## ⚙️ Configuración del Proyecto

### 1. Requisitos Previos
Asegúrate de tener instalado:
* JDK 25 (o compatible)
* MySQL Server

### 2. Configuración de la Base de Datos
El proyecto utiliza una base de datos MySQL llamada `spring2`.

1.  Crea la base de datos en tu servidor MySQL:
    ```sql
    CREATE DATABASE spring2;
    ```
2.  Verifica las credenciales en `src/main/resources/application.properties`. La configuración por defecto es:
    ```properties
    spring.datasource.url=jdbc:mysql://localhost:3306/spring2
    spring.datasource.username=root
    spring.datasource.password=
    spring.jpa.hibernate.ddl-auto=none
    spring.jpa.show-sql=true
    spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect
    ```
    > **Nota:** Si tu usuario `root` tiene contraseña, edita la línea `spring.datasource.password` en el archivo `application.properties`.

### 3. Ejecución
Puedes ejecutar la aplicación utilizando el wrapper de Maven incluido:

```bash
# En Windows
./mvnw.cmd spring-boot:run

# En Linux/Mac
./mvnw spring-boot:run

La API estará disponible en: http://localhost:8080
```
### 4. Documentación de Endpoints

```bash
👤 Usuarios (/usuario)
Gestión de cuentas de usuario.

Método      Endpoint                Descripción
GET         /usuario/obtener        Listar todos los usuarios.
GET         /usuario/obtener/{id}   Obtener un usuario por ID.
POST        /usuario/añadir         Registrar un nuevo usuario.
PUT         /usuario/modificar/{id} Actualizar datos de un usuario.
DELETE      /usuario/borrar/{id}    Eliminar un usuario.
```

```bash
📝 Posts (/post)
Gestión de publicaciones y contenido.

Método      Endpoint                Descripción
GET         /post/obtener           Listar todos los posts.
GET         /post/obtener/{id}      Obtener un post específico por ID.
POST        /post/añadirsimple      Crear un post de solo texto.
POST        /post/añadirimagen      Crear un post que incluye URL de imagen.
PUT         /post/modificar/{id}    Editar texto o fecha de un post.
DELETE      /post/borrar/{id}       Eliminar un post.
```

```bash
💬 Comentarios (/comentarios)
Interacciones de usuarios en los posts.

Método      Endpoint                    Descripción
GET         /comentarios/obtener/{id}   Ver comentarios de un post (por ID de post).
POST        /comentarios/añadir         Publicar un nuevo comentario.
PUT         /comentarios/modificar/{id} Editar un comentario existente.
DELETE      /comentarios/eliminar/{id}  Borrar un comentario.
```

```bash
❤️ Me Gusta (/Megusta)
Sistema de likes.

Método      Endpoint                Descripción
GET         /Megusta/obtener/{id}   Ver likes de un post específico.
POST        /Megusta/añadir         Dar like a un post.
PUT         /Megusta/modificar/{id} Modificar relación de like (usuario/post).
DELETE      /Megusta/borrar/{id}    Quitar like.
```

```bash
🖼️ Imágenes (/imagenes)
Gestión de entidades de imagen.

Método      Endpoint                 Descripción
GET         /imagenes/obtener        Listar todas las imágenes registradas.
POST        /imagenes/añadir         Registrar una nueva imagen manualmente.
PUT         /imagenes/modificar/{id} Actualizar URL de una imagen.
DELETE      /imagenes/eliminar/{id}  Eliminar registro de imagen.
```

Desarrollado por [Jesus Negrete Calixtro] - 2025