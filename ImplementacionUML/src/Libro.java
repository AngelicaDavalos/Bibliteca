public class Libro {

    private String isbn;
    private String titulo;
    private boolean estado; // true = disponible

    public Libro(String isbn, String titulo) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.estado = true;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean isDisponible() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public boolean verificarDisponibilidad() {
        return estado;
    }

    @Override
    public String toString() {
        return "ISBN: " + isbn +
                " | Título: " + titulo +
                " | Disponible: " + estado;
    }
}