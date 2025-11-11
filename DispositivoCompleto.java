import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

class DispositivoCompleto extends Dispositivo implements Medible, Accionable, Registrable {
    private double valorMedicion;
    private String tipoMedicion;
    private double capacidad;
    private boolean estadoActivo;
    private String tipoAccion;
    private List<String> registros;

    public DispositivoCompleto(String id, String nombre, String fabricante, double consumoElectrico,
                              String ubicacion, double valorMedicion, String tipoMedicion, 
                              double capacidad, String tipoAccion) {
        super(id, nombre, fabricante, consumoElectrico, ubicacion);
        this.valorMedicion = valorMedicion;
        this.tipoMedicion = tipoMedicion;
        this.capacidad = capacidad;
        this.estadoActivo = false;
        this.tipoAccion = tipoAccion;
        this.registros = new ArrayList<>();
    }

    @Override
    public double tomarLectura() {
        return valorMedicion;
    }

    @Override
    public String obtenerUnidad() {
        return "multi-unidad";
    }

    public String getTipoMedicion() {
        return tipoMedicion;
    }

    @Override
    public void ejecutarAccion() {
        estadoActivo = true;
        guardarRegistro();
    }

    @Override
    public void detenerAccion() {
        estadoActivo = false;
        guardarRegistro();
    }

    public String getEstadoAccion() {
        return estadoActivo ? "Activo" : "Inactivo";
    }

    @Override
    public void guardarRegistro() {
        String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        String registro = String.format("[%s] Estado: %s, Lectura: %.2f", timestamp, getEstadoAccion(), valorMedicion);
        registros.add(registro);
    }

    @Override
    public String obtenerRegistros() {
        if (registros.isEmpty()) {
            return "Sin registros";
        }
        StringBuilder sb = new StringBuilder();
        for (String reg : registros) {
            sb.append(reg).append("\n");
        }
        return sb.toString();
    }

    @Override
    public List<String> obtenerHistorial() {
        return new ArrayList<>(registros);
    }

    @Override
    public String toString() {
        return String.format("[DISPOSITIVO COMPLETO] ID: %s | %s (%s)\n" +
                           "  Ubicacion: %s\n" +
                           "  Medicion: %s - %.2f | Accion: %s\n" +
                           "  Estado: %s | Capacidad: %.2f | Registros: %d | Consumo: %.2f W",
                           id, nombre, fabricante, ubicacion, tipoMedicion, valorMedicion, tipoAccion,
                           getEstadoAccion(), capacidad, registros.size(), consumoElectrico);
    }
}