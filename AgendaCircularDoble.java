import java.util.Scanner;

// ================= CLASE CONTACTO =================
class Contacto {
    String nombre;
    String telefono;
    Contacto sig;
    Contacto ant;

    public Contacto(String nombre, String telefono) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.sig = null;
        this.ant = null;
    }
}

// ================= CLASE PRINCIPAL =================
public class AgendaCircularDoble {

    static Scanner sc = new Scanner(System.in);

    // Cabeza de la lista circular doble
    static Contacto cab = null;

    // ================= UTILIDADES =================

    public static void limpiarPantalla() {
        // Simulación simple de limpiar pantalla
        for (int i = 0; i < 40; i++) {
            System.out.println();
        }
    }

    public static void pausa() {
        System.out.println("\nPresione ENTER para continuar...");
        sc.nextLine();
    }

    public static void dibujarMenuPrincipal() {
        System.out.println("===== AGENDA CIRCULAR DOBLE =====");
        System.out.println("1. Insertar contacto");
        System.out.println("2. Mostrar contactos");
        System.out.println("3. Buscar contacto");
        System.out.println("4. Eliminar contacto (Menu Extendido)");
        System.out.println("5. Salir");
        System.out.print("Seleccione una opcion: ");
    }

    public static void dibujarMenuEliminar() {
        System.out.println("--- OPCIONES DE ELIMINACION ---");
        System.out.println("1. Eliminar por nombre (con opcion de repetir)");
        System.out.println("2. Vaciar agenda completa");
        System.out.println("3. Volver al menu principal");
        System.out.print("Seleccione: ");
    }

    // ================= VALIDACION =================

    public static int leerEnteroConMenu(Runnable dibujarMenu) {
        while (!sc.hasNextInt()) {
            sc.nextLine();

            limpiarPantalla();

            System.out.println("❌ ERROR: Entrada no valida.");
            System.out.println("Presione ENTER para reintentar...");
            sc.nextLine();

            limpiarPantalla();
            dibujarMenu.run();
        }

        int num = sc.nextInt();
        sc.nextLine();

        return num;
    }

    // ================= LOGICA =================

    public static boolean igualesIgnoreCase(String a, String b) {
        return a.equalsIgnoreCase(b);
    }

    public static void insertar(String nombre, String telefono) {

        Contacto nuevo = new Contacto(nombre, telefono);

        // Si la lista está vacía
        if (cab == null) {

            cab = nuevo;
            cab.sig = cab;
            cab.ant = cab;

        } else {

            nuevo.sig = cab;
            nuevo.ant = cab.ant;

            cab.ant.sig = nuevo;
            cab.ant = nuevo;
        }

        System.out.println("✔ Contacto '" + nombre + "' agregado.");
    }

    public static void mostrar() {

        if (cab == null) {
            System.out.println("La agenda esta vacia.");
            return;
        }

        Contacto p = cab;

        System.out.println("\n--- LISTA DE CONTACTOS ---");

        do {

            System.out.println("-> Nombre: " + p.nombre +
                    " | Tel: " + p.telefono);

            p = p.sig;

        } while (p != cab);
    }

    public static void buscar(String nombre) {

        if (cab == null) {
            System.out.println("La agenda esta vacia.");
            return;
        }

        Contacto p = cab;
        boolean encontrado = false;

        do {

            if (igualesIgnoreCase(p.nombre, nombre)) {

                System.out.println("\n✅ CONTACTO ENCONTRADO:");
                System.out.println("Nombre: " + p.nombre);
                System.out.println("Telefono: " + p.telefono);

                encontrado = true;
                break;
            }

            p = p.sig;

        } while (p != cab);

        if (!encontrado) {
            System.out.println("❌ El contacto '" + nombre + "' no existe.");
        }
    }

    public static boolean eliminarUno(String nombre) {

        if (cab == null) {
            return false;
        }

        Contacto p = cab;

        do {

            if (igualesIgnoreCase(p.nombre, nombre)) {

                // Si solo existe un nodo
                if (p.sig == p) {

                    cab = null;

                } else {

                    p.ant.sig = p.sig;
                    p.sig.ant = p.ant;

                    // Si se elimina la cabeza
                    if (p == cab) {
                        cab = p.sig;
                    }
                }

                return true;
            }

            p = p.sig;

        } while (p != cab);

        return false;
    }

    public static void eliminarTodo() {

        if (cab == null) {
            return;
        }

        cab = null;
    }

    // ================= MENU ELIMINAR =================

    public static void menuEliminar() {

        int op;
        String nombre;

        do {

            limpiarPantalla();

            dibujarMenuEliminar();

            op = leerEnteroConMenu(
                    AgendaCircularDoble::dibujarMenuEliminar
            );

            limpiarPantalla();

            switch (op) {

                case 1:

                    char r;

                    do {

                        if (cab == null) {

                            System.out.println("La agenda ya esta vacia.");
                            break;
                        }

                        System.out.print("Ingrese nombre a eliminar: ");
                        nombre = sc.nextLine();

                        if (eliminarUno(nombre)) {
                            System.out.println("✔ Eliminado correctamente.");
                        } else {
                            System.out.println("❌ No se encontro el contacto.");
                        }

                        System.out.print(
                                "\n¿Desea eliminar otro contacto especifico? (s/n): "
                        );

                        r = sc.nextLine().charAt(0);

                    } while (r == 's' || r == 'S');

                    pausa();
                    break;

                case 2:

                    if (cab == null) {

                        System.out.println("La agenda ya esta vacia.");

                    } else {

                        eliminarTodo();

                        System.out.println(
                                "✔ Todos los contactos han sido eliminados."
                        );
                    }

                    pausa();
                    break;

                case 3:
                    break;

                default:
                    System.out.println("Opcion no valida.");
                    pausa();
                    break;
            }

        } while (op != 3);
    }

    // ================= MAIN =================

    public static void main(String[] args) {

        int op;
        String nombre;
        String telefono;

        do {

            limpiarPantalla();

            dibujarMenuPrincipal();

            op = leerEnteroConMenu(
                    AgendaCircularDoble::dibujarMenuPrincipal
            );

            limpiarPantalla();

            switch (op) {

                case 1:

                    char mas;

                    do {

                        System.out.print("Nombre: ");
                        nombre = sc.nextLine();

                        System.out.print("Telefono: ");
                        telefono = sc.nextLine();

                        insertar(nombre, telefono);

                        System.out.print(
                                "\n¿Desea agregar otro? (s/n): "
                        );

                        mas = sc.nextLine().charAt(0);

                    } while (mas == 's' || mas == 'S');

                    pausa();
                    break;

                case 2:

                    mostrar();
                    pausa();
                    break;

                case 3:

                    if (cab == null) {

                        System.out.println("La agenda esta vacia.");

                    } else {

                        char respuesta;

                        do {

                            System.out.print(
                                    "Ingrese el nombre a buscar: "
                            );

                            nombre = sc.nextLine();

                            buscar(nombre);

                            System.out.print(
                                    "\n¿Desea buscar otro contacto? (s/n): "
                            );

                            respuesta = sc.nextLine().charAt(0);

                            System.out.println();

                        } while (respuesta == 's' || respuesta == 'S');
                    }

                    pausa();
                    break;

                case 4:

                    menuEliminar();
                    break;

                case 5:

                    System.out.println("Saliendo...");
                    break;

                default:

                    System.out.println("Opcion no valida.");
                    pausa();
                    break;
            }

        } while (op != 5);

        eliminarTodo();
    }
}