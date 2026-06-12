public class Mascota {

    // Atributos privados (Encapsulamiento)
    private String nombre;
    private String especie;  // Perro, Gato, Conejo, etc.
    private String duenio;
    private int edad;         // en años
    private double peso;      // en kg

    // Constructor
    public Mascota(String nombre, String especie, String duenio, int edad, double peso) {
        this.nombre = nombre;
        this.especie = especie;
        this.duenio = duenio;
        this.edad = edad;
        this.peso = peso;
    }

    // Getters y Setters
    public String getNombre()         { return nombre; }
    public String getEspecie()        { return especie; }
    public String getDuenio()         { return duenio; }
    public int getEdad()              { return edad; }
    public double getPeso()           { return peso; }
    public void setEdad(int edad)     { this.edad = edad; }
    public void setPeso(double peso)  { this.peso = peso; }

    // Método con return: calcula el costo de vacunación según especie y edad
    public double calcularCostoVacuna() {
        double base = 2500.0;
        if (especie.equalsIgnoreCase("Perro"))  base = 3500.0;
        if (especie.equalsIgnoreCase("Gato"))   base = 3000.0;
        if (edad > 7) base *= 1.5;  // Recargo por mascota mayor
        return base;
    }

    // Método con return: determina si necesita control de peso
    public boolean necesitaControlPeso() {
        // Umbrales aproximados según especie
        if (especie.equalsIgnoreCase("Perro") && peso > 30) return true;
        if (especie.equalsIgnoreCase("Gato")  && peso > 6)  return true;
        if (peso > 5) return true;  // Para otras especies
        return false;
    }

    @Override
    public String toString() {
        return String.format("%-15s | %-8s | Dueño: %-15s | Edad: %d años | Peso: %.1f kg",
                nombre, especie, duenio, edad, peso);
    }
}