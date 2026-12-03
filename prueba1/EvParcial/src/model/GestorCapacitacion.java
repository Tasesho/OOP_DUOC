package model;

import java.util.ArrayList;
import java.util.List;

public class GestorCapacitacion {
    
    private static final List<Curso> ListaCursos = new ArrayList<>(); // se crea una lista de cursos de tipo Cursos

    public GestorCapacitacion(){}

    // ---------------no posee metodos set ni get ------------

    public void registrarCurso(Curso curso){

        if(curso==null){

            throw new IllegalArgumentException("No se puede dejar el paramtetro vacio");
        }

        ListaCursos.add(curso);  //luego de verificar aniade a la lista

        System.out.println("EL Curso: " + curso.getCodigo() + " Fue incorporado exitosamente.");
    }

    public Curso buscarCursoPorCodigo(String codigoCriterio) throws Exception {

        //Verifica que el parámetro de busqueda no sea inválido

        if (codigoCriterio == null || codigoCriterio.trim().isEmpty()) {
            throw new IllegalArgumentException("El código de búsqueda no puede estar vacío.");
        }

        // Busqueda en la lista

        for (Curso curso : ListaCursos) {

            if (curso.getCodigo().equalsIgnoreCase(codigoCriterio.trim())) {
                
                // sout con la info del objeto.

                System.out.println("\n--- BUSQUEDA POR CODIGO ---");
                System.out.println(curso.toString()); 
                
                return curso; // Retorna el curso si coincide
            }
        }

        // Valida Lanzar excepción si el ciclo termina y no encontra nada

        throw new IllegalArgumentException("Error: No se encontro ningún curso con el codigo '" + codigoCriterio);
    }

    //Recorre la colección e imprime todos los cursos llamando explícitamente al método toString().

    public void listarCursos() {

        if (ListaCursos.isEmpty()) {

            System.out.println("No hay cursos registrados en el sistema.");
            return;
        }

        System.out.println("\n--- LISTADO DE CURSOS ---");
        for (Curso curso : ListaCursos) {

            // invocamos el metodo toString()
            System.out.println(curso.toString());
        }
    }
}
