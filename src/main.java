
import java.util.Scanner;

/**
 *
 * @author ESTUDIANTES
 */
public class main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner lector = new Scanner(System.in);
        System.out.println("Ingrese la nota 1: ");
        double nota1 = lector.nextDouble();
        System.out.println("Ingrese la nota 2: ");
        double nota2 = lector.nextDouble();
        System.out.println("Ingrese la nota 3: ");
        double nota3 = lector.nextDouble();

        double p1 = nota1 * 0.30;
        double p2 = nota2 * 0.30;
        double p3 = nota3 * 0.40;

        double nf = p1 + p2 + p3;

        if (nf >= 1 && nf <= 1.9) {
            System.out.println("la nota es deficiente");
        }

        else if (nf >= 2 && nf <= 2.9) {
            System.out.println("la nota es insuficiente");
        }

        else if (nf >= 3 && nf <= 4) {
            System.out.println("aprobado");
        }

        else {
            System.out.println("Destacado");
        }
    }
}
