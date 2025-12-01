package model;

/**
 * Subclase que representa una Planta de Proceso, heredando de UnidadOperativa.
 */
public class PlantaProceso extends UnidadOperativa {
    // Atributo específico
    private int capacidadProceso; // Capacidad en kg/día, por ejemplo

    /**
     * Constructor para PlantaProceso.
     * @param nombre Nombre de la planta de proceso.
     * @param comuna Comuna de ubicación.
     * @param capacidadProceso Capacidad de proceso de la planta (ej: en kg/día).
     */
    public PlantaProceso(String nombre, String comuna, int capacidadProceso) {
        // Uso de super(...) para llamar al constructor de la superclase
        super(nombre, comuna);
        this.capacidadProceso = capacidadProceso;
    }

    public int getCapacidadProceso() {
        return capacidadProceso;
    }

    /**
     * Sobreescribe el método toString() para incluir la información específica.
     */
    @Override
    public String toString() {
        // Reutiliza el toString() de la superclase y añade el atributo propio
        return super.toString() + " | Tipo: Planta de Proceso, Capacidad de Proceso (kg/día): " + capacidadProceso;
    }
}