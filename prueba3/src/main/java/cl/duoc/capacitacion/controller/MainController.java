package cl.duoc.capacitacion.controller;

import cl.duoc.capacitacion.dao.CursoDAO;
import cl.duoc.capacitacion.dao.PersistenciaException;
import cl.duoc.capacitacion.model.Curso;
import cl.duoc.capacitacion.model.CursoCertificado;
import cl.duoc.capacitacion.model.CursoLibre;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import cl.duoc.capacitacion.dao.CursoDAO;
import cl.duoc.capacitacion.dao.CursoDAOImpl;
import cl.duoc.capacitacion.dao.PersistenciaException;

import java.util.Locale;

/**
 * Controlador de la ventana principal: formulario, tabla y área de mensajes.
 * Accede a los datos únicamente a través de la interfaz CursoDAO.
 */
public class MainController {
    // =====================================================================
    // EP3: asigna aquí tu implementación de CursoDAO
    //      (por ejemplo: = new MiImplementacionDAO();).
    //      No es necesario modificar ninguna otra parte de esta clase.
    // =====================================================================
    private final CursoDAO dao = new CursoDAOImpl();

    private static final Locale LOCALE_CL = Locale.forLanguageTag("es-CL");

    @FXML private ComboBox<String> cbTipo;
    @FXML private TextField txtCodigo;
    @FXML private TextField txtDuracion;
    @FXML private TextField txtCupoMaximo;
    @FXML private TextField txtEntidad;
    @FXML private CheckBox chkEvaluacionAlDia;
    @FXML private CheckBox chkOtorgaDiploma;
    @FXML private TextField txtInscritos;
    @FXML private Button btnRegistrar;
    @FXML private Button btnCancelar;

    @FXML private TableView<Curso> tabla;
    @FXML private TableColumn<Curso, Integer> colId;
    @FXML private TableColumn<Curso, String> colTipo;
    @FXML private TableColumn<Curso, String> colCodigo;
    @FXML private TableColumn<Curso, Integer> colDuracion;
    @FXML private TableColumn<Curso, Integer> colCupoMaximo;
    @FXML private TableColumn<Curso, String> colCosto;

    @FXML private Label lblMensaje;

    /** Registro que se está editando; null cuando el formulario registra uno nuevo. */
    private Curso enEdicion;

