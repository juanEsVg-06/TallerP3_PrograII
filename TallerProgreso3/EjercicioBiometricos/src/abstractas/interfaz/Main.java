package abstractas.interfaz;

import abstractas.utilitario.Util;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Util u = new Util();
        Menu m = new Menu();
        Scanner sc = new Scanner(System.in);

        //Empleado
        String cedula;
        String nombre;
        int nivelSeguridad;

        //MetodoAutenticacion
        String tipo;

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
                    //Ingreso de Empleados
                    System.out.print("\nIngrese la cedula del empleado: ");
                    cedula = sc.nextLine();
                    System.out.print("Ingrese el nombre del empleado: ");
                    nombre = sc.nextLine();

                    u.agregarEmpleados(cedula, nombre); //si ya existe, Util imprime el mensaje
                } break;

                case 2: {
                    //Token
                    String token;

                    System.out.print("\nIngrese la cedula del empleado: ");
                    cedula = sc.nextLine();
                    System.out.print("Ingrese el nivel de seguridad: ");
                    try {
                        nivelSeguridad = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Entrada invalida. Ingrese un numero para el nivel de seguridad");
                        break;
                    }
                    System.out.print("Ingrese el Token: ");
                    token = sc.nextLine();

                    u.agregarMetodoAuthToken(cedula, nivelSeguridad, token); //si no existe, Util imprime el mensaje
                } break;

                case 3: {
                    //Reconocimiento Facial
                    String patronRostro;

                    System.out.print("\nIngrese la cedula del empleado: ");
                    cedula = sc.nextLine();
                    System.out.print("Ingrese el nivel de seguridad: ");
                    try {
                        nivelSeguridad = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Entrada invalida. Ingrese un numero para el nivel de seguridad");
                        break;
                    }
                    System.out.print("Ingrese el Patron Facial: ");
                    patronRostro = sc.nextLine();

                    u.agregarMetodoAuthFacial(cedula, nivelSeguridad, patronRostro); //si no existe o excede limite, Util imprime el mensaje
                } break;

                case 4: {
                    //Huella Digital
                    String patronHuella;

                    System.out.print("\nIngrese la cedula del empleado: ");
                    cedula = sc.nextLine();
                    System.out.print("Ingrese el nivel de seguridad: ");
                    try {
                        nivelSeguridad = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Entrada invalida. Ingrese un numero para el nivel de seguridad");
                        break;
                    }
                    System.out.print("Ingrese el Patron de Huella: ");
                    patronHuella = sc.nextLine();

                    u.agregarMetodoAuthHuella(cedula, nivelSeguridad, patronHuella); //si no existe, Util imprime el mensaje
                } break;

                case 5: {
                    System.out.println(u.getEmpleados());
                } break;

                case 6: {
                    //Busqueda de Empleados
                    System.out.print("\nIngrese la cedula del empleado: ");
                    cedula = sc.nextLine();

                    //Busqueda y Muestra
                    int p = u.buscarEmpleado(cedula);
                    if (p != -1){
                        System.out.println(u.getEmpleados().get(p));
                    } else {
                        System.out.println("Empleado NO existe: " + cedula);
                    }
                } break;

                case 7: {
                    //Total - Metodos Auth Empleados
                    System.out.print("\nIngrese la cedula del empleado: ");
                    cedula = sc.nextLine();
                    System.out.println(u.cantidadAuthTotal(cedula));
                } break;

                case 8: {
                    //Total - Metodos Token Empleados
                    System.out.print("\nIngrese la cedula del empleado: ");
                    cedula = sc.nextLine();
                    System.out.println(u.cantidadAuthToken(cedula));
                } break;

                case 9: {
                    //Total - Metodos Reco. Facial Empleados
                    System.out.print("\nIngrese la cedula del empleado: ");
                    cedula = sc.nextLine();
                    System.out.println(u.cantidadAuthRostro(cedula));
                } break;

                case 10: {
                    //Total - Metodos Huella Empleados
                    System.out.print("\nIngrese la cedula del empleado: ");
                    cedula = sc.nextLine();
                    System.out.println(u.cantidadAuthHuella(cedula));
                } break;

                case 11: {
                    //Mayor Seguridad
                    System.out.print("\nIngrese la cedula del empleado: ");
                    cedula = sc.nextLine();
                    System.out.print("Ingrese el nivel de seguridad: ");
                    try {
                        nivelSeguridad = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Entrada invalida. Ingrese un numero para el nivel de seguridad");
                        break;
                    }

                    System.out.println(u.authMayorSeguridad(cedula, nivelSeguridad));
                } break;

                case 12: {
                    //Autenticar Empleado
                    String dato;

                    System.out.print("Ingrese el tipo de autenticacion: ");
                    tipo = sc.nextLine();
                    System.out.print("Ingrese el dato: ");
                    dato = sc.nextLine();
                    System.out.print("\nIngrese la cedula del empleado: ");
                    cedula = sc.nextLine();

                    System.out.println(u.authStr(tipo, dato, cedula));
                } break;

                case 13: {
                    System.out.println("Saliendo del Programa...");
                } break;

                default: {
                    System.out.println("Opcion Invalida. Ingrese Nuevamente");
                }
            }
        } while (opc != 13);
    }
}