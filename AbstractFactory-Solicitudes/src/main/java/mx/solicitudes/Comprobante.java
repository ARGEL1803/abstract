package mx.solicitudes;

/** PRODUCTO ABSTRACTO B: comprobante de recepción. Debe ser del mismo canal que el formulario. */
public interface Comprobante {
    /** Describe el formato del comprobante en este canal. */
    String descripcion();

    /** Código del canal al que pertenece (sirve para validar compatibilidad). */
    String canal();

    /** Emite el texto del comprobante para un folio. */
    String emitir(String folio);
}
