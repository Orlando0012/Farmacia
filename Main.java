package proyecto;

import java.util.*;

public class Main {
    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String PURPLE = "\u001B[35m";
    public static final String CYAN = "\u001B[36m";
    public static final String WHITE = "\u001B[37m";
    
    public static void main(String[] args) {
        CRUDMedicina crud = new CRUDMedicina();
        Scanner sc = new Scanner(System.in);
        int opcion;
        // Dibujo de la farmacia al inicio
         System.out.println(RED +
                 
        " |FARMY\n" +
        " |H   H|\n" +
        " |     |\n" +
        " |__H__|\n" +
        RESET);
     

        do {
            System.out.println("\n" + RED + "===== FARMACIA LARIOS =====" + RESET + "\n");
            System.out.println(GREEN+"1. INGRESE MEDICAMENTO"+RESET);
            System.out.println(GREEN+"2. CONSULTA DE MEDICAMENTO"+RESET);
            System.out.println(GREEN+"3. ACTUALIZAR DATOS"+RESET);
            System.out.println(GREEN+"4. ELIMINAR MEDICAMENTO"+RESET);
            System.out.println(GREEN+"5. CERRAR SISTEMA\n"+RESET);
            System.out.print(BLUE+ "Seleccione la gestion a realizar: \n"+ RESET );
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese Codigo: ");
                    String codigo = sc.nextLine();
                    System.out.print("Ingrese Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Ingrese Cantidad: ");
                    int cantidad = sc.nextInt();
                    System.out.print("Ingrese Precio: ");
                    double precio = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Ingrese Comprador: ");//AGREGAR NUEVO MODULO Y XAMPP
                    String comprador = sc.nextLine();       // AGREGAR TAMBIEN

                    crud.crear(new Medicamento(codigo, nombre, cantidad, precio, comprador));//AGREGAR COMPRADOR
                    break;

                case 2:
                    List<Medicamento> lista = crud.leer();
                    System.out.println("\n--- Lista de Medicamentos ---");
                    for (Medicamento m : lista) {
                        m.mostrarInfo();
                    }
                    break;

                case 3:
                    System.out.print("Ingrese Codigo del medicamento a actualizar: ");
                    String codigoAct = sc.nextLine();
                    System.out.print("Nuevo Nombre: ");
                    String nuevoNombre = sc.nextLine();
                    System.out.print("Nueva Cantidad: ");
                    int nuevaCantidad = sc.nextInt();
                    System.out.print("Nuevo Precio: ");
                    double nuevoPrecio = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Nuevo Comprador: ");//AGREGAR COMPRADOR
                    String nuevoComprador = sc.nextLine();

                    crud.actualizar(codigoAct, new Medicamento(codigoAct, nuevoNombre, nuevaCantidad, nuevoPrecio, nuevoComprador));//AGREGAR COMPRADOR
                    break;

                case 4:
                    System.out.print("Ingrese codigo del medicamento a eliminar: ");
                    String codigoDel = sc.nextLine();
                    crud.eliminar(codigoDel);
                    break;

                case 5:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 5);

        sc.close();
    }
}
