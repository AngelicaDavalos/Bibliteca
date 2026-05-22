import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

public class Biblioteca {

    private ArrayList<Libro> libros;

    public Biblioteca() {
        libros = new ArrayList<>();
    }

    public void agregarLibro(Libro libro) {
        libros.add(libro);
    }

    public void consultarLibro(String titulo) {

        boolean encontrado = false;

        for (Libro libro : libros) {

            if (libro.getTitulo().equalsIgnoreCase(titulo)) {
                System.out.println(libro);
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("Libro no encontrado.");
        }
    }

    public void mostrarCatalogo() {

        if (libros.isEmpty()) {
            System.out.println("No hay libros registrados.");
            return;
        }

        for (Libro libro : libros) {
            System.out.println(libro);
        }
    }

    public void prestarLibro(String isbn) {

        for (Libro libro : libros) {

            if (libro.getIsbn().equals(isbn)) {

                if (libro.verificarDisponibilidad()) {

                    libro.setEstado(false);

                    Prestamo prestamo = new Prestamo(
                            LocalDate.now(),
                            LocalDate.now().plusDays(7)
                    );

                    prestamo.registrarPrestamo();

                    System.out.println("Libro prestado correctamente.");
                    System.out.println("Fecha límite: " +
                            prestamo.getFechaEntrega());

                } else {
                    System.out.println("El libro no está disponible.");
                }

                return;
            }
        }

        System.out.println("Libro no encontrado.");
    }

    public void devolverLibro(String isbn, LocalDate fechaLimite) {

        for (Libro libro : libros) {

            if (libro.getIsbn().equals(isbn)) {

                libro.setEstado(true);

                Prestamo prestamo = new Prestamo(
                        LocalDate.now(),
                        fechaLimite
                );

                prestamo.registrarDevolucion();

                if (prestamo.verificarRetraso(fechaLimite)) {

                    long dias =
                            ChronoUnit.DAYS.between(
                                    fechaLimite,
                                    LocalDate.now()
                            );

                    Multa multa = new Multa((int) dias);

                    System.out.println("El libro tiene retraso.");
                    System.out.println(multa);

                } else {
                    System.out.println("Libro devuelto sin retraso.");
                }

                return;
            }
        }

        System.out.println("Libro no encontrado.");
    }
}