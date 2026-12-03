package cl.duoc.capacitacion.model;

public class CursoCertificado extends Curso implements ConDiploma {

    private static final double COSTO_BASE = 85000;
    private static final double RECARGO_EVALUACION_PENDIENTE = 0.20;

    private String entidadCertificadora;
    private boolean evaluacionAlDia;
    private boolean diplomaEmitido;

    public CursoCertificado() {
    }

    public CursoCertificado(String codigo, int duracionHoras, int cupoMaximo, String entidadCertificadora, boolean evaluacionAlDia, boolean diplomaEmitido) {
        super(codigo, duracionHoras, cupoMaximo);
        setEntidadCertificadora(entidadCertificadora);
        setEvaluacionAlDia(evaluacionAlDia);
        setDiplomaEmitido(diplomaEmitido);
    }

    public String getEntidadCertificadora() {
        return entidadCertificadora;
    }

    public void setEntidadCertificadora(String entidadCertificadora) {
        if (entidadCertificadora == null || entidadCertificadora.trim().isEmpty()) {
            throw new IllegalArgumentException("La entidad certificadora no puede estar vacía.");
        }
        this.entidadCertificadora = entidadCertificadora.trim();
    }

    public boolean isEvaluacionAlDia() {
        return evaluacionAlDia;
    }

    public void setEvaluacionAlDia(boolean evaluacionAlDia) {
        this.evaluacionAlDia = evaluacionAlDia;
    }

    public void setDiplomaEmitido(boolean diplomaEmitido) {
        this.diplomaEmitido = diplomaEmitido;
    }

    @Override
    public boolean tieneDiplomaEmitido() {
        return diplomaEmitido;
    }

    @Override
    public void emitirDiploma() {
        this.diplomaEmitido = true;
    }

    @Override
    public double calcularCosto() {
        if (evaluacionAlDia) {
            return COSTO_BASE;
        }
        return COSTO_BASE + (COSTO_BASE * RECARGO_EVALUACION_PENDIENTE);
    }

    @Override
    public String getTipo() {
        return "Curso Certificado";
    }
}
