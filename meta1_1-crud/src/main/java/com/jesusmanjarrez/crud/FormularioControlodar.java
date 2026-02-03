package com.jesusmanjarrez.crud;

import java.util.ArrayList;
import java.util.List;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class FormularioControlodar { 
    @FXML private TextField txtNombre;
    @FXML private TextField txtDireccion;
    
@FXML private VBox vboxTelefonos;
private List<TextField> listaInputsTels = new ArrayList<>(); 
    
    private PersonaDatos personaNueva = new PersonaDatos();

    private Persona personaSeleccionada;
    private boolean esEdicion = false;

    public void setPersona(Persona p) {
    this.personaSeleccionada = p;
    this.esEdicion = true;
    txtNombre.setText(p.getNombre());
    txtDireccion.setText(p.getDireccion());

    if (p.getTelefonos() != null) {
        for (String tel : p.getTelefonos()) {
            TextField tf = new TextField(tel);
            vboxTelefonos.getChildren().add(tf);
            listaInputsTels.add(tf);
        }
    }
}

    @FXML
public void guardarDesdeModal(ActionEvent event) {
    if (txtNombre.getText().isEmpty()) return;

    if (esEdicion) {
    personaSeleccionada.setNombre(txtNombre.getText());
    personaSeleccionada.setDireccion(txtDireccion.getText());

    // Limpiamos la lista vieja para poner los nuevos de los inputs dinámicos
    personaSeleccionada.getTelefonos().clear(); 
    for (TextField tf : listaInputsTels) {
        String num = tf.getText().trim();
        if (!num.isEmpty()) {
            personaSeleccionada.setTelefono(num);
        }
    }

    if (personaNueva.actualizar(personaSeleccionada)) {
        cancelar(event);
    }
    } else {
        // Lógica de insertar que ya tenías...
        Persona p = new Persona(txtNombre.getText(), txtDireccion.getText());
        
        p.getTelefonos().clear(); // Si es edición
for (TextField tf : listaInputsTels) {
    String num = tf.getText().trim();
    if (!num.isEmpty()) {
        p.setTelefono(num); // Se añade a la lista del objeto Persona
    }
}

        if (personaNueva.insertar(p)) cancelar(event);
    }
}

@FXML
public void agregarCampoTelefono() {
    TextField nuevoCampo = new TextField();
    nuevoCampo.setPromptText("Ingrese número");
    nuevoCampo.setMaxWidth(300.0); // Limita el ancho para que no choque con el scrollbar
    
    vboxTelefonos.getChildren().add(nuevoCampo);
    listaInputsTels.add(nuevoCampo);
    
    // Forzar al scroll a bajar automáticamente al final cuando agregas uno nuevo
    vboxTelefonos.layout();
}

    @FXML
public void cancelar(ActionEvent event) {
    // Obtenemos la ventana actual a partir del botón que disparó el evento
    Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
    // La cerramos sin hacer nada más
    stage.close();
}
}