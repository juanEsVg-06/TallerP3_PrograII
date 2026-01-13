package interfaz;

import util.Util;
import exceptions.*;

import java.util.*;

public class MainPersona {
    public static void main(String[] args) {
        Util u = new Util();
        Menu m = new Menu();
        Scanner sc = new Scanner(System.in);

        String cedula;
        String nombre;
        String universidad;
        String carrera;
        String tesis;
        String especialidad;
        int horas;

        int opc = 0;

        do {
            try {
                m.menu();
                opc = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e){
                System.out.println("Entrada invalida. Ingrese un numero");
                continue;
            }

            switch (opc){
                case 1: {
                    //Datos AlumnoPregrado
                    try {
                        System.out.print("\nIngrese su cedula: ");
                        cedula = sc.nextLine();
                        System.out.print("Ingrese su nombre: ");
                        nombre = sc.nextLine();
                        System.out.print("Ingrese su universidad: ");
                        universidad = sc.nextLine();
                        System.out.print("Ingrese su carrera: ");
                        carrera = sc.nextLine();

                        //Adicion a coleccion mediante metodo
                        u.agregarAluPreg(cedula, nombre, universidad, carrera);
                        System.out.println("Alumno Pregrado - Agregado!");
                    } catch (PersonaYaExisteException e){
                        System.out.println(e.getMessage());
                    }
                } break;

                case 2: {
                    //Datos AlumnoMagister
                    try {
                        System.out.print("\nIngrese su cedula: ");
                        cedula = sc.nextLine();
                        System.out.print("Ingrese su nombre: ");
                        nombre = sc.nextLine();
                        System.out.print("Ingrese su universidad: ");
                        universidad = sc.nextLine();
                        System.out.print("Ingrese el titulo de su tesis: ");
                        tesis = sc.nextLine();

                        //Adicion a coleccion mediante metodo
                        u.agregarAluMag(cedula, nombre, universidad, tesis);
                        System.out.println("Alumno Magister - Agregado!");
                    } catch (PersonaYaExisteException e){
                        System.out.println(e.getMessage());
                    }
                } break;

                case 3: {
                    //Datos ProfesorHora
                    try {
                        System.out.print("\nIngrese su cedula: ");
                        cedula = sc.nextLine();
                        System.out.print("Ingrese su nombre: ");
                        nombre = sc.nextLine();
                        System.out.print("Ingrese su especialidad: ");
                        especialidad = sc.nextLine();
                        System.out.print("Ingrese el numero de horas trabajadas: ");
                        horas = Integer.parseInt(sc.nextLine());

                        //Adicion a coleccion mediante metodo
                        u.agregarProfeHrs(cedula, nombre, especialidad, horas);
                        System.out.println("Profesor - Agregado!");
                    } catch (PersonaYaExisteException | DatoInvalidoException e) {
                        System.out.println(e.getMessage());
                    } catch (NumberFormatException e){
                        System.out.println("Entrada invalida. Horas debe ser numerico");
                    }
                } break;

                case 4: {
                    System.out.println(u.listarAluPreg());
                } break;

                case 5: {
                    System.out.println(u.listarAluMag());
                } break;

                case 6: {
                    System.out.println(u.listarProfes());
                } break;

                case 7: {
                    System.out.println(u.sueldoProfes());
                } break;

                case 8: {
                    System.out.println("Saliendo del sistema...");
                } break;

                default: {
                    System.out.println("Opcion Invalida - Ingrese Nuevamente");
                }
            }
        } while (opc != 8);
    }
}
