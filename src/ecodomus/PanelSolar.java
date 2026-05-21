package ecodomus;

public class PanelSolar extends DispositivoBasico implements Conectable {
    private int capacidadGeneracion;

    public PanelSolar(String nombre, Fabricante fabricante, int capacidadGeneracion) {
        super(nombre, fabricante);
        this.capacidadGeneracion = capacidadGeneracion;
    }

    public int getCapacidadGeneracion() {
        return capacidadGeneracion;
    }

    public void setCapacidadGeneracion(int capacidadGeneracion) {
        this.capacidadGeneracion = capacidadGeneracion;
    }

    /**
     *
     * @return
     */
    @Override
    public boolean isEstadoEncendido() {
        return estadoEncendido;
    }

    /**
     *
     * @param estadoEncendido
     */
    @Override
    public void setEstadoEncendido(boolean estadoEncendido) {
        this.estadoEncendido = estadoEncendido;
    }
    
    
    

    @Override
    public void mostrarEstado() {
        String estado = estadoEncendido ? "GENERANDO" : "INACTIVO";
        System.out.println("   >> [P] " + nombre + " | Estado: " + estado + " | Generación: " + capacidadGeneracion + "W");
    }

    @Override
    public void conectarWifi() {
               System.out.println("[WIFI-ALERTA] Panel Solar ´" + nombre + "´ reportando metrics a la red");
    }

    @Override
    public void deconectarWifi() {
        System.out.println("[WIFI-ALERTA] Panel Solar ´" + nombre + "´ aislando del sistema central");
    }
}
