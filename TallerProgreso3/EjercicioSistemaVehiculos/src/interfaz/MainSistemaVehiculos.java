package interfaz;

import exceptions.DatoInvalidoException;
import exceptions.PropietarioNoExisteException;
import exceptions.PropietarioYaExisteException;
import exceptions.VehiculoNoExisteException;
import negocio.*;
import util.Util;
import exceptions.*;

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

                    try {
                        System.out.print("\nIngrese cedula: ");
                        cedula = sc.nextLine();
                        System.out.print("Ingrese su nombre: ");
                        nombre = sc.nextLine();
                        System.out.print("Ingrese su telefono: ");
                        telefono = sc.nextLine();

                        u.agregarPropietario(cedula, nombre, telefono);
                        System.out.println("Propietario agregado correctamente!");
                    } catch (PropietarioYaExisteException e){
                        System.out.println(e.getMessage());
                    }

                } break;

                case 2: {
                    //Automovil
                    String traccion;
                    String tipo;

                    try {
                        System.out.print("\nEscriba la cedula del propietario al que le va a asignar un auto: ");
                        cedula = sc.nextLine();
                        Propietario p = u.buscarPropietarioOThrow(cedula);

                        System.out.print("Ingrese marca: ");
                        marca = sc.nextLine();
                        System.out.print("Ingrese modelo: ");
                        modelo = sc.nextLine();
                        System.out.print("Ingrese el anio: ");
                        anio = Integer.parseInt(sc.nextLine());
                        System.out.print("Ingrese traccion: ");
                        traccion = sc.nextLine();
                        System.out.print("Ingrese tipo: ");
                        tipo = sc.nextLine();

                        u.agregarAuto(marca, modelo, anio, p, traccion, tipo);
                        System.out.println("Auto agregado correctamente!");
                    } catch (PropietarioNoExisteException | DatoInvalidoException e){
                        System.out.println(e.getMessage());
                    } catch (NumberFormatException e){
                        System.out.println("Entrada invalida. Anio debe ser numerico");
                    }

                } break;

                case 3: {
                    //Moto
                    double altura;
                    String arranque;

                    try {
                        System.out.print("\nEscriba la cedula del propietario al que le va a asignar una moto: ");
                        cedula = sc.nextLine();
                        Propietario p = u.buscarPropietarioOThrow(cedula);

                        System.out.print("Ingrese marca: ");
                        marca = sc.nextLine();
                        System.out.print("Ingrese modelo: ");
                        modelo = sc.nextLine();
                        System.out.print("Ingrese año: ");
                        anio = Integer.parseInt(sc.nextLine());
                        System.out.print("Ingrese altura: ");
                        altura = Double.parseDouble(sc.nextLine());
                        System.out.print("Ingrese arranque: ");
                        arranque = sc.nextLine();

                        u.agregarMoto(marca, modelo, anio, p, altura, arranque);
                        System.out.println("Moto agregada correctamente!");
                    } catch (PropietarioNoExisteException | DatoInvalidoException e){
                        System.out.println(e.getMessage());
                    } catch (NumberFormatException e){
                        System.out.println("Entrada invalida. Anio/altura deben ser numericos");
                    }

                } break;

                case 4: {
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
                    try {
                        System.out.print("\nIngrese la marca de moto a buscar: ");
                        marca = sc.nextLine();
                        System.out.println(u.listarNombreAnioArranqueMotoXMarca(marca));
                    } catch (DatoInvalidoException e){
                        System.out.println(e.getMessage());
                    }
                } break;

                case 9: {
                    try {
                        System.out.print("Escriba la cedula: ");
                        cedula = sc.nextLine();
                        System.out.print("Marca: ");
                        marca = sc.nextLine();
                        System.out.print("Año: ");
                        anio = Integer.parseInt(sc.nextLine());

                        int valor = u.matricular(cedula, marca, anio);
                        System.out.println("Valor " + valor + "\nMatriculado");
                    } catch (VehiculoNoExisteException e){
                        System.out.println(e.getMessage());
                        System.out.println("No se pudo matricular.");
                    } catch (NumberFormatException e){
                        System.out.println("Entrada invalida. Anio debe ser numerico");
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
