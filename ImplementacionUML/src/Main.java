import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Biblioteca biblioteca = new Biblioteca();

        biblioteca.agregarLibro(
                new Libro("001", "Java Básico"));

        biblioteca.agregarLibro(
                new Libro("002", "POO en Java"));

        biblioteca.agregarLibro(
                new Libro("003", "Estructuras de Datos"));

        int opcion;

        do {

            System.out.println("\n---- SISTEMA BIBLIOTECA -----");
            System.out.println("1. Ver catálogo");
            System.out.println("2. Consultar libro");
            System.out.println("3. Prestar libro");
            System.out.println("4. Devolver libro");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:

                    biblioteca.mostrarCatalogo();
                    break;

                case 2:

                    System.out.print("Ingrese título: ");
                    String titulo = sc.nextLine();

                    biblioteca.consultarLibro(titulo);

                    break;

                case 3:

                    System.out.print("Ingrese ISBN: ");
                    String isbnPrestamo = sc.nextLine();

                    biblioteca.prestarLibro(isbnPrestamo);

                    break;

                case 4:

                    System.out.print("Ingrese ISBN: ");
                    String isbnDevolucion = sc.nextLine();

                    System.out.print(
                            "Ingrese fecha límite (AAAA-MM-DD): ");

                    String fechaTexto = sc.nextLine();

                    LocalDate fechaLimite =
                            LocalDate.parse(fechaTexto);

                    biblioteca.devolverLibro(
                            isbnDevolucion,
                            fechaLimite
                    );

                    break;

                case 5:

                    System.out.println("Saliendo del sistema...");
                    break;

                default:

                    System.out.println("Opción inválida.");
            }

        } while (opcion != 5);

        sc.close();
    }
}