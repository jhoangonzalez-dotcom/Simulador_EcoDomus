package ecodomus;

public abstract class DispositivoBasico {
    protected String nombre;
    protected boolean estadoEncendido;
    protected Fabricante fabricante; 

    public DispositivoBasico(String nombre, Fabricante fabricante) {
        this.nombre = nombre;
        this.fabricante = fabricante;
        this.estadoEncendido = false;
    }


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public boolean isEstadoEncendido() {
        return estadoEncendido;
    }

    public void setEstadoEncendido(boolean estadoEncendido) {
        this.estadoEncendido = estadoEncendido;
    }

    // 3. MÉTODOS (Comportamiento)
    public void encender() {
        this.estadoEncendido = true;
        System.out.println("[SISTEMA] El dispositivo '" + this.nombre + "' ha sido ENCENDIDO.");
    }

    public void apagar() {
        this.estadoEncendido = false;
        System.out.println("[SISTEMA] El dispositivo '" + this.nombre + "' ha sido APAGADO.");
    }

//    public void mostrarEstado() {
//        String estadoActual = this.estadoEncendido ? "ENCENDIDO" : "APAGADO";
//        System.out.println("-> Estado de '" + this.nombre + "': " + estadoActual);
//    }
    public abstract void mostrarEstado();
}