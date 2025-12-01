package model;

/**
 * Superclase abstracta que representa una unidad operativa base de Salmontt.
 */
public class UnidadOperativa {
    // Atributos comunes
    protected String nombre;
    protected String comuna;

    /**
     * Constructor para la clase UnidadOperativa.
     * @param nombre Nombre identificativo de la unidad.
     * @param comuna Comuna donde se ubica la unidad.
     */
    public UnidadOperativa(String nombre, String comuna) {
        this.nombre = nombre;
        this.comuna = comuna;
    }

    // Getters y Setters (se pueden omitir si no son estrictamente necesarios para el ejercicio,
    // pero se incluyen por buena práctica)

    public String getNombre() {
        return nombre;
    }

    public String getComuna() {
        return comuna;
    }

    /**
     * Sobreescribe el método toString() para mostrar la información base.
     */
    @Override
    public String toString() {
        return "Unidad Operativa | Nombre: " + nombre + ", Comuna: " + comuna;
    }
}