    @FXML
    private void initialize() {
        cbTipo.setItems(FXCollections.observableArrayList(CursoCertificado.TIPO, CursoLibre.TIPO));
        cbTipo.valueProperty().addListener((obs, anterior, actual) -> actualizarCamposPorTipo());

        colId.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getId()));
        colTipo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTipo()));
        colCodigo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCodigo()));
        colDuracion.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getDuracion()));
        colCupoMaximo.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getCupoMaximo()));
        colCosto.setCellValueFactory(c ->
                new SimpleStringProperty(formatearCosto(c.getValue().calcularCostoCurso())));
        tabla.setPlaceholder(new Label("No hay cursos para mostrar."));

        limpiarFormulario();
        cargarTabla();
    }

    // ---------------------------------------------------------------- acciones

    @FXML
    private void onRegistrar() {
        if (!hayDao()) {
            return;
        }
        Curso curso;
        try {
            curso = crearDesdeFormulario();
        } catch (IllegalArgumentException e) {
            mostrarError(e.getMessage());
            return;
        }

        try {
            if (enEdicion == null) {
                dao.insertar(curso);
                cargarTabla();
                limpiarFormulario();
                mostrarExito(describir(curso) + " registrado correctamente.");
            } else {
                curso.setId(enEdicion.getId());
                dao.actualizar(curso);
                cargarTabla();
                limpiarFormulario();
                mostrarExito(describir(curso) + " actualizado correctamente.");
            }
        } catch (PersistenciaException e) {
            mostrarError(e.getMessage());
        }
    }

    @FXML
    private void onEditar() {
        Curso seleccionada = tabla.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            mostrarError("Selecciona un curso de la tabla para editar.");
            return;
        }
        enEdicion = seleccionada;
        cbTipo.setValue(seleccionada.getTipo());
        cbTipo.setDisable(true);
        txtCodigo.setText(seleccionada.getCodigo());
        txtDuracion.setText(String.valueOf(seleccionada.getDuracion()));
        txtCupoMaximo.setText(String.valueOf(seleccionada.getCupoMaximo()));
        if (seleccionada instanceof CursoCertificado cursoCertificado) {
            txtEntidad.setText(cursoCertificado.getEntidad());
            chkEvaluacionAlDia.setSelected(cursoCertificado.isEvaluacionAlDia());
            chkOtorgaDiploma.setSelected(cursoCertificado.isOtorgaDiploma());
        } else if (seleccionada instanceof CursoLibre cursoLibre) {
            txtInscritos.setText(String.valueOf(cursoLibre.getInscritos()));
        }
        btnRegistrar.setText("Guardar cambios");
        btnCancelar.setDisable(false);
        txtCodigo.requestFocus();
        mostrarInfo("Editando " + describir(seleccionada)
                + ". Modifica los datos y presiona Guardar cambios.");
    }

    @FXML
    private void onCancelar() {
        limpiarFormulario();
        mostrarInfo("Edición cancelada.");
    }

    @FXML
    private void onEliminar() {
        if (!hayDao()) {
            return;
        }
        Curso seleccionada = tabla.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            mostrarError("Selecciona un curso de la tabla para eliminar.");
            return;
        }
        try {
            dao.eliminar(seleccionada.getId());
            if (enEdicion != null && enEdicion.getId() == seleccionada.getId()) {
                limpiarFormulario();
            }
            cargarTabla();
            mostrarExito(describir(seleccionada) + " eliminado correctamente.");
        } catch (PersistenciaException e) {
            mostrarError(e.getMessage());
        }
    }

    // ---------------------------------------------------------------- apoyo

    /** Vuelve a leer todos los registros desde el almacenamiento y los muestra en la tabla. */
    private void cargarTabla() {
        if (!hayDao()) {
            tabla.getItems().clear();
            return;
        }
        try {
            tabla.setItems(FXCollections.observableArrayList(dao.obtenerTodos()));
        } catch (PersistenciaException e) {
            tabla.getItems().clear();
            mostrarError("Error al leer la información: " + e.getMessage());
        }
    }

    private boolean hayDao() {
        if (dao == null) {
            mostrarError("Aún no hay una implementación de CursoDAO asignada en MainController.");
            return false;
        }
        return true;
    }

    private Curso crearDesdeFormulario() {
        String tipo = cbTipo.getValue();
        if (tipo == null) {
            throw new IllegalArgumentException("Selecciona el tipo.");
        }
        String codigo = txtCodigo.getText();
        int duracion = leerEntero(txtDuracion.getText(), "Duración: debe ser un número entero.");
        int cupoMaximo = leerEntero(txtCupoMaximo.getText(), "Cupo máximo: debe ser un número entero.");

        if (CursoCertificado.TIPO.equals(tipo)) {
            return new CursoCertificado(codigo, duracion, cupoMaximo, txtEntidad.getText(), chkEvaluacionAlDia.isSelected(), chkOtorgaDiploma.isSelected());
        }
        return new CursoLibre(codigo, duracion, cupoMaximo, leerEntero(txtInscritos.getText(), "Inscritos: debe ser un número entero."));
    }

    private int leerEntero(String texto, String mensajeError) {
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(mensajeError);
        }
    }

    private double leerDecimal(String texto, String mensajeError) {
        try {
            return Double.parseDouble(texto.trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(mensajeError);
        }
    }

    private void actualizarCamposPorTipo() {
        boolean esTipo1 = CursoCertificado.TIPO.equals(cbTipo.getValue());
        boolean esTipo2 = CursoLibre.TIPO.equals(cbTipo.getValue());
        txtEntidad.setDisable(!esTipo1);
        chkEvaluacionAlDia.setDisable(!esTipo1);
        chkOtorgaDiploma.setDisable(!esTipo1);
        txtInscritos.setDisable(!esTipo2);
    }

    private void limpiarFormulario() {
        enEdicion = null;
        cbTipo.setDisable(false);
        cbTipo.setValue(null);
        txtCodigo.clear();
        txtDuracion.clear();
        txtCupoMaximo.clear();
        txtEntidad.clear();
        chkEvaluacionAlDia.setSelected(false);
        chkOtorgaDiploma.setSelected(false);
        txtInscritos.clear();
        btnRegistrar.setText("Registrar");
        btnCancelar.setDisable(true);
        actualizarCamposPorTipo();
        tabla.getSelectionModel().clearSelection();
    }

    private String describir(Curso registro) {
        return registro.getCodigo() + " (" + registro.getTipo() + ")";
    }

    private String formatearCosto(double costo) {
        return String.format(LOCALE_CL, "$%,.0f", costo);
    }

    private void mostrarExito(String mensaje) {
        mostrarMensaje(mensaje, "#eef5ec", "#a9cfa1", "#1e4620");
    }

    private void mostrarInfo(String mensaje) {
        mostrarMensaje(mensaje, "#eef3f8", "#a8c1d9", "#1f3a56");
    }

    private void mostrarError(String mensaje) {
        mostrarMensaje(mensaje, "#fbeeee", "#e0a3a3", "#8a1f1f");
    }

    private void mostrarMensaje(String mensaje, String fondo, String borde, String texto) {
        lblMensaje.setStyle("-fx-padding: 8 10 8 10; -fx-background-color: " + fondo
                + "; -fx-border-color: " + borde + "; -fx-text-fill: " + texto + ";");
        lblMensaje.setText(mensaje);
    }
}
