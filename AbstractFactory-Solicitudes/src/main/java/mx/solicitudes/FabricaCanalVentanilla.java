package mx.solicitudes;

/** FÁBRICA CONCRETA 1: produce la familia del canal de ventanilla. */
public class FabricaCanalVentanilla implements FabricaDeCanal {
    @Override
    public Formulario crearFormulario() {
        return new FormularioVentanilla();
    }

    @Override
    public Comprobante crearComprobante() {
        return new ComprobanteVentanilla();
    }
}
