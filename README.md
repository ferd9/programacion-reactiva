# ⚡ Introducción a la Programación Reactiva

La **programación reactiva** es un paradigma de programación enfocado en el **flujo de datos asíncronos** y la **propagación de los cambios**. 

En lugar de que tu código "pida" activamente la información (modelo _pull_), en la programación reactiva tu código "reacciona" cuando la información llega o cambia, de forma automática (modelo _push_). 

Imagina una hoja de cálculo (Excel): si en la celda `C1` pones la fórmula `=A1+B1`, cada vez que cambias el valor de `A1` o `B1`, el valor de `C1` se actualiza automáticamente. Eso es la esencia de la reactividad.

---

## 🔑 Conceptos Clave

### 1. Flujos de Datos (Data Streams)
En la programación reactiva, casi cualquier cosa puede ser un flujo de datos (stream): variables, eventos del usuario (como clics de ratón), respuestas de peticiones HTTP, mensajes de un sistema, etc. Puedes escuchar estos flujos y reaccionar a ellos en tiempo real.

### 2. El Patrón Observador (Observer Pattern)
Este es el patrón de diseño estrella en la programación reactiva. Consta de dos partes principales:
*   **Observable (Emisor):** Es la fuente de los datos. Emite elementos o notificaciones a lo largo del tiempo.
*   **Observer / Subscriber (Receptor):** Es quien se "suscribe" o escucha al Observable. Reacciona cada vez que el Observable emite un nuevo dato, produce un error, o informa que ha terminado de enviar datos.

### 3. Asincronía y No Bloqueo
La programación reactiva brilla especialmente en entornos asíncronos. Permite manejar múltiples tareas al mismo tiempo sin bloquear el hilo principal de ejecución (non-blocking). Si haces una petición a una base de datos, en lugar de que el programa se detenga a esperar, el hilo queda libre para hacer otras cosas; cuando la base de datos responda, el flujo reaccionará y continuará procesando ese dato.

### 4. Operadores (Programación Funcional)
La mayoría de las librerías reactivas adoptan conceptos de la **programación funcional**. Te proporcionan herramientas (operadores) como `map`, `filter`, `reduce`, `merge`, etc., que te permiten transformar, combinar y filtrar los flujos de datos de una manera muy limpia y declarativa (dices *qué* quieres hacer, no *cómo* hacerlo paso a paso).

### 5. Contrapresión (Backpressure)
Este es un concepto crucial en sistemas grandes. ¿Qué pasa si el emisor (Observable) envía datos muchísimo más rápido de lo que el receptor (Subscriber) puede procesarlos? El sistema podría colapsar por falta de memoria. El mecanismo de *Backpressure* permite al receptor decirle al emisor: *"Oye, ve más despacio, solo mándame de a 10 elementos porque no doy abasto"*.

---

## 🤔 ¿Cuándo usarla y herramientas populares?

Es excelente cuando tienes sistemas con **alta concurrencia** (muchas conexiones simultáneas), aplicaciones en tiempo real (chats, dashboards financieros, juegos en línea) o arquitecturas basadas en eventos.

*   **Frontend:** RxJS (Angular), flujos de estado en React.
*   **Backend:** Project Reactor (Spring WebFlux), RxJava, Rx.NET.

---

## 💻 Ejemplo Práctico: Java con Project Reactor

En **Project Reactor** existen dos tipos principales de Observables:
1.  **`Mono`**: Emite **0 o 1** elemento.
2.  **`Flux`**: Emite de **0 a N** elementos.

Aquí tienes un ejemplo práctico utilizando un `Flux` para transformar una lista de nombres de manera reactiva:

```java
import reactor.core.publisher.Flux;

public class ReactorEjemplo {

    public static void main(String[] args) {
        
        System.out.println("--- Iniciando proceso reactivo ---");

        // 1. CREACIÓN DEL FLUJO (Observable): 
        // Creamos un Flux que emitirá estos 6 nombres, uno por uno.
        Flux<String> nombresFlux = Flux.just("Fernando", "Ana", "Carlos", "Alberto", "Lucía", "Antonio");

        // 2. OPERADORES (Transformación funcional):
        nombresFlux
            // El operador 'filter' solo deja pasar los nombres que empiecen con 'A'
            .filter(nombre -> nombre.startsWith("A"))
            
            // El operador 'map' transforma el dato pasándolo a mayúsculas
            .map(nombre -> nombre.toUpperCase())
            
            // 3. SUSCRIPCIÓN (Observer):
            // OJO: ¡Nada de lo de arriba se ejecuta hasta que nos suscribimos!
            .subscribe(
                // Qué hacer en el evento 'onNext' (cuando llega un dato válido)
                dato -> System.out.println("Dato recibido: " + dato),
                
                // Qué hacer en el evento 'onError' (si ocurre una excepción)
                error -> System.err.println("Ha ocurrido un error: " + error.getMessage()),
                
                // Qué hacer en el evento 'onComplete' (cuando el Flux no tiene más datos)
                () -> System.out.println("¡El flujo ha terminado de emitir datos!")
            );

        System.out.println("--- Hilo principal finalizado ---");
    }
}
```

### ¿Qué ocurre al ejecutar este código?

```text
--- Iniciando proceso reactivo ---
Dato recibido: ANA
Dato recibido: ALBERTO
Dato recibido: ANTONIO
¡El flujo ha terminado de emitir datos!
--- Hilo principal finalizado ---
```

### Conceptos clave demostrados:
1.  **Evaluación Perezosa (Lazy Evaluation)**: Toda la creación y operadores son solo la **receta**. El código no procesa los nombres hasta que llamamos a `.subscribe()`.
2.  **Encadenamiento fluido**: El código se lee de arriba hacia abajo casi como un lenguaje natural.
3.  **Procesamiento uno por uno**: A medida que los datos fluyen, cada nombre pasa por el filtro y la transformación sin bloquear el hilo ni cargar listas enteras iterativamente.
