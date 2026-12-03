package cl.duoc.capacitacion.controller;

import cl.duoc.capacitacion.model.Curso;
import cl.duoc.capacitacion.model.CursoCertificado;
import cl.duoc.capacitacion.model.CursoLibre;
import cl.duoc.capacitacion.repository.CursoCertificadoRepository;
import cl.duoc.capacitacion.repository.CursoLibreRepository;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;
import java.util.List;

public class MainController {

    // Formulario
    @FXML private ComboBox<String> cbTipo;
    @FXML private TextField txtCodigo;
    @FXML private TextField txtDuracion;
    @FXML private TextField txtCupoMaximo;
    @FXML private TextField txtInscritos;
    @FXML private TextField txtEntidadCertificadora;
    @FXML private ComboBox<String> cbEvFinal;
    @FXML private ComboBox<String> cbDiplomaEmitido;
    @FXML private Button btnRegistrar;

    // Tabla
    @FXML private TableView<Curso> tblCursos;
    @FXML private TableColumn<Curso, String> colTipo;
    @FXML private TableColumn<Curso, String> colCodigo;
    @FXML private TableColumn<Curso, Integer> colDuracion;
    @FXML private TableColumn<Curso, Integer> colCupo;
    @FXML private TableColumn<Curso, Double> colCosto;
    @FXML private Button btnEliminar;

    // Mensajes
    @FXML private Label lblMensaje;

    // Repositorios y Lista Observable
    private final CursoCertificadoRepository certificadoRepo = new CursoCertificadoRepository();
    private final CursoLibreRepository libreRepo = new CursoLibreRepository();
    private final ObservableList<Curso> listaCursos = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        // Configurar opciones de ComboBoxes
        cbTipo.setItems(FXCollections.observableArrayList("Curso certificado", "Curso libre"));
        cbEvFinal.setItems(FXCollections.observableArrayList("Sí", "No"));
        cbDiplomaEmitido.setItems(FXCollections.observableArrayList("Sí", "No"));

