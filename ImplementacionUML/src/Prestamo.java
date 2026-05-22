import java.time.LocalDate;

public class Prestamo {

    private LocalDate fechaPrestamo;
    private LocalDate fechaEntrega;
    private LocalDate fechaDevolucion;

    public Prestamo(LocalDate fechaPrestamo, LocalDate fechaEntrega) {
        this.fechaPrestamo = fechaPrestamo;
        this.fechaEntrega = fechaEntrega;
    }

    public void registrarPrestamo() {
        System.out.println("Préstamo registrado.");
    }

    public void registrarDevolucion() {
        fechaDevolucion = LocalDate.now();
        System.out.println("Devolución registrada el: " + fechaDevolucion);
    }

    public boolean verificarRetraso(LocalDate fechaLimite) {
        return LocalDate.now().isAfter(fechaLimite);
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public LocalDate getFechaEntrega() {
        return fechaEntrega;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }
}