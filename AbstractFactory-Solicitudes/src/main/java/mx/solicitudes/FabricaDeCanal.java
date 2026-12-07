package mx.solicitudes;

/**
 * FÁBRICA ABSTRACTA. Declara cómo crear la familia completa de objetos de un canal de atención
 * (Formulario y Comprobante) garantizando que sean compatibles entre sí.
 */
public interface FabricaDeCanal {
    /** Crea el formulario correspondiente al canal. */
    Formulario crearFormulario();

    /** Crea el comprobante correspondiente al canal. */
    Comprobante crearComprobante();
}
