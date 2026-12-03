package model;

import service.conDiploma;

public class CursoCertificado extends Curso implements conDiploma{
    
    private String entidad; //Entidad Certificadora (SENCE)
    private boolean evFinal; // Evaluacion final al dia? true or false
    private boolean diploma; // si fue emitido el diploma

    public CursoCertificado(String codigo, int duracion, int cupo, String entidad, boolean evFinal){
        super(codigo, duracion, cupo);
        setEntidad(entidad);
        setEvFinal(evFinal);
        //setDiploma(diploma);
    }

    public String getEntidad(){
        return entidad;
    }

    public boolean getEvFinal(){
        return evFinal;
    }

    //-------------setters-------------

    public void setEntidad(String entidad){
    if(entidad == null || entidad.isEmpty()){
            throw new IllegalArgumentException("El valor de Entidad NO puede ser NULO ni vacio.");
        }
        this.entidad=entidad;
    }

    public void setEvFinal(boolean evFinal){
       this.evFinal=evFinal;
    }


    public void setDiploma(boolean diploma){
        this.diploma=diploma;
    }
    

    //--------metodos-------------

    @Override
    public void calcularCosto() {
        float total= 0;

        if(evFinal==false){
            total+=85000 +85000*0.2f;

            System.out.println("El valor total a pagar es de: " + total);

        }
        else{
            System.out.println("El valor a pagar es de: "+ 85000);
        }
    }

    @Override
    public boolean isdiploma() {
        return diploma;
    }

    @Override
    public void emitirDip(boolean diploma) {
        setDiploma(diploma);       
    }
}

