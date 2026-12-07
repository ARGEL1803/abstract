# Flujo agéntico de desarrollo

## Objetivo
Implementar de forma estructurada y verificable el patrón creacional Abstract Factory en Java 17 para crear familias de objetos (Formulario y Comprobante) compatibles para los canales Ventanilla y Portal web.

## Entradas
- Descripción del sistema (SRS del proyecto): canales de atención y documentos asociados
- Criterios de aceptación: fábrica abstracta, dos familias con dos productos relacionados cada una, cliente desacoplado y comparación con Factory Method
- Infografía de referencia del patrón Abstract Factory

## Pasos, agentes, herramientas y archivos generados
| Paso | Rol / Agente | Herramienta | Archivos generados |
|---|---|---|---|
| 1. Análisis del dominio | Analista | Asistente IA (Claude) | Definición de las familias Ventanilla y Portal web |
| 2. Diseño | Arquitecto | Asistente IA (Claude) | Interfaces FabricaDeCanal, Formulario y Comprobante |
| 3. Modelado UML | Modelador UML | Generador SVG | docs/uml/diagrama_clases.svg, docs/uml/diagrama_secuencia.svg |
| 4. Implementación | Implementador | JDK (javac / java) | 11 archivos en src/main/java/mx/solicitudes/ |
| 5. Verificación y QA | Agente de Pruebas | JVM | PruebasAbstractFactory.java, docs/salida_ejecucion.txt, docs/salida_pruebas.txt |
| 6. Documentación | Documentador | Markdown + Python (PDF) | README.md, docs/flujo_agentico.md, docs/infografia_patron.pdf |

## Validación humana
- [ ] Compilé con `javac` en JDK 17+ y ejecuté `Aplicacion` y `PruebasAbstractFactory` sin errores.
- [ ] Verifiqué que cada familia produce productos del mismo canal y que el cliente depende solo de interfaces.
- [ ] Revisé que los UML (solo `.svg` en `docs/uml/`) coinciden con el código.
- [ ] Revisé que la infografía cubre definición, funcionamiento, cuándo usarlo, ventajas y limitaciones.
- Ajustes realizados por el autor: (completar).

Nota: el código se verificó durante la generación con OpenJDK 21 (modo archivo fuente); la compilación con `javac` queda a validar por el autor.
