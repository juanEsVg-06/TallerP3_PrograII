package util;

import excepciones.ClienteDuplicadoException;
import excepciones.ContratosNoActivosException;
import excepciones.DatoInvalidoException;
import excepciones.ProveedorDuplicadoException;
import negocio.*;

import java.util.ArrayList;
import java.util.List;

public class Util {

    private List<Proveedor> pr;
    private List<ClienteEmpresa> cl;

    public Util() {
        pr = new ArrayList<>();
        cl = new ArrayList<>();
    }

    public List<Proveedor> getProveedores() {
        return pr;
    }
    public List<ClienteEmpresa> getClientes() {
        return cl;
    }

    public Proveedor buscarProveedor(int tipo, String nombre, String pais) {
        if ((tipo != 1 && tipo != 2 && tipo != 3) || (nombre == null || nombre.isEmpty()) || (pais == null || pais.isEmpty())){
            throw new DatoInvalidoException("Datos de Tipo/Nombre/Pais invalidos");
        }
        for (Proveedor p : pr){
            switch (tipo){
                case 1: {
                    if (p instanceof ProveedorSaaS){
                        if (p.getNombre().equalsIgnoreCase(nombre) && p.getPais().equalsIgnoreCase(pais)){
                            return p;
                        }
                    }
                } break;
                case 2: {
                    if (p instanceof ProveedorCloud) {
                        if (p.getNombre().equalsIgnoreCase(nombre) && p.getPais().equalsIgnoreCase(pais)){
                            return p;
                        }
                    }
                } break;
                case 3: {
                    if (p instanceof ProveedorPasarelasPago) {
                        if (p.getNombre().equalsIgnoreCase(nombre) && p.getPais().equalsIgnoreCase(pais)){
                            return p;
                        }
                    }
                } break;
            }
        }
        return null;
    }

    public Proveedor crearProveedor(int tipo, String nombre, String pais) {
        if ((tipo != 1 && tipo != 2 && tipo != 3) || (nombre == null || nombre.isEmpty()) || (pais == null || pais.isEmpty())){
            throw new DatoInvalidoException("Datos de Tipo/Nombre/Pais invalidos");
        }
        Proveedor ex = buscarProveedor(tipo, nombre, pais);
        if (ex != null){
            throw new ProveedorDuplicadoException("Proveedor YA Existente | Tipo: " + tipo + " | " + nombre + " | " + pais);
        }
        Proveedor p = null;
        switch (tipo){
            case 1: {
                p = new ProveedorSaaS(nombre, pais);
            }break;
            case 2: {
                p = new ProveedorCloud(nombre, pais);
            }break;
            case 3: {
                p = new ProveedorPasarelasPago(nombre, pais);
            }break;
            default: {
                throw new DatoInvalidoException("Datos de Tipo invalido");
            }
        }
        pr.add(p);
        return p;
    }

    public ClienteEmpresa buscarCliente(String nombre) {
        for (ClienteEmpresa c : cl){
            if(c.getNombre().equalsIgnoreCase(nombre)){
                return c;
            }
        }
        return null;
    }

    public ClienteEmpresa crearCliente(String nombre) {
        if ((nombre == null) || nombre.isEmpty()) {
            throw new DatoInvalidoException("Nombre invalido");
        }
        if (buscarCliente(nombre) != null) {
            throw new ClienteDuplicadoException("Cliente YA Existente: " + nombre);
        }
        ClienteEmpresa c = new ClienteEmpresa(nombre);
        cl.add(c);
        return c;
    }

    public String listarProveedores(){
        int indice = 1;
        StringBuilder sb = new StringBuilder();
        if (pr.isEmpty()){
            return "No existen proveedores registrados";
        }
        for (Proveedor p: pr){
            sb.append(indice).append(". ").append(p).append("\n");
            indice++;
        }
        return sb.toString();
    }
    public String listarClientes(){
        int indice = 1;
        StringBuilder sb = new StringBuilder();
        if (cl.isEmpty()){
            return "No existen clientes registrados";
        }
        for (ClienteEmpresa c: cl){
            sb.append(indice).append(". ").append(c).append("\n");
            indice++;
        }
        return sb.toString();
    }

    public Proveedor getProveedorPorIndice(int numMenu){
        if (pr.isEmpty()){
            throw new DatoInvalidoException("No existen proveedores registrados");
        }
        if (numMenu < 1 || numMenu > pr.size()){
            throw new DatoInvalidoException("Indice fuera de rango: " + numMenu);
        }
        return pr.get(numMenu - 1);
    }
    public ClienteEmpresa getClientePorIndice(int numMenu){
        if (cl.isEmpty()){
            throw new DatoInvalidoException("No existen clientes registrados");
        }
        if (numMenu < 1 || numMenu > cl.size()){
            throw new DatoInvalidoException("Indice fuera de rango: " + numMenu);
        }
        return cl.get(numMenu - 1);
    }

    public String listarContratosActivos(){
        if (pr.isEmpty()){
            throw new DatoInvalidoException("No existen proveedores registrados");
        }
        int indice = 1;
        boolean encontrado = false;
        StringBuilder sb = new StringBuilder();
        for (Proveedor prov: pr){
            for (Contrato c: prov.getContratos()){
                if (c.contratoActivo()){
                    encontrado = true;
                    sb.append(indice).append(". ").append(prov.toString()).append(" | ").append(c.toString()).append("\n");
                    indice++;
                }
            }
        }
        if (!encontrado){
            throw new ContratosNoActivosException("No existen contratos activos en el sistema");
        }
        return sb.toString();
    }
}
