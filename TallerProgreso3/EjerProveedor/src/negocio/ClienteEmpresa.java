package negocio;

import excepciones.ContratosNoActivosException;
import excepciones.DatoInvalidoException;
import excepciones.ProveedorDuplicadoException;
import excepciones.TipoNoEncontradoException;

import java.util.ArrayList;
import java.util.List;

public class ClienteEmpresa {
    private String nombre;
    private List<Proveedor> prContratados;

    public ClienteEmpresa(String nombre) {
        this.nombre = nombre;
        prContratados = new ArrayList<>();
    }

    @Override
    public String toString(){
        return "Nombre: " + nombre;
    }
    public String getNombre() {
        return nombre;
    }

    public void contratarProveedor(Proveedor p){
        if (p == null) {
            throw new DatoInvalidoException("Proveedor NULO");
        }
        if (prContratados.contains(p)) {
            throw new ProveedorDuplicadoException("Proveedor: " + p + " ESTA Duplicado!");
        }
        prContratados.add(p);
    }

    public List<Proveedor> contratoProveedorTipo(int tipo){
       List<Proveedor> ptipo = new ArrayList<>();
        if ((tipo != 1 && tipo != 2 && tipo != 3)){
            throw new DatoInvalidoException("Dato/s incorrectamente ingresado/s: " + tipo);
        }
        for (Proveedor p : prContratados){
            switch (tipo){
                case 1: {
                    if (p instanceof ProveedorSaaS){
                        ptipo.add(p);
                    }
                } break;
                case 2: {
                    if (p instanceof ProveedorCloud) {
                        ptipo.add(p);
                    }
                } break;
                case 3: {
                    if (p instanceof ProveedorPasarelasPago) {
                        ptipo.add(p);
                    }
                } break;
            }
        }
       if (ptipo.isEmpty()){
           throw new TipoNoEncontradoException("Tipo: " + tipo + " NO Encontrado");
       }
        return ptipo;
    }

    public List<Contrato> contratosActivos() {
        List<Contrato> actv = new ArrayList<>();
        for (Proveedor p : prContratados) {
            for (Contrato c : p.getContratos()){
                if (c.contratoActivo()){
                    actv.add(c);
                }
            }
        }
        if (actv.isEmpty()) {
            throw new ContratosNoActivosException("Msg");
        }
        return actv;
    }
}
