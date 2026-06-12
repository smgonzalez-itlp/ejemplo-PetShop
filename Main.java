import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Veterinaria vet = new Veterinaria("PetShop Manager");
        int opcion;

        System.out.println("╔══════════════════════════════════╗");
        System.out.println("║     🐾  PETSHOP MANAGER  🐾     ║");
        System.out.println("║   Sistema de Gestión Veterinaria ║");
        System.out.println("╚══════════════════════════════════╝");

        do {
            System.out.println("\n──────────── MENÚ PRINCIPAL ────────────");
            System.out.println("  1. Registrar nueva mascota");
            System.out.println("  2. Listar todas las mascotas");
            System.out.println("  3. Buscar mascota por nombre");
            System.out.println("  4. Ver alertas de peso");
            System.out.println("  5. Calcular ingreso estimado por vacunación");
            System.out.println("  0. Salir");
            System.out.println("─────────────────────────────────────────");
            System.out.print("  Opción: ");

            // ── try-catch: evita que el programa explote con letras ──
            try {
                opcion = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("⚠  Error: ingresá un número del 0 al 5.");
                opcion = -1;
                continue;
            }

            switch (opcion) {

                case 1: // ─── Registrar mascota ─────────────────────────
                    String nombre = "";
                    while (nombre.isEmpty()) {
                        System.out.print("  Nombre de la mascota: ");
                        nombre = sc.nextLine().trim();
                        if (nombre.isEmpty())
                            System.out.println("  ⚠ El nombre no puede estar vacío.");
                    }

                    System.out.print("  Especie (Perro/Gato/Conejo/otro): ");
                    String especie = sc.nextLine().trim();
                    if (especie.isEmpty()) especie = "Otro";

                    String duenio = "";
                    while (duenio.isEmpty()) {
                        System.out.print("  Nombre del dueño: ");
                        duenio = sc.nextLine().trim();
                        if (duenio.isEmpty())
                            System.out.println("  ⚠ El nombre del dueño no puede estar vacío.");
                    }

                    int edad = -1;
                    while (edad < 0) {
                        try {
                            System.out.print("  Edad (años): ");
                            edad = Integer.parseInt(sc.nextLine().trim());
                            if (edad < 0) System.out.println("  ⚠ La edad no puede ser negativa.");
                        } catch (NumberFormatException e) {
                            System.out.println("  ⚠ Ingresá un número entero para la edad.");
                        }
                    }

                    double peso = -1;
                    while (peso < 0) {
                        try {
                            System.out.print("  Peso en kg: ");
                            peso = Double.parseDouble(sc.nextLine().trim().replace(",", "."));
                            if (peso < 0) System.out.println("  ⚠ El peso no puede ser negativo.");
                        } catch (NumberFormatException e) {
                            System.out.println("  ⚠ Ingresá un número para el peso (ej: 4.5).");
                        }
                    }

                    vet.registrarMascota(new Mascota(nombre, especie, duenio, edad, peso));
                    break;

                case 2: // ─── Listar ────────────────────────────────────
                    vet.listarMascotas();
                    break;

                case 3: // ─── Buscar ────────────────────────────────────
                    System.out.print("  Nombre a buscar: ");
                    String buscar = sc.nextLine().trim();
                    Mascota encontrada = vet.buscarPorNombre(buscar);
                    if (encontrada != null) {
                        System.out.println("\n  Encontrada: " + encontrada);
                        System.out.printf("  Costo vacuna estimado: $%.2f%n", encontrada.calcularCostoVacuna());
                    } else {
                        System.out.println("  No se encontró ninguna mascota con ese nombre.");
                    }
                    break;

                case 4: // ─── Alertas peso ──────────────────────────────
                    vet.mostrarAlertasPeso();
                    break;

                case 5: // ─── Ingresos ──────────────────────────────────
                    if (vet.getCantidad() == 0) {
                        System.out.println("  No hay mascotas registradas aún.");
                    } else {
                        System.out.printf("%n  Total mascotas: %d%n", vet.getCantidad());
                        System.out.printf("  Ingreso estimado por vacunación: $%.2f%n",
                                vet.calcularIngresoVacunacion());
                    }
                    break;

                case 0: // ─── Salir ────────────────────────────────────
                    System.out.println("\n  ¡Hasta luego! 🐾");
                    break;

                default:
                    System.out.println("  ⚠ Opción no válida. Elegí entre 0 y 5.");
            }

        } while (opcion != 0);

        sc.close();
    }
}