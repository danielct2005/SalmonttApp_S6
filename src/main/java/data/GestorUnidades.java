package data;

import model.CentroCultivo;
import model.PlantaProceso;

/**
 * Clase encargada de crear instancias de prueba para las unidades operativas.
 */
public class GestorUnidades {

    /**
     * Crea y devuelve un array con instancias de prueba de las subclases.
     * @return Un arreglo de tipo Object que contiene las unidades creadas.
     */
    public Object[] crearInstanciasDePrueba() {
        // Crear al menos dos objetos de CentroCultivo
        CentroCultivo cc1 = new CentroCultivo("CC Las Quemas", "Puerto Montt", 1500.5);
        CentroCultivo cc2 = new CentroCultivo("CC Chiloé Norte", "Ancud", 1200.0);

        // Crear al menos dos objetos de PlantaProceso
        PlantaProceso pp1 = new PlantaProceso("PP Puerto Varas", "Puerto Varas", 25000);
        PlantaProceso pp2 = new PlantaProceso("PP Osorno", "Osorno", 18000);

        // Retornar las instancias creadas
        return new Object[] {cc1, cc2, pp1, pp2};
    }
}