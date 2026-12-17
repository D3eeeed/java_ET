package ayudantia.ejercicio.arriendos.controller;

import ayudantia.ejercicio.arriendos.model.Arriendo;
import ayudantia.ejercicio.arriendos.model.ArriendoAuto;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;
import java.util.Optional;

public class ArriendoController {

    @FXML private TextField txtCodigo;
    @FXML private TextField txtCliente;
    @FXML private TextField txtDias;
    @FXML private TextField txtValorDiario;

    @FXML private Button btnRegistrar;
    @FXML private Button btnLimpiar;
    @FXML private Button btnEditar;
    @FXML private Button btnEliminar;

    @FXML private TableView<Arriendo> tableviewArriendos;
    @FXML private TableColumn<Arriendo, String> columnCodigo;
    @FXML private TableColumn<Arriendo, String> columnCliente;
    @FXML private TableColumn<Arriendo, Integer> columnDias;
    @FXML private TableColumn<Arriendo, String> columnValorDiario;
    @FXML private TableColumn<Arriendo, String> columnTotal;

    /* Lista observable: si cambia, el TableView se actualiza solo */
    private ObservableList<Arriendo> coleccion;

    /* Arriendo que se está editando (null = modo registro) */
    private Arriendo editable;

    @FXML
    public void initialize() {
        this.coleccion = FXCollections.observableArrayList();
        try {
            this.coleccion.addAll(Arriendo.listar());
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Carga de arriendos",
                    "Imposible cargar los arriendos.\n" + e.getMessage());
        }

        /* Columnas simples: el nombre debe coincidir con el getter (getCodigo -> "codigo") */
        this.columnCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        this.columnCliente.setCellValueFactory(new PropertyValueFactory<>("cliente"));
        this.columnDias.setCellValueFactory(new PropertyValueFactory<>("dias"));

        /* Columna propia de la subclase: requiere cast */
        this.columnValorDiario.setCellValueFactory(cellData -> {
            ArriendoAuto auto = (ArriendoAuto) cellData.getValue();
            return new SimpleStringProperty(formatearPesos(auto.getValorDiario()));
        });

        /* Columna calculada: usa polimorfismo (calcularTotal) */
        this.columnTotal.setCellValueFactory(cellData -> {
            double total = cellData.getValue().calcularTotal();
            return new SimpleStringProperty(formatearPesos(total));
        });

        this.tableviewArriendos.setItems(this.coleccion);
        this.txtCodigo.requestFocus();
    }

    @FXML
    void handleRegistrar(ActionEvent event) {
        try {
            Arriendo a = crearArriendo();

            if (this.editable == null) {
                /* MODO REGISTRO */
                if (this.coleccion.contains(a)) {
                    mostrarAlerta(Alert.AlertType.WARNING, "Gestión de arriendos",
                            "Ya existe un arriendo con el código " + a.getCodigo());
                    return;
                }
                a.crear();               // 1° base de datos
                this.coleccion.add(a);   // 2° tabla en pantalla
                mostrarAlerta(Alert.AlertType.INFORMATION, "Gestión de arriendos",
                        "Arriendo registrado exitosamente");
            } else {
                /* MODO EDICIÓN */
                a.actualizar();
                int indice = this.coleccion.indexOf(a);
                this.coleccion.set(indice, a);
                mostrarAlerta(Alert.AlertType.INFORMATION, "Gestión de arriendos",
                        "Arriendo actualizado exitosamente");
            }
            this.handleLimpiar(event);
        } catch (NumberFormatException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Datos inválidos",
                    "Días y valor diario deben ser números enteros.");
        } catch (IllegalArgumentException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Datos inválidos", e.getMessage());
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Base de datos",
                    "No se pudo guardar el arriendo.\n" + e.getMessage());
        }
    }

    @FXML
    void handleLimpiar(ActionEvent event) {
        this.txtCodigo.setText("");
        this.txtCliente.setText("");
        this.txtDias.setText("");
        this.txtValorDiario.setText("");
        this.txtCodigo.setEditable(true);

        this.btnRegistrar.setText("Registrar");
        this.tableviewArriendos.getSelectionModel().clearSelection();
        this.editable = null;

        this.txtCodigo.requestFocus();
    }

    @FXML
    void handleEditar(ActionEvent event) {
        Arriendo seleccionado = this.tableviewArriendos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Editar arriendo",
                    "Primero selecciona un arriendo de la tabla.");
            return;
        }
        this.editable = seleccionado;

        ArriendoAuto auto = (ArriendoAuto) seleccionado;
        this.txtCodigo.setText(auto.getCodigo());
        this.txtCodigo.setEditable(false);   // la clave primaria no se modifica
        this.txtCliente.setText(auto.getCliente());
        this.txtDias.setText(String.valueOf(auto.getDias()));
        this.txtValorDiario.setText(String.valueOf(auto.getValorDiario()));

        this.btnRegistrar.setText("Guardar");
    }

    @FXML
    void handleEliminar(ActionEvent event) {
        Arriendo seleccionado = this.tableviewArriendos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Eliminar arriendo",
                    "Primero selecciona un arriendo de la tabla.");
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText("¿Seguro que deseas eliminar este arriendo?");
        confirmacion.setContentText("Código: " + seleccionado.getCodigo()
                + "\nCliente: " + seleccionado.getCliente()
                + "\nEsta acción no se puede deshacer.");

        Optional<ButtonType> respuesta = confirmacion.showAndWait();
        if (respuesta.isPresent() && respuesta.get() == ButtonType.OK) {
            try {
                seleccionado.eliminar();                 // 1° base de datos
                this.coleccion.remove(seleccionado);     // 2° tabla en pantalla
                mostrarAlerta(Alert.AlertType.INFORMATION, "Eliminado",
                        "El arriendo se eliminó correctamente.");
                this.handleLimpiar(event);
            } catch (SQLException e) {
                mostrarAlerta(Alert.AlertType.ERROR, "Eliminación de arriendos",
                        "Imposible eliminar.\n" + e.getMessage());
            }
        }
    }

    /* Recoge los datos desde la vista y construye el objeto */
    private Arriendo crearArriendo() {
        String codigo = this.txtCodigo.getText();
        String cliente = this.txtCliente.getText();
        int dias = Integer.parseInt(this.txtDias.getText().trim());
        int valorDiario = Integer.parseInt(this.txtValorDiario.getText().trim());
        return new ArriendoAuto(codigo, cliente, dias, valorDiario);
    }

    /* 176400.0 -> "$176.400" */
    private String formatearPesos(double monto) {
        return "$" + String.format("%,.0f", monto).replace(',', '.');
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
