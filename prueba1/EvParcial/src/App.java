import model.CursoCertificado;
import model.CursoLibre;
import model.GestorCapacitacion;

public class App {
    public static void main(String[] args) throws Exception {

        //instanciar cada objeto.

        CursoCertificado curso1 = new CursoCertificado("CUR-C01", 40, 25, "SENCE", false);
        CursoCertificado curso2 = new CursoCertificado("CUR-C02", 60, 20, "ChileValora", true);
        CursoLibre curso3 = new CursoLibre("CUR-L01", 20, 30, 25);
        CursoLibre curso4 = new CursoLibre("CUR-L02 ", 16, 15, 10);
        GestorCapacitacion gestor = new GestorCapacitacion();

        curso1.emitirDip(true);
        
        //registrar todos los cursos al gestor del sistema

        gestor.registrarCurso(curso1);
        gestor.registrarCurso(curso2);
        gestor.registrarCurso(curso3);
        gestor.registrarCurso(curso4);

        //

        //gestor.buscarCursoPorCodigo("CUR-01");
        gestor.buscarCursoPorCodigo("CUR-C01");
        gestor.buscarCursoPorCodigo("CUR-C02");
        gestor.listarCursos();

System.out.println("\n");

        // calcular gastos
        System.out.println("El valor a pagar para el curso: " + curso1.getCodigo() + " es de: \n");
        curso1.calcularCosto();
        System.out.println("\n");

        System.out.println("El valor a pagar para el curso: " + curso2.getCodigo() + " es de: \n");
        curso2.calcularCosto();
        System.out.println("\n");

        System.out.println("El valor a pagar para el curso: " + curso3.getCodigo() + " es de: \n");        
        curso3.calcularCosto();
        System.out.println("\n");

        System.out.println("El valor a pagar para el curso: " + curso4.getCodigo() + " es de: \n");
        curso4.calcularCosto();
        System.out.println("\n");

    }
}
