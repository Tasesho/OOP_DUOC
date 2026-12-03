package model;

public abstract class Curso{

    private String codigo;
    private int duracion;  //en horas
    private int cupo;
    
    public Curso(String codigo, int duracion, int cupo){
        setCodigo(codigo);
        setDuracion(duracion);
        setCupo(cupo);
    }

    // --------------------getters----------------

    public String getCodigo(){
        return codigo;
    }

    public int getDuracion(){
        return duracion;
    }

    public int getCupo(){
        return cupo;
    }

    //------------------setters------------------

    public void setCodigo(String codigo){
        if(codigo == null || codigo.isEmpty()){
            throw new IllegalArgumentException("El codigo e curso no puede ser ni NULO ni vacio.");
        }
        this.codigo=codigo;
    }

    public void setDuracion(int duracion){
        if(duracion<4 && duracion>200){
            throw new IllegalArgumentException("La duracion del curso debe estar entre 4 hrs y 200hrs");
        }
        this.duracion=duracion;
    }

    public void setCupo(int cupo){
        if(cupo<=0){
            throw new IllegalArgumentException("Los cupos deben ser mayores a 0");
        }
        this.cupo=cupo;
    }    

    // --------------------------metodos------------------


    public abstract void calcularCosto();

     @Override
    public String toString(){
        return getClass().getSimpleName() + ": " + codigo + "| Duracion en hroas: " + duracion;
    }
}