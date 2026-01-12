package interfaz;

import excepciones.*;
import negocio.*;
import util.Util;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Util u = new Util();
        Menu m = new Menu();
        Scanner sc = new Scanner(System.in);
        int opc;

        while (true) {
            try {
                m.menu();
                opc = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Entrada invalida. Ingrese un numero");
                continue;
            }
            if (opc == 0) {
                System.out.println("Saliendo del programa...");
                break;
            }

            switch (opc){
                case 1: {
                    String nombre;
                    String pais;
                    int tipo;
                    System.out.println("\nOPC 1 - Seleccionada!");

                    try {
                        System.out.println("    Seleccione un Proveedor");
                        m.seleccionTipoProveedor();

                        System.out.print("Ingrese el Tipo de Proveedor: ");
                        tipo = Integer.parseInt(sc.nextLine());
                        System.out.print("Ingrese el Nombre del Proveedor: ");
                        nombre  = sc.nextLine();
                        System.out.print("Ingrese el Pais del Proveedor: ");
                        pais = sc.nextLine();
                        u.crearProveedor(tipo, nombre, pais);
                        System.out.println("Proveedor creado correctamente!");
                    } catch (NumberFormatException e){
                        System.out.println("Entrada invalida. Tipo debe ser numerico");
                    } catch (DatoInvalidoException | ProveedorDuplicadoException e){
                        System.out.println(e.getMessage());
                    }
                } break;

                case 2: {
                    String nombre;
                    System.out.println("\nOPC 2 - Seleccionada!");
                    try {
                        System.out.print("Ingrese el nombre del Cliente: ");
                        nombre = sc.nextLine();

                        u.crearCliente(nombre);
                        System.out.println("Cliente creado correctamente!");
                    } catch (DatoInvalidoException | ClienteDuplicadoException e){
                        System.out.println(e.getMessage());
                    }
                } break;

                case 3: {
                    int numCliente;
                    int numProveedor;
                    System.out.println("\nOPC 3 - Seleccionada!");

                    if (u.getClientes().isEmpty()) {
                        System.out.println("No existen clientes registrados");
                        break;
                    }
                    if (u.getProveedores().isEmpty()) {
                        System.out.println("No existen proveedores registrados");
                        break;
                    }

                    try {
                        System.out.println(u.listarClientes());
                        System.out.print("Ingrese el numero de Cliente: ");
                        numCliente = Integer.parseInt(sc.nextLine());

                        System.out.println(u.listarProveedores());
                        System.out.print("Ingrese el numero de Proveedor a contratar: ");
                        numProveedor = Integer.parseInt(sc.nextLine());

                        ClienteEmpresa c = u.getClientePorIndice(numCliente);
                        Proveedor p = u.getProveedorPorIndice(numProveedor);

                        c.contratarProveedor(p);
                        System.out.println("Proveedor contratado correctamente!");
                    } catch (NumberFormatException e){
                        System.out.println("Entrada invalida. Ingrese un numero");
                    } catch (DatoInvalidoException | ProveedorDuplicadoException e){
                        System.out.println(e.getMessage());
                    }
                } break;

                case 4: {
                    System.out.println("\nOPC 4 - Seleccionada!");
                    int numProveedor;
                    double costo;
                    int duracionMes;

                    if (u.getProveedores().isEmpty()) {
                        System.out.println("No existen proveedores registrados");
                        break;
                    }

                    try {
                        System.out.println(u.listarProveedores());
                        System.out.print("Ingrese el numero de Proveedor a crear Contrato: ");
                        numProveedor = Integer.parseInt(sc.nextLine());
                        System.out.print("Ingrese el costo del Contrato: ");
                        costo = Double.parseDouble(sc.nextLine());
                        System.out.print("Ingrese el tiempo de duracion del Contrato (MESES): ");
                        duracionMes = Integer.parseInt(sc.nextLine());

                        Proveedor p = u.getProveedorPorIndice(numProveedor);

                        p.agregarContrato(costo, duracionMes);
                        System.out.println("Contrato creado correctamente!");
                    } catch (NumberFormatException e){
                        System.out.println("Entrada invalida. Ingrese valores numericos (indice/costo/duracion)");
                    } catch (DatoInvalidoException e){
                        System.out.println(e.getMessage());
                    }
                } break;

                case 5: {
                    int numCliente;
                    int tipo;
                    int indice = 1;
                    System.out.println("\nOPC 5 - Seleccionada!");
                    StringBuilder sb = new StringBuilder();

                    if (u.getClientes().isEmpty()) {
                        System.out.println("No existen clientes registrados");
                        break;
                    }

                    try {
                        System.out.println(u.listarClientes());
                        System.out.print("Ingrese el numero de Cliente: ");
                        numCliente = Integer.parseInt(sc.nextLine());

                        m.seleccionTipoProveedor();
                        System.out.print("Ingrese el tipo de Proveedor: ");
                        tipo = Integer.parseInt(sc.nextLine());

                        ClienteEmpresa c = u.getClientePorIndice(numCliente);
                        List<Proveedor> p = c.contratoProveedorTipo(tipo);

                        for (Proveedor v: p){
                            sb.append(indice).append(". ").append(v).append("\n");
                            indice++;
                        }
                        System.out.println(sb.toString());
                    } catch (NumberFormatException e){
                        System.out.println("Entrada invalida. Ingrese un numero");
                    } catch (DatoInvalidoException | TipoNoEncontradoException e){
                        System.out.println(e.getMessage());
                    }
                } break;

                case 6: {
                    System.out.println("\nOPC 6 - Seleccionada!");
                    System.out.println("Contratos Activos del Sistema");
                    try {
                        System.out.println(u.listarContratosActivos());
                    } catch (DatoInvalidoException | ContratosNoActivosException e){
                        System.out.println(e.getMessage());
                    }
                } break;

                default: {
                    System.out.println("Opcion Invalida. Intente nuevamente");
                }
            }
        }
    }
}
