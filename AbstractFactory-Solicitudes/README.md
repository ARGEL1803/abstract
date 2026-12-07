# Sistema de Atención y Seguimiento de Solicitudes — Abstract Factory (Fábrica abstracta)

Autor: Eduardo Angel Nicolas Pelcastre · Patrón creacional evaluado: **Abstract Factory**

## 1. Problema y caso de uso
El Sistema de Atención y Seguimiento de Solicitudes opera con dos variantes de canal: la **ventanilla presencial** y el **portal web**. En cada canal, una solicitud necesita un par de objetos relacionados: un **formulario** de captura y un **comprobante** de recepción. Si el sistema creara cada objeto por separado, podría combinar un formulario impreso de ventanilla con un acuse digital del portal, generando documentos inconsistentes.

**Caso de uso implementado:** Se define la fábrica abstracta `FabricaDeCanal` con dos variantes (`FabricaCanalVentanilla` y `FabricaCanalPortal`). Cada fábrica produce la familia completa (`Formulario` y `Comprobante`) de su canal, y `RegistroDeSolicitud` las usa solo mediante interfaces.

## 2. Patrón aplicado: Abstract Factory
- **Patrón aplicado:** Abstract Factory (Fábrica abstracta). Proporciona una interfaz para crear familias de objetos relacionados sin especificar sus clases concretas.
- **Compatibilidad:** cada fábrica concreta entrega solo productos del mismo canal (`VENTANILLA` o `PORTAL_WEB`), por lo que la mezcla accidental es imposible al crear los objetos con la fábrica.
- **Cliente desacoplado:** `RegistroDeSolicitud` recibe un `FabricaDeCanal` y trabaja únicamente con las interfaces `Formulario` y `Comprobante`.
- **Suposición:** la ejecución es secuencial; las fábricas no guardan estado y cada llamada devuelve objetos nuevos.

### Diferencia frente a Factory Method
- **Factory Method** crea **un solo tipo de producto** y delega la instanciación a subclases mediante **herencia** (sobrescribiendo un método fábrica).
- **Abstract Factory** crea **familias completas de varios productos relacionados** (aquí, `Formulario` + `Comprobante` del mismo canal) mediante **composición**: el cliente recibe la fábrica y la usa.
- Por eso Abstract Factory garantiza compatibilidad entre productos, algo que Factory Method por sí solo no ofrece.

### Roles del patrón
| Rol | Clase |
|---|---|
| Fábrica abstracta | `FabricaDeCanal` (interfaz) |
| Fábricas concretas | `FabricaCanalVentanilla`, `FabricaCanalPortal` |
| Productos abstractos | `Formulario`, `Comprobante` |
| Productos concretos (Ventanilla) | `FormularioVentanilla`, `ComprobanteVentanilla` |
| Productos concretos (Portal) | `FormularioPortal`, `ComprobantePortal` |
| Cliente | `RegistroDeSolicitud` y `Aplicacion` |

### Ventajas y limitaciones
- **Ventaja:** garantiza que los productos de una misma familia sean compatibles entre sí.
- **Ventaja:** el cliente no depende de clases concretas; agregar un canal nuevo (por ejemplo, App móvil) solo requiere una fábrica y sus productos.
- **Limitación:** el código se vuelve más extenso al multiplicar interfaces y clases por cada familia.
- **Limitación:** agregar un tipo de producto nuevo (por ejemplo, `Notificacion`) obliga a modificar `FabricaDeCanal` y todas sus fábricas concretas.

## 3. Estructura de carpetas
```
AbstractFactory-Solicitudes/
├── README.md
├── docs/
│   ├── flujo_agentico.md
│   ├── infografia_patron.pdf
│   ├── salida_ejecucion.txt
│   ├── salida_pruebas.txt
│   └── uml/
│       ├── diagrama_clases.svg
│       └── diagrama_secuencia.svg
└── src/
    ├── main/
    │   └── java/
    │       └── mx/
    │           └── solicitudes/
    │               ├── Formulario.java
    │               ├── Comprobante.java
    │               ├── FormularioVentanilla.java
    │               ├── ComprobanteVentanilla.java
    │               ├── FormularioPortal.java
    │               ├── ComprobantePortal.java
    │               ├── FabricaDeCanal.java
    │               ├── FabricaCanalVentanilla.java
    │               ├── FabricaCanalPortal.java
    │               ├── RegistroDeSolicitud.java
    │               └── Aplicacion.java
    └── test/
        └── java/
            └── mx/
                └── solicitudes/
                    └── PruebasAbstractFactory.java
```

## 4. Requisitos e instrucciones de ejecución
**Requisitos:** Java JDK 17 o superior y una terminal (bash, zsh, PowerShell o CMD).

```bash
# 1. Crear carpeta de salida y compilar clases principales
mkdir -p salida
javac -encoding UTF-8 -d salida src/main/java/mx/solicitudes/*.java

# 2. Ejecutar la demostración
java -cp salida mx.solicitudes.Aplicacion

# 3. Compilar y ejecutar pruebas
javac -encoding UTF-8 -d salida src/main/java/mx/solicitudes/*.java src/test/java/mx/solicitudes/PruebasAbstractFactory.java
java -cp salida mx.solicitudes.PruebasAbstractFactory
```
En PowerShell usa `mkdir salida` y escribe cada comando en una sola línea. Si los acentos se ven mal, ejecuta `chcp 65001`.

## 5. Qué demuestra la ejecución
1. **Familia Ventanilla:** la fábrica entrega formulario impreso y acuse impreso; el cliente reporta `Compatibles: SÍ`.
2. **Familia Portal web:** la fábrica entrega formulario web y acuse digital; también compatibles.
3. **Lo que evita la fábrica:** una mezcla manual de formulario de ventanilla con acuse del portal se detecta como `NO` compatible.

La salida de referencia está en `docs/salida_ejecucion.txt` y `docs/salida_pruebas.txt`.
