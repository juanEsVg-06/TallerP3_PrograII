package interfaz;

import util.Util;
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
                case 1:{
                    //Datos AlumnoPregrado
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
                } break;

                case 2: {
                    //Datos AlumnoMagister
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
                } break;

                case 3: {
                    //Datos ProfesorHora
                    System.out.print("\nIngrese su cedula: ");
                    cedula = sc.nextLine();
                    System.out.print("Ingrese su nombre: ");
                    nombre = sc.nextLine();
                    System.out.print("Ingrese su especialidad: ");
                    especialidad = sc.nextLine();
                    System.out.print("Ingrese el numero de horas trabajadas: ");

                    try {
                        horas = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e){
                        System.out.println("Entrada invalida. Horas debe ser numerico");
                        break;
                    }

                    //Adicion a coleccion mediante metodo
                    u.agregarProfeHrs(cedula, nombre, especialidad, horas);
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
