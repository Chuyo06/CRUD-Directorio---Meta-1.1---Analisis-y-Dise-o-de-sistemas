# CRUD - Directorio
Este es  un proyecto el cual se tiene un directorio sencillo para manejar la informacion personal de una Persona.

# Lenguaje y herramientas utilizadas
- Java 21
- JavaFX 21
- Base de datos MySQL
- Driver: MySQL ConnecterJ
- Maven

# Configuracion de la base de datos
CREATE DATABASE IF NOT EXISTS directorio;
USE directorio;

CREATE TABLE IF NOT EXISTS Personas(
id INT AUTO_INCREMENT PRIMARY KEY,
nombre VARCHAR(80) not null,
direccion VARCHAR(150)
);

CREATE TABLE IF NOT EXISTS Telefonos(
id INT AUTO_INCREMENT PRIMARY KEY,
telefono VARCHAR(25) not null,
id_persona INT,
FOREIGN KEY(id_persona) REFERENCES Personas(id)
ON DELETE CASCADE
);

# Ejecucion

mvn clean compile
mvn javafx:run

# Pruebas de intefaz

## Pantalla principal
![Principal](image/index.png)

## Modal alta Persona
![altaPersona](image/altaPersona.png)

## Pantalla edicion Persona
![edicionPersona](image/actualizarPersona.png)

## Pantalla eliminar Persona
![Principal](image/eliminarPersona.png)