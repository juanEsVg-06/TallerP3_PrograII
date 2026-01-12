    package interfaz;

    public class Menu {
        public void menu(){
            System.out.println("\n******* MENU *******");
            System.out.println("1. Crear Proveedores");
            System.out.println("2. Crear Cliente para Empresa");
            System.out.println("3. Contratar proveedor (asociar a cliente)");
            System.out.println("4. Registrar contrato a proveedor");
            System.out.println("5. Verificacion por Tipo");
            System.out.println("6. Listar Contratos Activos");
            System.out.println("0. Salir del programa");
            System.out.print("Ingrese una opcion > ");
        }

        public void seleccionTipoProveedor(){
            System.out.println("    1. Proveedor SaaS");
            System.out.println("    2. Proveedor Cloud");
            System.out.println("    3. Proveedor de Servicios (Pago Digital)");
        }
    }
