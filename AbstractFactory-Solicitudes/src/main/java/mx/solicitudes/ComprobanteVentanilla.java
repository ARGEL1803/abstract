package mx.solicitudes;

/** PRODUCTO CONCRETO B1: acuse impreso firmado por el operador de ventanilla. */
public class ComprobanteVentanilla implements Comprobante {
    @Override
    public String descripcion() {
        return "Acuse impreso firmado por el operador";
    }

    @Override
    public String canal() {
        return "VENTANILLA";
    }

    @Override
    public String emitir(String folio) {
        return "ACUSE IMPRESO | Folio " + folio + " | Firma y sello de ventanilla";
    }
}
