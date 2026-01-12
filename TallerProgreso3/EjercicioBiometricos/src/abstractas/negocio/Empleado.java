package abstractas.negocio;

import java.util.ArrayList;
import java.util.List;

public class Empleado {
    private String cedula;
    private String nombre;
    private List<MetodoAutenticacion> autenticaciones;


    //No recibe la lista como parametro
    public Empleado(String cedula, String nombre) {
        this.cedula = cedula;
        this.nombre = nombre;
        //Se crea la lista dentro del constructor, con new existe
        autenticaciones = new ArrayList<>();
    }

    public String getCedula() {
        return cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public List<MetodoAutenticacion> getAutenticaciones() {
        return autenticaciones;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    //Minimo un metodo agregar y visualizar lo guardado en la lista
    public void adicionarAuth(MetodoAutenticacion m){  //Recibe el parametro de la clase abstracta
        autenticaciones.add(m);
    }

    //Gestor de Contrasenias... cuantos metodos tengo guardados o cuantos tengo por tipo
    //Sistema 1 solo metodo para Facial, varios posibles para huellas

    public int cantidadRegistroHuella(){
        int cont = 0;
        for (MetodoAutenticacion m: autenticaciones){
            //Casting solo para acceder a metodo especifico de otra subclase
            if(m instanceof HuellaDigital){
                cont++;
            }
        }
        return cont;
    }
    public int cantidadRegistroRostro(){
        int cont = 0;
        for (MetodoAutenticacion m: autenticaciones){
            if(m instanceof ReconocimientoFacial){
                cont++;
            }
        }
        return cont;
    }
    public int cantidadRegistroToken(){
        int cont = 0;
        for (MetodoAutenticacion m: autenticaciones){
            if(m instanceof TokenSeguridad){
                cont++;
            }
        }
        return cont;
    }

    //Metodos en Empleado (para su autenticacion)
    //Esta clase, tiene esos metodos

    public boolean autenticar(String dato, String tipo){
        for (MetodoAutenticacion m: autenticaciones){
            if (m.getTipo().equalsIgnoreCase(tipo)){
                if(m.autenticar(dato)){
                    //Fue posible la autenticacion
                    return true;
                }
            }
        }
        //NO fue posible la autenticacion
        return false;
    }

    //Puedo tener varios metodos de autenticacion que superen un umbral
    //Dependiendo de como trabaje, retorno String (solo nombre) o Lista de metodos (Main... trabajaria)
    //Por seguridad, evito enviar objetos... sino afecta a mi informacion (No puedo mandar como referencia)

    public String seguridadMayorUmbral(int valor){
        StringBuilder sb = new StringBuilder();
        for (MetodoAutenticacion m: autenticaciones){
            if (m.getNivelSeguridad() >= valor){
                sb.append(m.getTipo());
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    @Override
    public String toString(){
        return "\n" + "Cedula: " + cedula + "\n" +
                "Nombre: " + nombre + "\n" +
                "Metodos de Autencicacion: " + "\n" + autenticaciones;
    }

}
