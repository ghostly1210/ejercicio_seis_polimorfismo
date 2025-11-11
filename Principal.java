import java.util.List;
import java.util.Scanner;

public class Principal {
    private static SistemaGestion sistema;
    private static Scanner scanner;

    public static void main(String[] args) {
        sistema = new SistemaGestion();
        scanner = new Scanner(System.in);

        System.out.println("========================================================================");
        System.out.println("       SISTEMA DE GESTION AGRO-TECNOLOGICA - COOPERATIVA");
        System.out.println("========================================================================");
        System.out.println();

        boolean continuar = true;
        while (continuar) {
            mostrarMenu();
            int opcion = leerOpcion();

            switch (opcion) {
                case 1:
                    listarTodosDispositivos();
                    break;
                case 2:
                    buscarDispositivoPorId();
                    break;
                case 3:
                    buscarDispositivoPorNombre();
                    break;
                case 4:
                    ordenarPorConsumo();
                    break;
                case 5:
                    continuar = false;
                    System.out.println("\n¡Gracias por usar el sistema! Hasta pronto.");
                    break;
                default:
                    System.out.println("\n[!] Opcion no valida. Intente nuevamente.\n");
            }

            if (continuar && opcion >= 1 && opcion <= 4) {
                pausar();
            }
        }

        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println("========================================================================");
        System.out.println("                            MENU PRINCIPAL");
        System.out.println("========================================================================");
        System.out.println("  1. Listar todos los dispositivos");
        System.out.println("  2. Buscar dispositivo por ID");
        System.out.println("  3. Buscar dispositivo por nombre");
        System.out.println("  4. Ordenar catalogo por consumo electrico");
        System.out.println("  5. Salir");
        System.out.println("========================================================================");
        System.out.print("Seleccione una opcion: ");
    }

    private static int leerOpcion() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void listarTodosDispositivos() {
        System.out.println("\n========================================================================");
        System.out.println("                      CATALOGO DE DISPOSITIVOS");
        System.out.println("========================================================================\n");

        List<Dispositivo> dispositivos = sistema.listarTodos();
        
        for (int i = 0; i < dispositivos.size(); i++) {
            System.out.println((i + 1) + ". " + dispositivos.get(i).toString());
            System.out.println();
        }

        System.out.println("========================================================================");
        System.out.println("Total de dispositivos: " + dispositivos.size());
        System.out.println("========================================================================\n");
    }

    private static void buscarDispositivoPorId() {
        System.out.println("\n========================================================================");
        System.out.println("                    BUSCAR DISPOSITIVO POR ID");
        System.out.println("========================================================================");
        System.out.print("Ingrese el ID del dispositivo (ej: SM001, SA001, DC001): ");
        String id = scanner.nextLine();

        Dispositivo encontrado = sistema.buscarPorId(id);

        System.out.println();
        if (encontrado != null) {
            System.out.println("========================================================================");
            System.out.println("                      DISPOSITIVO ENCONTRADO");
            System.out.println("========================================================================\n");
            System.out.println(encontrado.toString());
            System.out.println("\n========================================================================\n");
        } else {
            System.out.println("[!] No se encontro ningun dispositivo con el ID: " + id + "\n");
        }
    }

    private static void buscarDispositivoPorNombre() {
        System.out.println("\n========================================================================");
        System.out.println("                  BUSCAR DISPOSITIVO POR NOMBRE");
        System.out.println("========================================================================");
        System.out.print("Ingrese el nombre o parte del nombre del dispositivo: ");
        String nombre = scanner.nextLine();

        List<Dispositivo> encontrados = sistema.buscarPorNombre(nombre);

        System.out.println();
        if (!encontrados.isEmpty()) {
            System.out.println("========================================================================");
            System.out.println("               DISPOSITIVOS ENCONTRADOS: " + encontrados.size());
            System.out.println("========================================================================\n");
            
            for (int i = 0; i < encontrados.size(); i++) {
                System.out.println((i + 1) + ". " + encontrados.get(i).toString());
                System.out.println();
            }
            System.out.println("========================================================================\n");
        } else {
            System.out.println("[!] No se encontraron dispositivos con el nombre: " + nombre + "\n");
        }
    }

    private static void ordenarPorConsumo() {
        System.out.println("\n========================================================================");
        System.out.println("           ORDENANDO CATALOGO POR CONSUMO ELECTRICO...");
        System.out.println("========================================================================\n");

        sistema.ordenarPorConsumo();

        System.out.println("========================================================================");
        System.out.println("          DISPOSITIVOS ORDENADOS POR CONSUMO ELECTRICO");
        System.out.println("                    (De menor a mayor)");
        System.out.println("========================================================================\n");

        List<Dispositivo> dispositivos = sistema.listarTodos();
        
        for (int i = 0; i < dispositivos.size(); i++) {
            System.out.println((i + 1) + ". " + dispositivos.get(i).toString());
            System.out.println();
        }

        System.out.println("========================================================================");
        System.out.println("[✓] Catalogo ordenado exitosamente");
        System.out.println("========================================================================\n");
    }

    private static void pausar() {
        System.out.print("Presione ENTER para continuar...");
        scanner.nextLine();
        System.out.println();
    }
}