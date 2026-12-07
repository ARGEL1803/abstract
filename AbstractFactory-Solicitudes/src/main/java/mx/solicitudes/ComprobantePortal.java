package mx.solicitudes;

/** PRODUCTO CONCRETO B2: acuse digital enviado por correo electrónico. */
public class ComprobantePortal implements Comprobante {
    @Override
    public String descripcion() {
        return "Acuse digital en PDF enviado por correo";
    }

    @Override
    public String canal() {
        return "PORTAL_WEB";
    }

    @Override
    public String emitir(String folio) {
        return "ACUSE DIGITAL | Folio " + folio + " | Enviado al correo del solicitante";
    }
}
