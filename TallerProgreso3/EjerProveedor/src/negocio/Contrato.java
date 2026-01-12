package negocio;

public class Contrato {
    private double costo;
    private int duracionMes;

    public Contrato(double costo, int duracionMes) {
        this.costo = costo;
        this.duracionMes = duracionMes;
    }

    public double getCosto() {
        return costo;
    }
    public int getDuracionMes() {
        return duracionMes;
    }

    @Override
    public String toString(){
        return "Costo: " + costo + " | Duracion: " + duracionMes;
    }

    public boolean contratoActivo(){
        boolean activo = true;
        if (costo > 0 && duracionMes > 0) {
            return true;
        } else {
            return false;
        }
    }
}
