package com.reactivo;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import java.time.Duration;

public class ReactorEjemplo {

    public static void main(String[] args) throws InterruptedException {
        
        System.out.println("====== INICIANDO EJEMPLOS REACTIVOS ======\n");

        // =========================================================
        // EJEMPLO 1: MONO (Un solo dato o vacío)
        // Ideal para representar una petición HTTP sencilla o buscar un ID
        // =========================================================
        System.out.println("--- 1. Ejemplo con Mono ---");
        Mono<String> usuarioMono = Mono.just("Juan Pérez")
                                       .map(nombre -> "Usuario encontrado: " + nombre);

        usuarioMono.subscribe(
            dato -> System.out.println(dato),
            error -> System.err.println("Error: " + error),
            () -> System.out.println("Búsqueda finalizada.\n")
        );

        // =========================================================
        // EJEMPLO 2: FLUX (Flujo de múltiples datos)
        // Ejemplo clásico filtrando y transformando
        // =========================================================
        System.out.println("--- 2. Ejemplo con Flux (Filtro y transformación) ---");
        Flux<String> nombresFlux = Flux.just("Fernando", "Ana", "Carlos", "Alberto", "Lucía", "Antonio");

        nombresFlux
            .filter(nombre -> nombre.startsWith("A"))
            .map(String::toUpperCase)
            .subscribe(
                dato -> System.out.println("Dato recibido: " + dato),
                error -> System.err.println("Error: " + error),
                () -> System.out.println("¡Flujo terminado!\n")
            );

        // =========================================================
        // EJEMPLO 3: FLUX ASÍNCRONO (Eventos en el tiempo)
        // Simulamos un flujo que emite datos cada 500 milisegundos
        // =========================================================
        System.out.println("--- 3. Ejemplo con Flux Asíncrono (retraso de 500ms) ---");
        System.out.println("El hilo principal seguirá su curso, pero fíjate cómo llegan los datos de fondo:");
        
        Flux.range(1, 4) // Emitirá los números 1, 2, 3, 4
            .delayElements(Duration.ofMillis(500)) // Espera medio segundo entre cada elemento
            .map(numero -> "Mensaje asíncrono #" + numero)
            .subscribe(
                dato -> System.out.println("   [HILO SECUNDARIO] -> " + dato),
                error -> System.err.println("Error: " + error),
                () -> System.out.println("   [HILO SECUNDARIO] -> ¡Proceso asíncrono finalizado!")
            );

        System.out.println("\n====== HILO PRINCIPAL FINALIZADO ======");
        System.out.println("(El programa de Java sigue vivo esperando los datos de fondo...)\n");

        // Pausamos el hilo principal por 3 segundos para que no se cierre el programa 
        // antes de que el Flux asíncrono termine de emitir sus datos en el hilo paralelo.
        // Si no pusiéramos esto, el programa terminaría inmediatamente después del 'print' anterior.
        Thread.sleep(3000); 
    }
}
