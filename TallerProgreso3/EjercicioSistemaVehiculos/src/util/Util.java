package util;

import exceptions.*;
import negocio.Automovil;
import negocio.Motocicleta;
import negocio.Propietario;
import negocio.Vehiculo;

import java.util.ArrayList;
import java.util.List;

//Creacion de listas necesarias para la aplicacion
public class Util {
    private List<Propietario> propietarios;
    private List<Vehiculo> vehiculos;

    //NO tiene constructor por parametros, es por defecto (inicializa las listas)
    public Util (){
        propietarios = new ArrayList<>();
        vehiculos = new ArrayList<>();
    }

    //Requerimientos aca - Metodos para guardar datos
    public void agregarPropietario(String cedula, String nombre, String telefono){
        Propietario pr = buscarPropietario(cedula);
        if(pr == null){
            propietarios.add(new Propietario(cedula, nombre, telefono));
        }
        else {
            throw new PropietarioYaExisteException("Propietario YA Existe: " + cedula);
        }
    }

    //Metodo para devolver datos - Busqueda por parametro
    public Propietario buscarPropietario (String cedula){
        for (Propietario p: propietarios) {
            if (p.getCedula().equals(cedula)){
                return p; //Si lo encontro, devuelve el objeto
            }
        }
        return null; //En caso de que no haya encontrado
    }

    //Metodo con manejo de excepcion
    public Propietario buscarPropietarioOThrow (String cedula){
        Propietario p = buscarPropietario(cedula);
        if (p == null){
            throw new PropietarioNoExisteException("No existe el propietario ingresado, revise nuevamente la cedula: " + cedula);
        } else {
            return p;
        }
    }

    public void agregarAuto(String marca, String modelo, int anio, Propietario duenio, String traccion, String tipo){
        if (anio > 0){
            vehiculos.add(new Automovil(marca, modelo, anio, duenio, traccion, tipo));
        } else {
            throw new DatoInvalidoException("Dato incorrectamente ingresado: " + anio);
        }
    }

    public void agregarMoto(String marca, String modelo, int anio, Propietario duenio, double altura, String arranque){
        if (anio > 0 && altura > 0){
            vehiculos.add(new Motocicleta(marca, modelo, anio, duenio, altura, arranque));
        } else {
            throw new DatoInvalidoException("Dato/s incorrectamente ingresado/s: " + anio + " | " + altura);
        }
    }

    public List<Vehiculo> buscarVehiculoMarca(String marca){
        List<Vehiculo> buscar = new ArrayList<>();
        for (Vehiculo v: vehiculos) {
            if (v.getMarca().equalsIgnoreCase(marca)){
                buscar.add(v);
            }
        }
        return buscar; //devuelve la lista
    }

    //metodo q muestra de todos los vehiculos (listas)
    public String listarVehiculos(){
        StringBuilder sb = new StringBuilder();
        for (Vehiculo v : vehiculos) {
            sb.append(v);
            sb.append("\n");
        }
        return sb.toString();
    }

    public String listarNombreAnioArranqueMotoXMarca(String marca){
        StringBuilder sb = new StringBuilder();
        for (Vehiculo v : vehiculos) {
            if (v.getMarca().equalsIgnoreCase(marca)) {
                if (v instanceof Motocicleta) {
                    Motocicleta m = (Motocicleta) v; //For normal - Casting (Cosas que solo estan en una clase se hace Casting)
                    sb.append("Nombre: " + m.getDuenio().getNombre()).append("\n");
                    sb.append("Anio: " + m.getAnio()).append("\n");
                    sb.append("Arranque: " + m.getArranque()).append("\n");
                    sb.append("\n");
                }
            }
        }
        if (sb.isEmpty()){
            throw new DatoInvalidoException("No hay coincidencias de: " + "( " + marca + ")");
        } else {
            return sb.toString(); //sb es un OBJETO
        }
    }

    public String listarAutomoviles(){
        StringBuilder sb = new StringBuilder();
        for (Vehiculo v: vehiculos){
            if (v instanceof Automovil){
                Automovil a = (Automovil) v;
                sb.append(a);
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    public String listaPropietarios(){
        StringBuilder sb = new StringBuilder();
        for (Propietario p : propietarios) {
            sb.append(p.toString());
            sb.append("\n");
        }
        return sb.toString();
    }

    public int matricular(String cedula, String marca, int anio){
        for (Vehiculo v: vehiculos){
            if (v.getMarca().equalsIgnoreCase(marca) && v.getDuenio().getCedula().equals(cedula) && v.getAnio() == anio){
                return v.matricula();
            }
        }
        throw new VehiculoNoExisteException("Vehiculo NO Encontrado para Matriculacion: " + "( " + marca + " | " + anio + " )");
    }
}
