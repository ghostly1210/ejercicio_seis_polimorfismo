
class SensorMedidor extends Dispositivo implements Medible {
    private double valorMedicion;
    private String tipoMedicion;
    private String unidad;

    public SensorMedidor(String id, String nombre, String fabricante, double consumoElectrico, 
                         String ubicacion, double valorMedicion, String tipoMedicion, String unidad) {
        super(id, nombre, fabricante, consumoElectrico, ubicacion);
        this.valorMedicion = valorMedicion;
        this.tipoMedicion = tipoMedicion;
        this.unidad = unidad;
    }

    @Override
    public double tomarLectura() {
        return valorMedicion;
    }

    @Override
    public String obtenerUnidad() {
        return unidad;
    }

    public String getTipoMedicion() {
        return tipoMedicion;
    }

    @Override
    public String toString() {
        return String.format("[SENSOR MEDIDOR] ID: %s | %s (%s)\n" +
                           "  Ubicacion: %s\n" +
                           "  Tipo: %s | Lectura: %.2f %s | Consumo: %.2f W",
                           id, nombre, fabricante, ubicacion, tipoMedicion, valorMedicion, unidad, consumoElectrico);
    }
}