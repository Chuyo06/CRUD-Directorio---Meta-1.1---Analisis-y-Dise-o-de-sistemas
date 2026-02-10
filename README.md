# Se agrego nueva normalizacion para que una direccion sea de una persona 
# o que un persona tenda muchas direcciones

CREATE TABLE Direcciones (
    id INT AUTO_INCREMENT PRIMARY KEY,
    calle VARCHAR(255) NOT NULL  
);

CREATE TABLE Personas_Direcciones ( 
    id_persona INT NOT NULL,
    id_direccion INT NOT NULL,
    PRIMARY KEY (id_persona, id_direccion),
    FOREIGN KEY (id_persona) REFERENCES Personas(id) ON DELETE CASCADE,
    FOREIGN KEY (id_direccion) REFERENCES Direcciones(id) ON DELETE CASCADE
);

# Imagenes del nuevo cambio modal con la parte de direccion implementado
![altaPersona](image/altaPersona2.png)