        // Configurar mapeo de columnas de la Tabla
        colTipo.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getTipo()));
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colDuracion.setCellValueFactory(new PropertyValueFactory<>("duracionHoras"));
        colCupo.setCellValueFactory(new PropertyValueFactory<>("cupoMaximo"));
        colCosto.setCellValueFactory(data -> new SimpleObjectProperty<>(data.getValue().calcularCosto()));

        tblCursos.setItems(listaCursos);

        // Cargar datos persistidos al iniciar
        cargarDatosGuardados();
    }

    @FXML
    private void onTipoChange(ActionEvent event) {
        String tipo = cbTipo.getValue();
        if ("Curso certificado".equals(tipo)) {
            txtEntidadCertificadora.setDisable(false);
            cbEvFinal.setDisable(false);
            cbDiplomaEmitido.setDisable(false);

            txtInscritos.setDisable(true);
            txtInscritos.clear();
        } else if ("Curso libre".equals(tipo)) {
            txtInscritos.setDisable(false);

            txtEntidadCertificadora.setDisable(true);
            txtEntidadCertificadora.clear();
            cbEvFinal.setValue(null);
            cbEvFinal.setDisable(true);
            cbDiplomaEmitido.setValue(null);
            cbDiplomaEmitido.setDisable(true);
        }
    }

    @FXML
    private void onRegistrarAction(ActionEvent event) {
        String tipo = cbTipo.getValue();
        if (tipo == null) {
            lblMensaje.setText("Error en el registro: Debe seleccionar un tipo de curso.");
            return;
        }

        String codigo = txtCodigo.getText();
        if (codigo == null || codigo.trim().isEmpty()) {
            lblMensaje.setText("Error en el campo Código: no puede estar vacío ni contener solo espacios.");
            return;
        }

        int duracion;
        try {
            duracion = Integer.parseInt(txtDuracion.getText().trim());
            if (duracion < 4 || duracion > 200) {
                lblMensaje.setText("Error en la Duración: debe ser un número entero entre 4 y 200 horas.");
                return;
            }
        } catch (NumberFormatException e) {
            lblMensaje.setText("Error en la Duración: debe ingresar un número entero válido.");
            return;
        }

        int cupo;
        try {
            cupo = Integer.parseInt(txtCupoMaximo.getText().trim());
            if (cupo <= 0) {
                lblMensaje.setText("Error en el Cupo Máximo: debe ser un número entero mayor que 0.");
                return;
            }
        } catch (NumberFormatException e) {
            lblMensaje.setText("Error en el Cupo Máximo: debe ingresar un número entero válido.");
            return;
        }

        Curso nuevoCurso = null;

        if ("Curso certificado".equals(tipo)) {
            String entidad = txtEntidadCertificadora.getText();
            if (entidad == null || entidad.trim().isEmpty()) {
                lblMensaje.setText("Error en la Entidad Certificadora: no puede estar vacía ni contener solo espacios.");
                return;
            }

            if (cbEvFinal.getValue() == null) {
                lblMensaje.setText("Error en Evaluación Final: debe indicar si está al día (Sí/No).");
                return;
            }

            if (cbDiplomaEmitido.getValue() == null) {
                lblMensaje.setText("Error en Diploma Emitido: debe indicar si tiene diploma emitido (Sí/No).");
                return;
            }

            boolean evAlDia = "Sí".equalsIgnoreCase(cbEvFinal.getValue());
            boolean diplomaEmitido = "Sí".equalsIgnoreCase(cbDiplomaEmitido.getValue());

            try {
                nuevoCurso = new CursoCertificado(codigo, duracion, cupo, entidad, evAlDia, diplomaEmitido);
            } catch (IllegalArgumentException e) {
                lblMensaje.setText("Error: " + e.getMessage());
                return;
            }

        } else if ("Curso libre".equals(tipo)) {
            int inscritos;
            try {
                inscritos = Integer.parseInt(txtInscritos.getText().trim());
                if (inscritos < 0) {
                    lblMensaje.setText("Error en Inscritos: debe ser un número entero mayor o igual a 0.");
                    return;
                }
            } catch (NumberFormatException e) {
                lblMensaje.setText("Error en Inscritos: debe ingresar un número entero válido.");
                return;
            }

            try {
                nuevoCurso = new CursoLibre(codigo, duracion, cupo, inscritos);
            } catch (IllegalArgumentException e) {
                lblMensaje.setText("Error: " + e.getMessage());
                return;
            }
        }

        if (nuevoCurso != null) {
            listaCursos.add(nuevoCurso);
            guardarPersistencia();
            lblMensaje.setText(codigo.trim() + " " + tipo.toLowerCase() + ", registrado correctamente.");
            limpiarFormulario();
        }
    }

    @FXML
    private void onEliminarAction(ActionEvent event) {
        Curso seleccionado = tblCursos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            lblMensaje.setText("Debe seleccionar un curso de la tabla para eliminar.");
            return;
        }

        listaCursos.remove(seleccionado);
        guardarPersistencia();
        lblMensaje.setText("Curso " + seleccionado.getCodigo() + " eliminado correctamente.");
    }

    private void cargarDatosGuardados() {
        listaCursos.clear();
        List<CursoCertificado> certificados = certificadoRepo.obtenerTodos();
        List<CursoLibre> libres = libreRepo.obtenerTodos();

        if (certificados != null) {
            listaCursos.addAll(certificados);
        }
        if (libres != null) {
            listaCursos.addAll(libres);
        }

        lblMensaje.setText("Sistema listo. Cursos cargados: " + listaCursos.size());
    }

    private void guardarPersistencia() {
        List<CursoCertificado> certificados = new ArrayList<>();
        List<CursoLibre> libres = new ArrayList<>();

        for (Curso curso : listaCursos) {
            if (curso instanceof CursoCertificado) {
                certificados.add((CursoCertificado) curso);
            } else if (curso instanceof CursoLibre) {
                libres.add((CursoLibre) curso);
            }
        }

        certificadoRepo.guardarTodos(certificados);
        libreRepo.guardarTodos(libres);
    }

    private void limpiarFormulario() {
        cbTipo.setValue(null);
        txtCodigo.clear();
        txtDuracion.clear();
        txtCupoMaximo.clear();

        txtInscritos.clear();
        txtInscritos.setDisable(true);

        txtEntidadCertificadora.clear();
        txtEntidadCertificadora.setDisable(true);

        cbEvFinal.setValue(null);
        cbEvFinal.setDisable(true);

        cbDiplomaEmitido.setValue(null);
        cbDiplomaEmitido.setDisable(true);
    }
}