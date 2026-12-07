package mx.solicitudes;

/** Pruebas de comprobación del Abstract Factory (sin dependencias externas). */
public class PruebasAbstractFactory {

    public static void main(String[] args) {
        probarFamilia(new FabricaCanalVentanilla(), "VENTANILLA", "ACUSE IMPRESO");
        probarFamilia(new FabricaCanalPortal(), "PORTAL_WEB", "ACUSE DIGITAL");
        probarProductosNuevosEnCadaLlamada();
        probarClienteDetectaMezclas();
        System.out.println("OK: Todas las pruebas de Abstract Factory pasaron correctamente.");
    }

    private static void probarFamilia(FabricaDeCanal fabrica, String canal, String prefijoAcuse) {
        Formulario formulario = fabrica.crearFormulario();
        Comprobante comprobante = fabrica.crearComprobante();
        comprobar(formulario.canal().equals(canal), "El formulario no es del canal " + canal);
        comprobar(comprobante.canal().equals(canal), "El comprobante no es del canal " + canal);
        comprobar(comprobante.emitir("SOL-0009").startsWith(prefijoAcuse), "Formato de comprobante incorrecto");
        comprobar(comprobante.emitir("SOL-0009").contains("SOL-0009"), "El comprobante no incluye el folio");
        comprobar(new RegistroDeSolicitud().sonCompatibles(formulario, comprobante), "Productos de la misma fábrica incompatibles");
    }

    private static void probarProductosNuevosEnCadaLlamada() {
        FabricaDeCanal fabrica = new FabricaCanalPortal();
        comprobar(fabrica.crearFormulario() != fabrica.crearFormulario(), "La fábrica reutilizó el mismo formulario");
        comprobar(fabrica.crearComprobante() != fabrica.crearComprobante(), "La fábrica reutilizó el mismo comprobante");
    }

    private static void probarClienteDetectaMezclas() {
        RegistroDeSolicitud registro = new RegistroDeSolicitud();
        comprobar(!registro.sonCompatibles(new FormularioVentanilla(), new ComprobantePortal()),
                "No se detectó una mezcla de familias");
        comprobar(registro.registrar(new FabricaCanalVentanilla(), "Ana", "SOL-0001").contains("Compatibles: SÍ"),
                "El cliente no reportó compatibilidad para la familia Ventanilla");
    }

    private static void comprobar(boolean condicion, String mensaje) {
        if (!condicion) throw new AssertionError(mensaje);
    }
}
