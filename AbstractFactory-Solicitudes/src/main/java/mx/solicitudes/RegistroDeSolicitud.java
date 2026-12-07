package mx.solicitudes;

/** CLIENTE: depende solo de interfaces (FabricaDeCanal, Formulario, Comprobante). */
public class RegistroDeSolicitud {

    /** Registra una solicitud usando la familia de objetos que entrega la fábrica recibida. */
    public String registrar(FabricaDeCanal fabrica, String solicitante, String folio) {
        Formulario formulario = fabrica.crearFormulario();
        Comprobante comprobante = fabrica.crearComprobante();
        return String.format("[%s] %s -> %s | Compatibles: %s",
                formulario.canal(), formulario.descripcion(), comprobante.emitir(folio),
                sonCompatibles(formulario, comprobante) ? "SÍ" : "NO");
    }

    /** Dos productos son compatibles si pertenecen al mismo canal. */
    public boolean sonCompatibles(Formulario formulario, Comprobante comprobante) {
        return formulario.canal().equals(comprobante.canal());
    }
}
