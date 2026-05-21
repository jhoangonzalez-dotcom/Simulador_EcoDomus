package ecodomus;
import java.util.ArrayList;
import java.util.Collection;

public class Usuario {
    private String nombre;
    private Collection<Rutina> rutinas; // Agregación

    public Usuario(String nombre) {
        this.nombre = nombre;
        this.rutinas = new ArrayList<>();
    }

    public void crearRutina(Rutina r) {
        this.rutinas.add(r);
    }

    public void operarDispositivo(DispositivoBasico d) {
        System.out.println("\n[USUARIO] " + nombre + " acciona " + d.getNombre());
        d.encender();
    }

    public String getNombre() { return nombre; }
}
