import java.util.Scanner;

/**
 * Clase principal del sistema.
 * Controla el flujo general de la Tienda Online.
 *
 * @author Jonathan Tobon
 * Ingenieria de Software - Estructura de Datos
 */
public class SistemaTiendaOnline {

    // Estructuras principales del sistema
    private static Lista listaGeneral = new Lista();
    private static Cola colaPendientes = new Cola();
    private static Pila historialProcesados = new Pila();

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        int opcion = 0;

        do {

            System.out.println("\n==============================");
            System.out.println("   SISTEMA  DE TIENDA ONLINE");
            System.out.println("-------------------------------");
            System.out.println("1. Registrar pedido");
            System.out.println("2. Ver pedidos registrados");
            System.out.println("3. Ver pedidos pendientes");
            System.out.println("4. Procesar siguiente pedido");
            System.out.println("5. Ver historial procesados");
            System.out.println("6. Buscar pedido por codigo");
            System.out.println("7. Cancelar pedido pendiente");
            System.out.println("8. Deshacer ultimo procesamiento");
            System.out.println("9. Ver cantidad de pedidos");
            System.out.println("10. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine();

            try {

                switch (opcion) {

                    case 1:
                        registrarPedido();
                        break;

                    case 2:
                        listaGeneral.mostrarAdelante();
                        break;

                    case 3:
                        colaPendientes.mostrar();
                        break;

                    case 4:
                        procesarPedido();
                        break;

                    case 5:
                        historialProcesados.mostrar();
                        break;

                    case 6:
                        buscarPedido();
                        break;

                    case 7:
                        cancelarPedido();
                        break;

                    case 8:
                        deshacerProcesamiento();
                        break;

                    case 9:
                        mostrarCantidad();
                        break;

                    case 10:
                        System.out.println("Saliendo del sistema...");
                        break;

                    default:
                        System.out.println("Opcion invalida");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (opcion != 10);
    }

    // Registrar pedido
    public static void registrarPedido() throws Exception {

        System.out.println("\n=== REGISTRO DE PEDIDO ===");

        System.out.print("Codigo del pedido: ");
        String codigo = scanner.nextLine();

        System.out.print("Nombre del cliente: ");
        String cliente = scanner.nextLine();

        System.out.print("Producto: ");
        String producto = scanner.nextLine();

        PedidoOnline pedido =
                new PedidoOnline(codigo, cliente,
                        producto, "Pendiente");

        // Guardar en lista general
        listaGeneral.agregar(pedido);

        // Enviar a cola de pendientes
        colaPendientes.encolar(pedido);

        System.out.println("Pedido registrado correctamente");
    }

    // Procesar pedido
    public static void procesarPedido() throws Exception {

        PedidoOnline procesado =
                (PedidoOnline) colaPendientes.desencolar();

        procesado.setEstado("Procesado");

        historialProcesados.apilar(procesado);

        System.out.println("Pedido procesado:");
        System.out.println(procesado);
    }

    // Buscar pedido por codigo
    public static void buscarPedido() throws Exception {

        System.out.print("Ingrese el codigo del pedido: ");
        String codigo = scanner.nextLine();

        boolean encontrado = false;

        for (int i = 0;
             i < listaGeneral.cuentaElementos();
             i++) {

            PedidoOnline pedido =
                    (PedidoOnline) listaGeneral.buscarDato(i);

            if (pedido.getCodigoPedido()
                    .equalsIgnoreCase(codigo)) {

                System.out.println("Pedido encontrado:");
                System.out.println(pedido);

                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("Pedido no encontrado");
        }
    }

    // Cancelar pedido pendiente
    public static void cancelarPedido() throws Exception {

        System.out.print("Ingrese el codigo del pedido a cancelar: ");
        String codigo = scanner.nextLine();

        Cola colaAuxiliar = new Cola();

        boolean eliminado = false;

        while (!colaPendientes.esVacia()) {

            PedidoOnline pedido =
                    (PedidoOnline) colaPendientes.desencolar();

            if (pedido.getCodigoPedido()
                    .equalsIgnoreCase(codigo)) {

                pedido.setEstado("Cancelado");
                eliminado = true;

            } else {

                colaAuxiliar.encolar(pedido);
            }
        }

        while (!colaAuxiliar.esVacia()) {

            colaPendientes.encolar(
                    colaAuxiliar.desencolar());
        }

        if (eliminado) {
            System.out.println("Pedido cancelado correctamente");
        } else {
            System.out.println("Pedido no encontrado");
        }
    }

    // Deshacer ultimo procesamiento
    public static void deshacerProcesamiento()
            throws Exception {

        PedidoOnline ultimo =
                (PedidoOnline) historialProcesados.desapilar();

        ultimo.setEstado("Pendiente");

        colaPendientes.encolar(ultimo);

        System.out.println("Procesamiento deshecho:");
        System.out.println(ultimo);
    }

    // Mostrar cantidad de elementos
    public static void mostrarCantidad() {

        System.out.println("\n=== CANTIDAD DE ELEMENTOS ===");
        System.out.println("Pedidos registrados: "
                + listaGeneral.cuentaElementos());

        System.out.println("Pedidos pendientes: "
                + colaPendientes.tamanio());

        System.out.println("Historial procesados: "
                + historialProcesados.tamanio());
    }
}