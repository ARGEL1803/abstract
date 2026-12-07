package mx.solicitudes;

/** PRODUCTO CONCRETO A1: formulario impreso de la ventanilla. */
public class FormularioVentanilla implements Formulario {
    @Override
    public String descripcion() {
        return "Formulario impreso con sello de recepción";
    }

    @Override
    public String canal() {
        return "VENTANILLA";
    }
}
