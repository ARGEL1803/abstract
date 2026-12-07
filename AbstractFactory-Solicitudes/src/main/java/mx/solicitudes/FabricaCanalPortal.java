package mx.solicitudes;

/** FÁBRICA CONCRETA 2: produce la familia del canal de portal web. */
public class FabricaCanalPortal implements FabricaDeCanal {
    @Override
    public Formulario crearFormulario() {
        return new FormularioPortal();
    }

    @Override
    public Comprobante crearComprobante() {
        return new ComprobantePortal();
    }
}
