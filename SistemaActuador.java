class SistemaActuador extends Dispositivo implements Accionable {
    private double capacidad;
    private boolean estadoActivo;
    private String tipoAccion;

    public SistemaActuador(String id, String nombre, String fabricante, double consumoElectrico,
                          String ubicacion, double capacidad, String tipoAccion) {
        super(id, nombre, fabricante, consumoElectrico, ubicacion);
        this.capacidad = capacidad;
        this.estadoActivo = false;
        this.tipoAccion = tipoAccion;
    }

    @Override
    public void ejecutarAccion() {
        estadoActivo = true;
    }

    @Override
    public void detenerAccion() {
        estadoActivo = false;
    }

    public String getEstadoAccion() {
        return estadoActivo ? "Activo" : "Inactivo";
    }

    @Override
    public String toString() {
        return String.format("[SISTEMA ACTUADOR] ID: %s | %s (%s)\n" +
                           "  Ubicacion: %s\n" +
                           "  Accion: %s | Estado: %s | Capacidad: %.2f | Consumo: %.2f W",
                           id, nombre, fabricante, ubicacion, tipoAccion, getEstadoAccion(), 
                           capacidad, consumoElectrico);
    }
}
