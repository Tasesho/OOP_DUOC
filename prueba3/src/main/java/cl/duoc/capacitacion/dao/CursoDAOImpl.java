package cl.duoc.capacitacion.dao;

import cl.duoc.capacitacion.conexion.ConexionBD;
import cl.duoc.capacitacion.model.Curso;
import cl.duoc.capacitacion.model.CursoCertificado;
import cl.duoc.capacitacion.model.CursoLibre;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación JDBC de CursoDAO en SQL.
 */
public class CursoDAOImpl implements CursoDAO {

    private static final int TIPO_CERTIFICADO = 1;
    private static final int TIPO_LIBRE = 2;

    private static final String SQL_SELECT_ALL =
            "SELECT id, id_tipo, codigo, duracion, cupo_maximo, entidad, evaluacion_al_dia, otorga_diploma, inscritos "
                    + "FROM curso ORDER BY id ASC";

    private static final String SQL_INSERT =
            "INSERT INTO curso (id_tipo, codigo, duracion, cupo_maximo, entidad, evaluacion_al_dia, otorga_diploma, inscritos) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

    private static final String SQL_UPDATE =
            "UPDATE curso SET id_tipo = ?, codigo = ?, duracion = ?, cupo_maximo = ?, "
                    + "entidad = ?, evaluacion_al_dia = ?, otorga_diploma = ?, inscritos = ? "
                    + "WHERE id = ?";

    private static final String SQL_DELETE =
            "DELETE FROM curso WHERE id = ?";

    @Override
    public List<Curso> obtenerTodos() throws PersistenciaException {
        List<Curso> cursos = new ArrayList<>();

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                cursos.add(mapearCurso(rs));
            }
            return cursos;

        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo obtener el listado de cursos desde la base de datos", e);
        }
    }

    @Override
    public void insertar(Curso curso) throws PersistenciaException {
        if (curso == null) {
            throw new PersistenciaException("No se puede insertar un curso nulo");
        }

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_INSERT, Statement.RETURN_GENERATED_KEYS)) {

            cargarParametrosComunesYSubtipo(ps, curso);

            int filasAfectadas = ps.executeUpdate();
            if (filasAfectadas == 0) {
                throw new PersistenciaException("No se pudo insertar el curso en la base de datos");
            }

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    curso.setId(keys.getInt(1));
                }
            }

        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo registrar el curso en la base de datos", e);
        }
    }

    @Override
    public void actualizar(Curso curso) throws PersistenciaException {
        if (curso == null || curso.getId() <= 0) {
            throw new PersistenciaException("No se puede actualizar un curso sin identificador valido");
        }

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_UPDATE)) {

            cargarParametrosComunesYSubtipo(ps, curso);
            ps.setInt(9, curso.getId());

            int filasAfectadas = ps.executeUpdate();
            if (filasAfectadas == 0) {
                throw new PersistenciaException("No se encontr el curso con ID " + curso.getId() + " para actualizar");
            }

        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo actuaizar el curso en la base de datos", e);
        }
    }

    @Override
    public void eliminar(int id) throws PersistenciaException {
        if (id <= 0) {
            throw new PersistenciaException("Identificador inbalido praa eliminar el curso");
        }

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_DELETE)) {

            ps.setInt(1, id);

            int filasAfectadas = ps.executeUpdate();
            if (filasAfectadas == 0) {
                throw new PersistenciaException("No se encontro el curso con ID " + id + " para eliminar");
            }

        } catch (SQLException e) {
            throw new PersistenciaException("No sepudo eliminar el curso de la base de datos", e);
        }
    }

    // ---------------------------------------------------------------- apoyo interno

    private void cargarParametrosComunesYSubtipo(PreparedStatement ps, Curso curso) throws SQLException, PersistenciaException {
        if (curso instanceof CursoCertificado cc) {
            ps.setInt(1, TIPO_CERTIFICADO);
            ps.setString(2, cc.getCodigo());
            ps.setInt(3, cc.getDuracion());
            ps.setInt(4, cc.getCupoMaximo());
            ps.setString(5, cc.getEntidad());
            ps.setBoolean(6, cc.isEvaluacionAlDia());
            ps.setBoolean(7, cc.isOtorgaDiploma());
            ps.setNull(8, Types.INTEGER);
        } else if (curso instanceof CursoLibre cl) {
            ps.setInt(1, TIPO_LIBRE);
            ps.setString(2, cl.getCodigo());
            ps.setInt(3, cl.getDuracion());
            ps.setInt(4, cl.getCupoMaximo());
            ps.setNull(5, Types.VARCHAR);
            ps.setNull(6, Types.BOOLEAN);
            ps.setNull(7, Types.BOOLEAN);
            ps.setInt(8, cl.getInscritos());
        } else {
            throw new PersistenciaException("Tipo de curso no soportado: " + curso.getClass().getSimpleName());
        }
    }

    private Curso mapearCurso(ResultSet rs) throws SQLException, PersistenciaException {
        int id = rs.getInt("id");
        int idTipo = rs.getInt("id_tipo");
        String codigo = rs.getString("codigo");
        int duracion = rs.getInt("duracion");
        int cupoMaximo = rs.getInt("cupo_maximo");

        Curso curso;
        if (idTipo == TIPO_CERTIFICADO) {
            String entidad = rs.getString("entidad");
            boolean evaluacionAlDia = rs.getBoolean("evaluacion_al_dia");
            boolean otorgaDiploma = rs.getBoolean("otorga_diploma");
            curso = new CursoCertificado(codigo, duracion, cupoMaximo, entidad, evaluacionAlDia, otorgaDiploma);
        } else if (idTipo == TIPO_LIBRE) {
            int inscritos = rs.getInt("inscritos");
            curso = new CursoLibre(codigo, duracion, cupoMaximo, inscritos);
        } else {
            throw new PersistenciaException("Tipo de curso desconocido en la base de datos (id_tipo=" + idTipo + ").");
        }

        curso.setId(id);
        return curso;
    }
}