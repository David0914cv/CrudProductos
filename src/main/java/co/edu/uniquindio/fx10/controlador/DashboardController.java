package co.edu.uniquindio.fx10.controlador;

import co.edu.uniquindio.fx10.App;
import co.edu.uniquindio.fx10.modelo.Producto;
import co.edu.uniquindio.fx10.repositorio.ProductoRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.util.Objects;

/**
 * Controlador para el Dashboard principal
 */
public class DashboardController {

    @FXML
    private BorderPane contenedorPrincipal;

    @FXML
    private VBox contentDashboard;

    @FXML
    public void initialize() {

    }

    @FXML
    private void onClear() {
        contentDashboard.getChildren().clear();
    }

    @FXML
    private void onTableProducts(){
        try {
            VBox vistaSecundaria = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/co/edu/uniquindio/fx10/vista/TableProducts.fxml")));
            contentDashboard.getChildren().setAll(vistaSecundaria); // Reemplaza el contenido
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Maneja el evento de click en el botón "Crear Producto"
     */
    @FXML
    private void onCreateProduct() {
        try {

            FXMLLoader loader = new FXMLLoader(App.class.getResource("/co/edu/uniquindio/fx10/vista/FormularioProducto.fxml"));
            Parent formulario = loader.load();


            FormularioProductoController controller = loader.getController();
            controller.setDashboardController(this);

            contentDashboard.getChildren().clear();
            contentDashboard.getChildren().add(formulario);
            
        } catch (IOException e) {
            showAlert("Error", "No se pudo cargar el formulario", Alert.AlertType.ERROR);
            e.printStackTrace();
        }
    }

    /**
     * Muestra una alerta al usuario
     */
    private void showAlert(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    public BorderPane getContenedorPrincipal() {
        return contenedorPrincipal;
    }
}

