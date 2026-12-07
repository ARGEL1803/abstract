package mx.solicitudes;

/** PRODUCTO CONCRETO A2: formulario web con validación en línea. */
public class FormularioPortal implements Formulario {
    @Override
    public String descripcion() {
        return "Formulario web con validación de campos en línea";
    }

    @Override
    public String canal() {
        return "PORTAL_WEB";
    }
}
