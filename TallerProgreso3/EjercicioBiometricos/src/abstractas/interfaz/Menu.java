package abstractas.interfaz;

public class Menu {
    public void menu(){
        System.out.println("\n==== MENU ====");
        System.out.println("1. Agregar - Empleado");
        System.out.println("2. Agregar - Token de Seguridad");
        System.out.println("3. Agregar - Reconocimiento Facial");
        System.out.println("4. Agregar - Huella Digital");
        System.out.println("5. Mostrar - Datos de Empleados");
        System.out.println("6. Buscar Empleado"); //Y mostrar datos
        System.out.println("7. Mostrar - Total Metodos de Autenticacion de Empleados");
        System.out.println("8. Mostrar - Total Metodos Token de Empleados");
        System.out.println("9. Mostrar - Total Metodos Reconocimiento Facial de Empleados");
        System.out.println("10. Mostrar - Total Metodos Huella de Empleados");
        System.out.println("11. Mostrar - Metodos con Mayor Umbral");
        System.out.println("12. Autenticar Empleado");
        System.out.println("13. Salir");
        System.out.print("Ingrese una opcion > ");
    }
}
