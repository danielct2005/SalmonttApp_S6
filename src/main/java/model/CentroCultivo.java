package model;

/**
 * Subclase que representa un Centro de Cultivo, heredando de UnidadOperativa.
 */
public class CentroCultivo extends UnidadOperativa {
    // Atributo específico
    private double toneladasProduccion;

    /**
     * Constructor para CentroCultivo.
     * @param nombre Nombre del centro de cultivo.
     * @param comuna Comuna de ubicación.
     * @param toneladasProduccion Cantidad de toneladas producidas anualmente.
     */
    public CentroCultivo(String nombre, String comuna, double toneladasProduccion) {
        // Uso de super(...) para llamar al constructor de la superclase
        super(nombre, comuna);
        this.toneladasProduccion = toneladasProduccion;
    }

    public double getToneladasProduccion() {
        return toneladasProduccion;
    }

    /**
     * Sobreescribe el método toString() para incluir la información específica.
     */
    @Override
    public String toString() {
        // Reutiliza el toString() de la superclase y añade el atributo propio
        return super.toString() + " | Tipo: Centro de Cultivo, Producción (toneladas): " + toneladasProduccion;
    }
}