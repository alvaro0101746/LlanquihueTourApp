package data;
import model.*;

/**
 * Gestor de Servicios que asigna los datos
 */

public class GestorServicios {
    public void mostrarServicios() {

        RutaGastronomica ruta1 = new RutaGastronomica("Ruta de Cervezas Artesanales", 4, 5);
        RutaGastronomica ruta2 = new RutaGastronomica("Sabores del Lago Llanquihue", 5, 6);

        PaseoLacustre paseo1 = new PaseoLacustre("Catamarán", 3, "Recorrido Bahía Llanquihue");
        PaseoLacustre paseo2 = new PaseoLacustre("Velero", 3, "Atardecer en el Lago Llanquihue" );

        ExcursionCultural excursion1 = new ExcursionCultural("Historia de la Colonización Alemana", 2, "Museo Colonial Alemán" );
        ExcursionCultural excursion2 = new ExcursionCultural("Patrimonio Arquitectónico de Puerto Varas", 5, "Iglesia del Sagrado Corazón");

        /**
         * Muestra los datos con ToString
         */

        System.out.println(ruta1.toString());
        System.out.println(ruta2.toString());
        System.out.println(paseo1.toString());
        System.out.println(paseo2.toString());
        System.out.println(excursion1.toString());
        System.out.println(excursion2.toString());



    }
}
