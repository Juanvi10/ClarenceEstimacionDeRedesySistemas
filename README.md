# MiGranjaAvicola_Fase_Final

Proyecto Eclipse de la fase final. El `main` esta en `src/Principal/Main.java`.

`MiAve2` no se ha tocado: esta carpeta es una copia. Importar en Eclipse con
File > Import > Existing Projects into Workspace.

## Que viene de la fase 2

Copiado tal cual, con la logica que ya funciona:

- `src/Model`, `src/View`, `src/Controller`, `src/Principal`
- `usuariosGranja` y `sensoresGranja`

Las pantallas de suscripcion, alertas y mitigacion siguen abriendo y cerrando
ventanas. La logica nueva no esta cableada hasta que se rellenen los `// TODO`
y `Main` cree un `ObservadorControl`.

## Que viene del simulador de la asignatura

Copiado de `SimulaforGA\GranjaAvicola`, sin modificar:

- `src/simuladorSensores/**`
- `valoresTemp_INT_1.txt` (lo usa `GeneracionLectura` si el sensor de temperatura interna lee de fichero)

El simulador llama a `granjaApp.Granja.recibirDato`. Esa clase no se copio:
aqui es un hueco, porque es el sitio donde la aplicacion recibe cada lectura.

No se ha copiado `MainSimuladorSensores`. La aplicacion arranca por `Principal.Main`.
El ejemplo de como dar de alta sensores simulados queda descrito en
`ObservadorControl.arrancarSimulacion`.

## Que hay que implementar (metodos vacios)

Politica PULL: el sujeto avisa sin mandar la medida; el operario la pide.

| Paquete | Clase | Papel |
|---|---|---|
| `sujetos` | `ISujeto` | Alta, baja y aviso |
| `sujetos` | `GestionDeDatosAnomalosSensores` | Sujeto concreto, uno por sensor |
| `observadores` | `IObservador` | `actualizar(sujeto)` sin la medida |
| `observadores` | `OperarioObservador` | Operario suscrito; pide el dato y guarda anomalias |
| `granjaApp` | `Granja` | Recibe lo que genera el simulador y lo pasa al sujeto |
| `Model` | `RDGuardian` | Limites del Real Decreto 692/2010 |
| `Model` | `MedidaAnomala` | Una lectura ilegal recibida por un operario |
| `Model` | `InscripcionOperadoresModel` | Fichero `operadoresSensores` |
| `Model` | `HistorialAnomalias` | Fichero llamado como el login, al hacer logout |
| `Model` | `ReporteMitigacionTexto` | Frase de mitigacion del enunciado |
| `Model` | `TrazaSesion` | Traza de la sesion (`trazaSesion`) |
| `Controller` | `ObservadorControl` | Une las pantallas de la fase 2 con el patron |

Los umbrales del decreto estan comentados en `RDGuardian`. En
`GranjaAvicola_Observador3` de la carpeta de la asignatura hay una version ya escrita
de esas comprobaciones y del patron, solo para CO2 y NH3 y por consola. No se ha
pegado ese codigo: los nombres de aquella practica (`ReceptorInfoSensorCO2`,
`CO2Operario`) no cubren humedad ni temperatura, ni el fichero por operario.

## Entrega que este esqueleto no genera

Sigue haciendo falta el PDF del diagrama de Gantt (una persona por actividad) y
el zip de Eclipse con el nombre `Gn_Fase_Final`.
