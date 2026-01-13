package abstractas.utilitario;

import abstractas.negocio.*;
import abstractas.exceptions.*;

import java.util.ArrayList;
import java.util.List;

public class Util {
    private List<Empleado> empleados;

    public Util(){ //Sin parametros, inicializa la lista
        empleados = new ArrayList<>();
    }

    public List<Empleado> getEmpleados() {
        return empleados;
    }

    public void agregarEmpleados (String cedula, String nombre){ //Evito errores al mandar datos
        //Saber si existe o no
        int indice = buscarEmpleado(cedula);
        if (indice == -1){
            empleados.add(new Empleado(cedula, nombre));
        } else {
            throw new EmpleadoYaExisteException("Empleado YA existe: " + cedula); //Lanzo el mensaje de Exception
        }
    }

    public int buscarEmpleado (String cedula){  //Me va a devolver el indice, en otros... devuelve el objeto
        for (int i = 0; i < empleados.size(); i++){
            if(empleados.get(i).getCedula().equals(cedula)){
                return i; //Me devuelve el indice
            }
        }
        return -1;
    }

    //Todos requerimientos funcionales en Util - Un metodo para cada metodo de auth
    public void agregarMetodoAuthHuella(String cedula, int nivelSeguridad, String patronHuella){
        int indice = buscarEmpleado(cedula);
        if (indice != -1){ //Adiciono a uno que exista, -1 es la bandera de que no existe

            /*Saco el indice (existe en la Lista) y llamo al metodo de adicionar la autenticacion (huella primero) y...
            recibe un objeto de la clase MetodoAutenticacion... aca me creo el objeto del metodo de auth especifico */
            empleados.get(indice).adicionarAuth(new HuellaDigital(nivelSeguridad, patronHuella));
        } else {
            throw new EmpleadoNoExisteException("Empleado NO existe: " + cedula);
        }

    }

    public void agregarMetodoAuthFacial(String cedula, int nivelSeguridad, String patronRostro){
        int indice = buscarEmpleado(cedula);
        if (indice != -1){ //Adiciono a uno que exista, -1 es la bandera de que no existe

            /*Saco el indice (existe en la Lista) y llamo al metodo de adicionar la autenticacion (huella primero) y...
            recibe un objeto de la clase MetodoAutenticacion... aca me creo el objeto del metodo de auth especifico */

            if (empleados.get(indice).cantidadRegistroRostro() == 0){
                empleados.get(indice).adicionarAuth(new ReconocimientoFacial(nivelSeguridad, patronRostro));
                //Saco el objeto y... valido que si es == 0, solo agrega 1, caso contrario no
            } else {
                throw new LimiteRostroException("Solo se permite 1 registro facial por empleado");
            }
        } else {
            throw new EmpleadoNoExisteException("Empleado NO existe: " + cedula);
        }
    }

    public void agregarMetodoAuthToken(String cedula, int nivelSeguridad, String token){
        int indice = buscarEmpleado(cedula);
        if (indice != -1){ //Adiciono a uno que exista, -1 es la bandera de que no existe

            /*Saco el indice (existe en la Lista) y llamo al metodo de adicionar la autenticacion (huella primero) y...
            recibe un objeto de la clase MetodoAutenticacion... aca me creo el objeto del metodo de auth especifico */
            empleados.get(indice).adicionarAuth(new TokenSeguridad(nivelSeguridad, token));
        } else {
            throw new EmpleadoNoExisteException("Empleado NO existe: " + cedula);
        }
    }

    public int cantidadAuthToken (String cedula){
        int indice = buscarEmpleado(cedula);
        if (indice != -1){ //Adiciono a uno que exista, -1 es la bandera de que no existe

            /*Saco el indice (existe en la Lista) y llamo al metodo de adicionar la autenticacion (huella primero) y...
            recibe un objeto de la clase MetodoAutenticacion... aca me creo el objeto del metodo de auth especifico */
            return empleados.get(indice).cantidadRegistroToken();
        } else {
            throw new EmpleadoNoExisteException("Empleado NO existe: " + cedula);
        }
    }

    public int cantidadAuthRostro (String cedula){
        int indice = buscarEmpleado(cedula);
        if (indice != -1){ //Adiciono a uno que exista, -1 es la bandera de que no existe

            /*Saco el indice (existe en la Lista) y llamo al metodo de adicionar la autenticacion (huella primero) y...
            recibe un objeto de la clase MetodoAutenticacion... aca me creo el objeto del metodo de auth especifico */
            return empleados.get(indice).cantidadRegistroRostro();
        } else {
            throw new EmpleadoNoExisteException("Empleado NO existe: " + cedula);
        }
    }

    public int cantidadAuthHuella (String cedula){
        int indice = buscarEmpleado(cedula);
        if (indice != -1){ //Adiciono a uno que exista, -1 es la bandera de que no existe

            /*Saco el indice (existe en la Lista) y llamo al metodo de adicionar la autenticacion (huella primero) y...
            recibe un objeto de la clase MetodoAutenticacion... aca me creo el objeto del metodo de auth especifico */
            return empleados.get(indice).cantidadRegistroHuella();
        } else {
            throw new EmpleadoNoExisteException("Empleado NO existe: " + cedula);
        }
    }

    public String cantidadAuthTotal (String cedula){
        StringBuilder sb = new StringBuilder();
        boolean empleadoEncontrado = false;
        for (Empleado e: empleados){
            if (e.getCedula().equals(cedula)){
                empleadoEncontrado = true;
                if (e.getAutenticaciones().isEmpty()){
                    return "Empleado encontrado - Sin metodos de autenticacion registrados";
                } else {
                    for (MetodoAutenticacion m: e.getAutenticaciones()){
                        sb.append(m);
                        sb.append("\n");
                    }
                }

            }
        }
        if (!empleadoEncontrado){
            throw new EmpleadoNoExisteException("Empleado NO existe: " + cedula);
        }
        return sb.toString();
    }

    //Umbrales... mas de uno
    public String authMayorSeguridad (String cedula, int nivelSeguridad){
        int indice = buscarEmpleado(cedula);
        if (indice != -1){ //Adiciono a uno que exista, -1 es la bandera de que no existe

            /*Saco el indice (existe en la Lista) y llamo al metodo de adicionar la autenticacion (huella primero) y...
            recibe un objeto de la clase MetodoAutenticacion... aca me creo el objeto del metodo de auth especifico */
            return empleados.get(indice).seguridadMayorUmbral(nivelSeguridad);
        } else {
            throw new EmpleadoNoExisteException("Empleado NO existe: " + cedula);
        }
    }

    //Metodo para Autenticar
    public String authStr(String tipo, String dato, String cedula){
        int indice = buscarEmpleado(cedula);
        if (indice != -1) {
            boolean b = empleados.get(indice).autenticar(dato, tipo);
            if (b){
                return ("Auth Permitida");
            } else {
                return ("Auth Denegada");
            }
        } else {
            throw new EmpleadoNoExisteException("Empleado NO existe: " + cedula);
        }
    }


}
