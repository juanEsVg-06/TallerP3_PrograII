package interfaz;

import negocio.*;
import util.Util;
import java.util.*;

public class MainSistemaVehiculos {
    public static void main(String[] args) {
        Util u = new Util();
        Menu m = new Menu();
        Scanner sc = new Scanner(System.in);

        //(Vehiculos)
        String marca, modelo;
        int anio;
        //Cedula (Propietarios)
        String cedula;

        int opc = 0;

        do {
            try {
                m.menu();
                opc = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e){
                System.out.println("Entrada invalida. Ingrese un numero");
                continue;
            }
            switch (opc) {
                case 1: {
                    //Propietario
                    String nombre, telefono;

                    System.out.print("\nIngrese cedula: ");
                    cedula = sc.nextLine();
                    System.out.print("Ingrese su nombre: ");
                    nombre = sc.nextLine();
                    System.out.print("Ingrese su telefono: ");
                    telefono = sc.nextLine();

                    u.agregarPropietario(cedula, nombre, telefono); //si ya existe, Util imprime el mensaje
                } break;

                case 2: {
                    //Automovil
                    String traccion;
                    String tipo;

                    System.out.print("\nEscriba la cedula del propietario al que le va a asignar un auto: ");
                    cedula = sc.nextLine();
                    Propietario p = u.buscarPropietarioOThrow(cedula); //si no existe, Util imprime y retorna null

                    if (p == null) {
                        break;
                    }

                    System.out.print("Ingrese marca: ");
                    marca = sc.nextLine();
                    System.out.print("Ingrese modelo: ");
                    modelo = sc.nextLine();
                    System.out.print("Ingrese el anio: ");
                    try {
                        anio = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e){
                        System.out.println("Entrada invalida. Anio debe ser numerico");
                        break;
                    }
                    System.out.print("Ingrese traccion: ");
                    traccion = sc.nextLine();
                    System.out.print("Ingrese tipo: ");
                    tipo = sc.nextLine();

                    u.agregarAuto(marca,modelo,anio,p, traccion, tipo); //si anio invalido, Util imprime el mensaje
                } break;

                case 3: {
                    //Moto
                    double altura;
                    String arranque;

                    System.out.print("\nEscriba la cedula del propietario al que le va a asignar una moto: ");
                    cedula = sc.nextLine();
                    Propietario p = u.buscarPropietarioOThrow(cedula); //si no existe, Util imprime y retorna null

                    if (p == null) {
                        break;
                    }

                    System.out.print("Ingrese marca: ");
                    marca = sc.nextLine();
                    System.out.print("Ingrese modelo: ");
                    modelo = sc.nextLine();
                    System.out.print("Ingrese año: ");
                    try {
                        anio = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e){
                        System.out.println("Entrada invalida. Anio debe ser numerico");
                        break;
                    }
                    System.out.print("Ingrese altura: ");
                    try {
                        altura = Double.parseDouble(sc.nextLine());
                    } catch (NumberFormatException e){
                        System.out.println("Entrada invalida. Altura debe ser numerica");
                        break;
                    }
                    System.out.print("Ingrese arranque: ");
                    arranque = sc.nextLine();

                    u.agregarMoto(marca,modelo,anio,p,altura,arranque); //si datos invalidos, Util imprime el mensaje
                } break;

                case 4:{
                    System.out.print("\nIngrese la marca de vehiculos que quiere buscar: ");
                    marca = sc.nextLine();
                    List<Vehiculo> lista = u.buscarVehiculoMarca(marca);
                    for (Vehiculo v : lista) {
                        System.out.println(v);
                    }
                    if (lista.isEmpty()){
                        System.out.println("No hay coincidencias");
                    }
                } break;

                case 5: {
                    System.out.println(u.listarVehiculos());
                } break;

                case 6: {
                    System.out.println(u.listaPropietarios());
                } break;

                case 7: {
                    System.out.println(u.listarAutomoviles());
                } break;

                case 8: {
                    System.out.print("\nIngrese la marca de moto a buscar: ");
                    marca = sc.nextLine();
                    System.out.println(u.listarNombreAnioArranqueMotoXMarca(marca)); //si no hay coincidencias, Util retorna mensaje
                } break;

                case 9: {
                    System.out.print("Escriba la cedula: ");
                    cedula = sc.nextLine();
                    System.out.print("Marca: ");
                    marca = sc.nextLine();
                    System.out.print("Año: ");
                    try {
                        anio = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e){
                        System.out.println("Entrada invalida. Anio debe ser numerico");
                        break;
                    }

                    int valor = u.matricular(cedula,marca,anio); //si no existe, Util imprime y retorna -1

                    if (valor == -1) {
                        System.out.println("No se pudo matricular.");
                    } else {
                        System.out.println("Valor " + valor + "\nMatriculado");
                    }

                } break;

                case 10: {
                    System.out.println("Saliendo del sistema...");
                } break;

                default: {
                    System.out.println("Opcion Invalida. Ingrese Nuevamente");
                }
            }
        } while (opc != 10);
    }
}
