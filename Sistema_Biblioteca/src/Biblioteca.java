import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

public class Biblioteca {

    private ArrayList<Libro> listaLibros = new ArrayList<>();

    public Biblioteca() {
        listaLibros.add(new Libro(1, "Cien años de soledad"));
        listaLibros.add(new Libro(2, "El principito"));
        listaLibros.add(new Libro(3, "Don Quijote de la Mancha"));
        listaLibros.add(new Libro(4, "1984"));
        listaLibros.add(new Libro(5, "Rayuela"));
    }

    public void consultarLibros() {
        System.out.println("\n--- Catálogo ---");
        for (Libro l : listaLibros) {
            l.mostrarInfo();
        }
    }

    public void prestarLibros(int id) {
        Libro libro = consultarLibro(id);
        if (libro == null) {
            System.out.println("No existe ese ID.");
        } else if (!libro.verDisponibilidad()) {
            System.out.println("Ese libro ya está prestado.");
        } else {
            libro.setDisponibilidad(false);
            System.out.println("Préstamo registrado: " + libro.getTitulo());
        }
    }

    public void recibirDevolucion(int id, LocalDate fechaLimite) {
        Libro libro = consultarLibro(id);
        if (libro == null) {
            System.out.println("No existe ese ID.");
            return;
        }
        if (libro.verDisponibilidad()) {
            System.out.println("Ese libro no estaba prestado.");
            return;
        }

        libro.setDisponibilidad(true);
        System.out.println("Devolución registrada: " + libro.getTitulo());

        // Multa si la fecha límite ya pasó
        LocalDate hoy = LocalDate.now();
        if (fechaLimite.isBefore(hoy)) {
            long dias = ChronoUnit.DAYS.between(fechaLimite, hoy);
            System.out.println("MULTA: " + dias + " días de atraso = $" + (dias * 5) + " MXN");
        }
    }

    public Libro consultarLibro(int id) {
        for (Libro l : listaLibros) {
            if (l.getId() == id) return l;
        }
        return null;
    }
}