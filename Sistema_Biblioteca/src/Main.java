import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        Scanner sc = new Scanner(System.in);
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("\n1. Ver libros");
            System.out.println("2. Prestar libro");
            System.out.println("3. Devolver libro");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    biblioteca.consultarLibros();
                    break;

                case 2:
                    biblioteca.consultarLibros();
                    System.out.print("ID del libro a prestar: ");
                    biblioteca.prestarLibros(sc.nextInt());
                    break;

                case 3:
                    biblioteca.consultarLibros();
                    System.out.print("ID del libro a devolver: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Fecha límite (yyyy-MM-dd): ");
                    try {
                        LocalDate fecha = LocalDate.parse(sc.nextLine());
                        biblioteca.recibirDevolucion(id, fecha);
                    } catch (DateTimeParseException e) {
                        System.out.println("Formato inválido. Usa yyyy-MM-dd");
                    }
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        }

        System.out.println("Hasta luego.");
        sc.close();
    }
}