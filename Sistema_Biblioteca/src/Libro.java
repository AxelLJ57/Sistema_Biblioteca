public class Libro {

    private int id;
    private String titulo;
    private boolean disponible;

    public Libro(int id, String titulo) {
        this.id = id;
        this.titulo = titulo;
        this.disponible = true;
    }

    public void mostrarInfo() {
        String estado = disponible ? "Disponible" : "Prestado";
        System.out.println(id + ". " + titulo + " [" + estado + "]");
    }

    public void setDisponibilidad(boolean d) {
        disponible = d;
    }

    public boolean verDisponibilidad() {
        return disponible;
    }

    public int getId()      { return id; }
    public String getTitulo() { return titulo; }
}