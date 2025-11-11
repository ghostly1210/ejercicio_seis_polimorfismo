import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class SistemaGestion {
    private List<Dispositivo> dispositivos;

    public SistemaGestion() {
        dispositivos = new ArrayList<>();
        inicializar();
    }

    private void inicializar() {
        // Sensores Medidores (3)
        dispositivos.add(new SensorMedidor(
            "SM001", "Sensor Humedad Suelo Principal", "AgroTech", 5.5, "Parcela A",
            68.3, "Humedad", "%"
        ));
        dispositivos.add(new SensorMedidor(
            "SM002", "Sensor pH Tierra Sector Norte", "SoilMaster", 4.2, "Parcela B",
            6.8, "pH", "pH"
        ));
        dispositivos.add(new SensorMedidor(
            "SM003", "Sensor Temperatura Ambiental", "WeatherPro", 3.8, "Estacion Central",
            24.5, "Temperatura", "°C"
        ));

        // Sistemas Actuadores (3)
        dispositivos.add(new SistemaActuador(
            "SA001", "Valvula Riego Principal", "IrrigaTech", 45.0, "Sala de Control",
            500.0, "Apertura de valvula"
        ));
        dispositivos.add(new SistemaActuador(
            "SA002", "Aspersor Sector Norte", "WaterFlow", 120.0, "Parcela B",
            250.0, "Aspersion"
        ));
        dispositivos.add(new SistemaActuador(
            "SA003", "Sistema Fertilizacion", "NutriSys", 35.0, "Area de Cultivo",
            100.0, "Dosificacion"
        ));

        // Dispositivos Completos (4)
        dispositivos.add(new DispositivoCompleto(
            "DC001", "Dron Multiespectral Alpha", "SkyAgro", 180.0, "Hangar Principal",
            0, "Imagenes", 512, "Captura y Analisis"
        ));
        dispositivos.add(new DispositivoCompleto(
            "DC002", "Estacion Meteorologica Inteligente", "WeatherPro", 25.0, "Torre Central",
            22.5, "Multi-sensor", 256, "Registro y Alerta"
        ));
        dispositivos.add(new DispositivoCompleto(
            "DC003", "Robot Riego Autonomo", "RoboFarm", 95.0, "Parcela C",
            65.0, "Humedad", 128, "Riego Selectivo"
        ));
        dispositivos.add(new DispositivoCompleto(
            "DC004", "Dron Fumigador Beta", "AgroDrones", 200.0, "Hangar Secundario",
            0, "GPS", 1024, "Fumigacion Precisa"
        ));
    }

    public void agregarDispositivo(Dispositivo dispositivo) {
        dispositivos.add(dispositivo);
    }

    public List<Dispositivo> listarTodos() {
        return new ArrayList<>(dispositivos);
    }

    public Dispositivo buscarPorId(String id) {
        for (Dispositivo d : dispositivos) {
            if (d.getId().equalsIgnoreCase(id)) {
                return d;
            }
        }
        return null;
    }

    public List<Dispositivo> buscarPorNombre(String nombre) {
        List<Dispositivo> resultados = new ArrayList<>();
        for (Dispositivo d : dispositivos) {
            if (d.getNombre().toLowerCase().contains(nombre.toLowerCase())) {
                resultados.add(d);
            }
        }
        return resultados;
    }

    public void ordenarPorConsumo() {
        Collections.sort(dispositivos);
    }

    public String obtenerDetalles(Dispositivo dispositivo) {
        return dispositivo.toString();
    }
}