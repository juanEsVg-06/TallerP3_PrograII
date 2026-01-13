package abstractas.interfaz;

import abstractas.utilitario.Util;
import abstractas.exceptions.*;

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
            } catch (NumberFormatException e) {
                System.out.println("Entrada invalida. Ingrese un numero");
                continue;
            }

            switch (opc) {
                case 1: {
                    //Ingreso de Empleados
                    try {
                        System.out.print("\nIngrese la cedula del empleado: ");
                        cedula = sc.nextLine();
                        System.out.print("Ingrese el nombre del empleado: ");
                        nombre = sc.nextLine();

                        u.agregarEmpleados(cedula, nombre);
                        System.out.println("Empleado agregado correctamente!");
                    } catch (EmpleadoYaExisteException e) {
                        System.out.println(e.getMessage());
                    }
                } break;

                case 2: {
                    //Token
                    String token;
                    try {
                        System.out.print("\nIngrese la cedula del empleado: ");
                        cedula = sc.nextLine();
                        System.out.print("Ingrese el nivel de seguridad: ");
                        nivelSeguridad = Integer.parseInt(sc.nextLine());
                        System.out.print("Ingrese el Token: ");
                        token = sc.nextLine();

                        u.agregarMetodoAuthToken(cedula, nivelSeguridad, token);
                        System.out.println("Token agregado correctamente!");
                    } catch (NumberFormatException e) {
                        System.out.println("Entrada invalida. Ingrese un numero para el nivel de seguridad");
                    } catch (EmpleadoNoExisteException e) {
                        System.out.println(e.getMessage());
                    }
                } break;

                case 3: {
                    //Reconocimiento Facial
                    String patronRostro;
                    try {
                        System.out.print("\nIngrese la cedula del empleado: ");
                        cedula = sc.nextLine();
                        System.out.print("Ingrese el nivel de seguridad: ");
                        nivelSeguridad = Integer.parseInt(sc.nextLine());
                        System.out.print("Ingrese el Patron Facial: ");
                        patronRostro = sc.nextLine();

                        u.agregarMetodoAuthFacial(cedula, nivelSeguridad, patronRostro);
                        System.out.println("Registro facial agregado correctamente!");
                    } catch (NumberFormatException e) {
                        System.out.println("Entrada invalida. Ingrese un numero para el nivel de seguridad");
                    } catch (EmpleadoNoExisteException | LimiteRostroException e) {
                        System.out.println(e.getMessage());
                    }
                } break;

                case 4: {
                    //Huella Digital
                    String patronHuella;
                    try {
                        System.out.print("\nIngrese la cedula del empleado: ");
                        cedula = sc.nextLine();
                        System.out.print("Ingrese el nivel de seguridad: ");
                        nivelSeguridad = Integer.parseInt(sc.nextLine());
                        System.out.print("Ingrese el Patron de Huella: ");
                        patronHuella = sc.nextLine();

                        u.agregarMetodoAuthHuella(cedula, nivelSeguridad, patronHuella);
                        System.out.println("Huella agregada correctamente!");
                    } catch (NumberFormatException e) {
                        System.out.println("Entrada invalida. Ingrese un numero para el nivel de seguridad");
                    } catch (EmpleadoNoExisteException e) {
                        System.out.println(e.getMessage());
                    }
                } break;

                case 5: {
                    System.out.println(u.getEmpleados());
                } break;

                case 6: {
                    //Busqueda de Empleados
                    System.out.print("\nIngrese la cedula del empleado: ");
                    cedula = sc.nextLine();

                    int p = u.buscarEmpleado(cedula);
                    if (p != -1) {
                        System.out.println(u.getEmpleados().get(p));
                    } else {
                        System.out.println("Empleado NO existe: " + cedula);
                    }
                } break;

                case 7: {
                    //Total - Metodos Auth Empleados
                    try {
                        System.out.print("\nIngrese la cedula del empleado: ");
                        cedula = sc.nextLine();
                        System.out.println(u.cantidadAuthTotal(cedula));
                    } catch (EmpleadoNoExisteException e) {
                        System.out.println(e.getMessage());
                    }
                } break;

                case 8: {
                    //Total - Metodos Token Empleados
                    try {
                        System.out.print("\nIngrese la cedula del empleado: ");
                        cedula = sc.nextLine();
                        System.out.println(u.cantidadAuthToken(cedula));
                    } catch (EmpleadoNoExisteException e) {
                        System.out.println(e.getMessage());
                    }
                } break;

                case 9: {
                    //Total - Metodos Reco. Facial Empleados
                    try {
                        System.out.print("\nIngrese la cedula del empleado: ");
                        cedula = sc.nextLine();
                        System.out.println(u.cantidadAuthRostro(cedula));
                    } catch (EmpleadoNoExisteException e) {
                        System.out.println(e.getMessage());
                    }
                } break;

                case 10: {
                    //Total - Metodos Huella Empleados
                    try {
                        System.out.print("\nIngrese la cedula del empleado: ");
                        cedula = sc.nextLine();
                        System.out.println(u.cantidadAuthHuella(cedula));
                    } catch (EmpleadoNoExisteException e) {
                        System.out.println(e.getMessage());
                    }
                } break;

                case 11: {
                    //Mayor Seguridad
                    try {
                        System.out.print("\nIngrese la cedula del empleado: ");
                        cedula = sc.nextLine();
                        System.out.print("Ingrese el nivel de seguridad: ");
                        nivelSeguridad = Integer.parseInt(sc.nextLine());

                        System.out.println(u.authMayorSeguridad(cedula, nivelSeguridad));
                    } catch (NumberFormatException e) {
                        System.out.println("Entrada invalida. Ingrese un numero para el nivel de seguridad");
                    } catch (EmpleadoNoExisteException e) {
                        System.out.println(e.getMessage());
                    }
                } break;

                case 12: {
                    //Autenticar Empleado
                    String dato;
                    try {
                        System.out.print("Ingrese el tipo de autenticacion: ");
                        tipo = sc.nextLine();
                        System.out.print("Ingrese el dato: ");
                        dato = sc.nextLine();
                        System.out.print("\nIngrese la cedula del empleado: ");
                        cedula = sc.nextLine();

                        System.out.println(u.authStr(tipo, dato, cedula));
                    } catch (EmpleadoNoExisteException e) {
                        System.out.println(e.getMessage());
                    }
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
