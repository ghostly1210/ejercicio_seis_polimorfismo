
import java.util.ArrayList;
import java.util.List;

abstract class Dispositivo implements Comparable<Dispositivo> {
    protected String id;
    protected String nombre;
    protected String fabricante;
    protected double consumoElectrico;
    protected String ubicacion;

    public Dispositivo(String id, String nombre, String fabricante, double consumoElectrico, String ubicacion) {
        this.id = id;
        this.nombre = nombre;
        this.fabricante = fabricante;
        this.consumoElectrico = consumoElectrico;
        this.ubicacion = ubicacion;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getFabricante() { return fabricante; }
    public double getConsumoElectrico() { return consumoElectrico; }
    public String getUbicacion() { return ubicacion; }

    public List<String> obtenerHistorial() {
        return new ArrayList<>();
    }

    @Override
    public int compareTo(Dispositivo otro) {
        return Double.compare(this.consumoElectrico, otro.consumoElectrico);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Dispositivo otro = (Dispositivo) obj;
        return id.equals(otro.id);
    }

    @Override
    public abstract String toString();
}