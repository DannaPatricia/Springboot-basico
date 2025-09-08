#  Mini Proyecto Spring Boot (Básico)

Este repositorio contiene un **mini proyecto desarrollado con Java Spring Boot**.  
El proyecto se conecta a una base de datos **PostgreSQL** y utiliza **Postman** como entorno de prueba.  

Se trata de una aplicación sencilla que implementa operaciones básicas **CRUD** e incluye las siguientes características:

- Registro de usuarios.
- Inicio de sesión (con contraseñas **hasheadas**).
- Arquitectura organizada y mantenible, separada en:
  - `model`
  - `dto`
  - `repository`
  - `config`
  - `controller`

---

##  Instalación y ejecución

Sigue los pasos para levantar el proyecto en tu entorno local:

### 1. Requisitos previos
- **Java 17** o superior instalado  
- **Maven** instalado  
- **PostgreSQL** en ejecución  
- **Git** para clonar el repositorio  

### 2. Clonar el repositorio
```bash
git clone https://github.com/tuusuario/tu-repo.git
cd tu-repo
```

### 3. Configurar la base de datos
Crea una base de datos en PostgreSQL, por ejemplo:
```bash
CREATE DATABASE mini_proyecto;
```
Luego, edita el archivo application.properties (o application.yml) con tus credenciales:
```bash
spring.datasource.url=jdbc:postgresql://localhost:5432/SupportApp
spring.datasource.username=tu_usuario
spring.datasource.password=tu_password
spring.jpa.hibernate.ddl-auto=update
```
### 4. Compilar y ejecutar el proyecto
```bash
mvn clean install
mvn spring-boot:run
```

### 5. Probar la API
Usa Postman o cURL para probar los endpoints disponibles (registro, login y operaciones CRUD de usuarios).

---

## Estructura del proyecto
src/main/java/com/tuusuario/proyecto
│── config/
│── controller/
│── dto/
│── model/
│── repository/
│── service/
