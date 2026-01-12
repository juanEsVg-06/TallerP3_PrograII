package negocio;

import excepciones.DatoInvalidoException;

import java.util.ArrayList;
import java.util.List;

public abstract class Proveedor {
    private String nombre;
    private String pais;
    private List<Contrato> contratos;

    public Proveedor(String nombre, String pais) {
        this.nombre = nombre;
        this.pais = pais;
        contratos = new ArrayList<>();
    }

    public List<Contrato> getContratos(){
        return contratos;
    }
    public String getNombre() {
        return nombre;
    }
    public String getPais() {
        return pais;
    }

    public void agregarContrato(double costo, int duracionMes){
        if (costo <= 0 || duracionMes <= 0) {
            throw new DatoInvalidoException("Dato/s incorrectamente ingresado/s: " + costo + " | " + duracionMes);
        } else {
            contratos.add(new Contrato(costo, duracionMes));
        }
    }

    @Override
    public String toString(){
        return tipoProveedor() + " | " + nombre + " | " + pais;
    }
    public abstract String tipoProveedor ();
}
