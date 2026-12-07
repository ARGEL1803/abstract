package mx.solicitudes;

/** PRODUCTO ABSTRACTO A: formulario con el que el solicitante captura su trámite. */
public interface Formulario {
    /** Describe cómo se captura la solicitud en este canal. */
    String descripcion();

    /** Código del canal al que pertenece (sirve para validar compatibilidad). */
    String canal();
}
