import java.util.ArrayList;

public class Veterinaria {

    private String nombre;
    private ArrayList<Mascota> mascotas;

    public Veterinaria(String nombre) {
        this.nombre = nombre;
        this.mascotas = new ArrayList<>();
    }

    // Registrar una nueva mascota
    public void registrarMascota(Mascota m) {
        mascotas.add(m);
        System.out.println("✔ Mascota \"" + m.getNombre() + "\" registrada con éxito.");
    }

    // Método con return: busca una mascota por nombre (devuelve null si no existe)
    public Mascota buscarPorNombre(String nombre) {
        for (Mascota m : mascotas) {
            if (m.getNombre().equalsIgnoreCase(nombre)) {
                return m;
            }
        }
        return null;
    }

    // Listar todas las mascotas
    public void listarMascotas() {
        if (mascotas.isEmpty()) {
            System.out.println("No hay mascotas registradas.");
            return;
        }
        System.out.println("\n══ MASCOTAS REGISTRADAS ══════════════════════════════════════════");
        for (int i = 0; i < mascotas.size(); i++) {
            System.out.println((i + 1) + ". " + mascotas.get(i));
        }
        System.out.println("══════════════════════════════════════════════════════════════════");
    }

    // Método con return: calcula el ingreso total estimado por vacunación
    public double calcularIngresoVacunacion() {
        double total = 0;
        for (Mascota m : mascotas) {
            total += m.calcularCostoVacuna();
        }
        return total;
    }

    // Mostrar mascotas que necesitan control de peso
    public void mostrarAlertasPeso() {
        System.out.println("\n⚠  MASCOTAS CON ALERTA DE PESO:");
        boolean hayAlertas = false;
        for (Mascota m : mascotas) {
            if (m.necesitaControlPeso()) {
                System.out.println("  → " + m.getNombre() + " (" + m.getEspecie() + ") - " + m.getPeso() + " kg");
                hayAlertas = true;
            }
        }
        if (!hayAlertas) System.out.println("  Ninguna mascota requiere control de peso.");
    }

    public String getNombre() { return nombre; }
    public int getCantidad()  { return mascotas.size(); }
}