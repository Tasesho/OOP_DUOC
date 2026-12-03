package cl.duoc.capacitacion.model;

/**
 * Curso Certificado.
 * <p>
 * Costo del curso: base de $85.000; si la evaluación final no está al día, se incrementa en un 20%.
 */
public class CursoCertificado extends Curso implements ConDiploma {

    public static final String TIPO = "Curso Certificado";
    private static final double COSTO_BASE = 85000;
    private static final double RECARGO = 0.2;

    private String entidad;
    private boolean evaluacionAlDia;
    private boolean otorgaDiploma;

    public CursoCertificado(String codigo, int duracion, int cupoMaximo, String entidad, boolean evaluacionAlDia, boolean otorgaDiploma) {
        super(codigo, duracion, cupoMaximo);
        setEntidad(entidad);
        this.evaluacionAlDia = evaluacionAlDia;
        this.otorgaDiploma = otorgaDiploma;
    }

    public String getEntidad() {
        return entidad;
    }

    public void setEntidad(String entidad) {
        if (entidad == null || entidad.isBlank()) {
            throw new IllegalArgumentException("La entidad no puede estar vacía.");
        }
        this.entidad = entidad.trim();
    }

    public boolean isEvaluacionAlDia() {
        return evaluacionAlDia;
    }

    public void setEvaluacionAlDia(boolean evaluacionAlDia) {
        this.evaluacionAlDia = evaluacionAlDia;
    }

    @Override
    public boolean isOtorgaDiploma() {
        return otorgaDiploma;
    }

    @Override
    public void setOtorgaDiploma(boolean otorgaDiploma) {
        this.otorgaDiploma = otorgaDiploma;
    }

    @Override
    public String getTipo() {
        return TIPO;
    }

    @Override
    public double calcularCostoCurso() {
        double costo = COSTO_BASE;
        if (!evaluacionAlDia) {
            costo += COSTO_BASE * RECARGO;
        }
        return costo;
    }
}
