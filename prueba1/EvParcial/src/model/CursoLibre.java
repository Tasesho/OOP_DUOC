package model;

public class CursoLibre extends Curso{
    private int inscritos; // cantidad de inscritos

    public CursoLibre(String codigo, int duracion, int cupo, int inscritos){
        super(codigo, duracion, cupo);
        setInscritos(inscritos);
    }

// ----------------getters-----------

    public int getInscritos(){
        return inscritos;
    }

    //--------------------setters-----------

    public void setInscritos(int inscritos){
        if(inscritos<=0){
            throw new IllegalArgumentException("La cantidad minima de personas es 1 . valor debe ser mayor o distinto de 0");
        }
        else{
            this.inscritos=inscritos;
        }
    }

    //--------------metodos---------------

    @Override
    public void calcularCosto() {
        float total= 0;

        if(inscritos>=20){
            total+=45000 +45000*0.1f;

            System.out.println("El valor total a pagar es de: " + total);

        }
        else{
            System.out.println("El valor a pagar es de: "+ 45000);
        }
    }

    
}
