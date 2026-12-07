package mx.solicitudes;

/** Demostración en ejecución de las dos familias y de su compatibilidad. */
public class Aplicacion {

    public static void main(String[] args) {
        System.out.println("=== Atención y Seguimiento de Solicitudes — Demostración Abstract Factory ===");
        RegistroDeSolicitud registro = new RegistroDeSolicitud();

        System.out.println("\n--- 1. Familia Ventanilla ---");
        FabricaDeCanal ventanilla = new FabricaCanalVentanilla();
        System.out.println(registro.registrar(ventanilla, "Ana Torres", "SOL-0001"));

        System.out.println("\n--- 2. Familia Portal web ---");
        FabricaDeCanal portal = new FabricaCanalPortal();
        System.out.println(registro.registrar(portal, "Luis Pérez", "SOL-0002"));

        System.out.println("\n--- 3. Qué evita la fábrica: mezclar productos de familias distintas ---");
        Formulario formularioImpreso = new FormularioVentanilla();
        Comprobante acuseDigital = new ComprobantePortal();
        System.out.println("Mezcla manual (formulario " + formularioImpreso.canal() + " + comprobante "
                + acuseDigital.canal() + ") compatible: "
                + (registro.sonCompatibles(formularioImpreso, acuseDigital) ? "SÍ" : "NO"));
        System.out.println("Con la fábrica nunca ocurre: cada fábrica entrega productos del mismo canal.");
    }
}
