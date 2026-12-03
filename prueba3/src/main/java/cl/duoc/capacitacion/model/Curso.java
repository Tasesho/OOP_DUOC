package cl.duoc.capacitacion.model;

/**
 * Datos comunes de todos los registros de tipo curso.
 * <p>
 * El identificador (id) vale 0 mientras el registro no ha sido almacenado.
 * Los métodos set rechazan los datos inválidos con una IllegalArgumentException
 * cuyo mensaje explica el motivo.
 */
public abstract class Curso {

    private int id;
    private String codigo;
    private int duracion;
    private int cupoMaximo;

    protected Curso(String codigo, int duracion, int cupoMaximo) {
        setCodigo(codigo);
        setDuracion(duracion);
        setCupoMaximo(cupoMaximo);
    }

    /** @return identificador (0 si aún no ha sido almacenado). */
    public int getId() {
        return id;
    }

    /** @param id identificador asignado al almacenar el registro (no negativo). */
    public void setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("El identificador no puede ser negativo.");
        }
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El código no puede estar vacío.");
        }
        this.codigo = codigo.trim();
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        if (duracion < 4 || duracion > 200) {
            throw new IllegalArgumentException("La duración debe estar entre 4 y 200 horas.");
        }
        this.duracion = duracion;
    }

    public int getCupoMaximo() {
        return cupoMaximo;
    }

    public void setCupoMaximo(int cupoMaximo) {
        if (cupoMaximo <= 0) {
            throw new IllegalArgumentException("El cupo máximo debe ser mayor que cero.");
        }
        this.cupoMaximo = cupoMaximo;
    }

    /** @return tipo del registro: "Curso Certificado" o "Curso Libre". */
    public abstract String getTipo();

    /** @return costo del curso, en pesos. */
    public abstract double calcularCostoCurso();
}
