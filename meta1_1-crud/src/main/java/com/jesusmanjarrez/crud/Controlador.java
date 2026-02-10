package com.jesusmanjarrez.crud;

import java.io.IOException;
import java.util.List;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class Controlador {

    @FXML private Label lblStatus;
    @FXML private TableView<Persona> tablaPersonas;
    @FXML private TableColumn<Persona, Integer> colId;
    @FXML private TableColumn<Persona, String> colNombre;
    @FXML private TableColumn<Persona, String> colDireccion;
    @FXML private TableColumn<Persona, Void> colAcciones;
    @FXML private TableColumn<Persona, String> colTelefonos;

    private PersonaDatos personaSeleccionada = new PersonaDatos();

    //Se ejecuta al abirr la pestania
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        //lista de direcciones
        colDireccion.setCellValueFactory(cellData -> {
    List<String> dirs = cellData.getValue().getDirecciones();
    if (dirs != null && !dirs.isEmpty()) {
        return new javafx.beans.property.SimpleStringProperty(String.join(" | ", dirs));
    }
    return new javafx.beans.property.SimpleStringProperty("");
});
        colTelefonos.setCellValueFactory(cellData -> {
        List<String> tels = cellData.getValue().getTelefonos();
        if (tels != null && !tels.isEmpty()) {
            return new javafx.beans.property.SimpleStringProperty(String.join(", ", tels));
        }
        return new javafx.beans.property.SimpleStringProperty("");
 
    });
        configurarBotonesAcciones();

        cargarDatos(); 
    }

    @FXML
    public void cargarDatos() {
        ObservableList<Persona> listaOb = FXCollections.observableArrayList(personaSeleccionada.listarTodo());
        tablaPersonas.setItems(listaOb);
    }

    @FXML
    public void eliminarPersona() {
        Persona seleccionada = tablaPersonas.getSelectionModel().getSelectedItem();
        
        if (seleccionada != null) {
            if (personaSeleccionada.eliminar(seleccionada.getId())) {
                lblStatus.setText("Eliminado correctamente");
                cargarDatos();
            }
        } 
    }


    private void configurarBotonesAcciones() {
    colAcciones.setCellFactory(param -> new TableCell<>() {
        private final Button btnEditar = new Button("Editar");
        private final Button btnEliminar = new Button("Borrar");
        private final HBox contenedor = new HBox(10, btnEditar, btnEliminar);

        {
            
            btnEditar.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white; -fx-cursor: hand;");
            btnEliminar.setStyle("-fx-background-color: #ff4444; -fx-text-fill: white; -fx-cursor: hand;");

            btnEditar.setOnAction(event -> {
    try {
        Persona p = getTableView().getItems().get(getIndex());
        
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/formularioAltaPersona.fxml"));
        Parent root = loader.load();

        FormularioControlodar modalController = loader.getController();
        modalController.setPersona(p); 

        Stage stage = new Stage();
        stage.setTitle("Editar Persona");
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setScene(new Scene(root));
        stage.showAndWait();
        
        cargarDatos(); // Refrescar la tabla al cerrar
    } catch (IOException e) {
        e.printStackTrace();
    }
});

            btnEliminar.setOnAction(event -> {
                Persona p = getTableView().getItems().get(getIndex());

                Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                alert.setTitle("Eliminar Registro");
                alert.setHeaderText("¿Estas seguro de eliminar a " + p.getNombre() + "?");

                if (alert.showAndWait().get() == ButtonType.OK) {
                    if (personaSeleccionada.eliminar(p.getId())) {
                        cargarDatos();
                        lblStatus.setText("Registro eliminado.");
                    } else {
                        lblStatus.setText("Error al eliminar en la base de datos.");
                    }
                }
            });
            
            contenedor.setAlignment(javafx.geometry.Pos.CENTER);
        }

        @Override
        protected void updateItem(Void item, boolean empty) {
            super.updateItem(item, empty);
            if (empty) {
                setGraphic(null);
            } else {
                setGraphic(contenedor);
            }
        }
    });
}

@FXML
public void abrirFormularioAlta() {
    try {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/formularioAltaPersona.fxml"));
        Parent root = loader.load();

        Stage stage = new Stage();
        stage.setTitle("Dar de alta Persona");
        stage.initModality(Modality.APPLICATION_MODAL); 
        stage.setScene(new Scene(root));
        
        stage.showAndWait(); 
        cargarDatos(); 
        
    } catch (IOException e) {
        System.err.println("Error al abrir el formulario: " + e.getMessage());
        e.printStackTrace();
    }
}
}