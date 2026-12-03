package cl.duoc.capacitacion.model;

public class CursoLibre extends Curso {

    private static final double COSTO_BASE = 45000;
    private static final double RECARGO_INSCRITOS = 0.10;
    private static final int LIMITE_INSCRITOS = 20;

    private int inscritos;

    public CursoLibre() {
    }

    public CursoLibre(String codigo, int duracionHoras, int cupoMaximo, int inscritos) {
        super(codigo, duracionHoras, cupoMaximo);
        setInscritos(inscritos);
    }

    public int getInscritos() {
        return inscritos;
    }

    public void setInscritos(int inscritos) {
        if (inscritos < 0) {
            throw new IllegalArgumentException("La cantidad de inscritos debe ser mayor o igual a 0.");
        }
        this.inscritos = inscritos;
    }

    @Override
    public double calcularCosto() {
        if (inscritos > LIMITE_INSCRITOS) {
            return COSTO_BASE + (COSTO_BASE * RECARGO_INSCRITOS);
        }
        return COSTO_BASE;
    }

    @Override
    public String getTipo() {
        return "Curso Libre";
    }
}