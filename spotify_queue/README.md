# Simulación tipo Spotify con Cola FIFO en Java

## Descripción

Proyecto que implementa una simulación tipo Spotify utilizando una estructura de datos Cola (FIFO) desarrollada completamente desde cero en Java.

Se trabajó con arquitectura modular usando Maven, separando la estructura de datos en una librería propia y consumiéndola desde otro proyecto.

El sistema integra:

- Estructura de datos manual
- Arquitectura modular con Maven
- Simulación realista de reproducción segundo a segundo
- Sistema de prioridad
- Logs detallados
- Historial de canciones reproducidas
- Barra de progreso visual
- Ejecución desde consola

---

## Estructura del Repositorio

```
/umg.edu.gt.data-structure.queue
/queueHandler
/README.md
/evidencias
```

- **umg.edu.gt.data-structure.queue**: Librería con la implementación de `Queue<T>`.
- **queueHandler**: Proyecto que consume la librería y ejecuta la simulación.
- **evidencias**: Carpeta con capturas solicitadas.

---

## Requisitos Técnicos

- Java 8 o superior
- Maven
- No usar `Queue`, `LinkedList`, `ArrayDeque` ni estructuras del JDK
- El proyecto debe compilar al clonarse

---

## Parte A — Librería de Cola Propia

Se implementó una estructura de datos `Queue<T>` basada en nodos enlazados.

Características:

- Implementación genérica
- Clase `Node<T>` separada
- Referencias privadas `head` y `tail`
- Variable interna `size`
- Método `enqueue()` en O(1)
- Método `dequeue()` en O(1)
- Método `peek()`
- Método `isEmpty()`
- Método `size()`
- Excepción controlada si se hace `dequeue()` en cola vacía
- No se exponen nodos internos
- No se utilizan estructuras del JDK

---

## 1) Cómo compilar la librería

Ingresar a la carpeta:

```
umg.edu.gt.data-structure.queue
```

Ejecutar:

```bash
mvn clean install
```

Este comando limpia compilaciones anteriores, compila el proyecto, genera el archivo `.jar` e instala la librería en el repositorio local de Maven.

Debe finalizar con:

```
BUILD SUCCESS
```

---

## 2) Instalación local de la librería

Al ejecutar `mvn clean install`, la librería se almacena en el repositorio local de Maven.

En Windows normalmente se encuentra en:

```
C:\Users\<usuario>\.m2\repository\
```

Esta instalación es obligatoria porque la librería no está publicada en ningún repositorio remoto y el proyecto `queueHandler` depende de ella.

Si no se instala correctamente, el proyecto consumidor no compilará.

---

## Parte B — Simulación de Reproducción

El proyecto `queueHandler` consume la librería y ejecuta la simulación.

### Clase Song

Incluye:

- `title`
- `artist`
- `duration` (entre 5 y 30 segundos)
- `priority` (1 = alta, 2 = normal)

Las duraciones varían y cumplen el rango solicitado.

### Simulación segundo a segundo

La reproducción se simula utilizando:

```java
Thread.sleep(1000);
```

Durante cada segundo se muestra:

- `[LOG] Now playing`
- `[LOG] Playing`
- Progreso por segundo
- `[LOG] Finished`
- `[LOG] Playlist finished`

No se utiliza ninguna librería externa de logging.

---

## Parte C — Sistema de Prioridad

Para implementar la prioridad sin romper FIFO interno, se utilizaron dos colas:

- `highPriority` (prioridad 1)
- `normalPriority` (prioridad 2)

Regla de reproducción:

1. Si la cola de alta prioridad no está vacía, se reproduce desde ella.
2. Si está vacía, se reproduce desde la cola normal.

Esto garantiza:

- Prioridad 1 antes que prioridad 2
- Orden FIFO dentro de cada grupo
- No uso de `PriorityQueue`

Ejemplo:

Alta: A1, A2  
Normal: N1, N2, N3  

Orden final:

A1 → A2 → N1 → N2 → N3

---

## Parte D — Extensiones de Complejidad

Se implementaron dos extensiones adicionales:

### 1. Historial de canciones reproducidas

Se agregó una cola adicional para almacenar las canciones una vez finalizada su reproducción.

Al terminar la playlist, se imprime el historial completo en orden real de ejecución.

### 2. Barra de progreso visual

Durante la reproducción se muestra una barra proporcional al avance:

```
[##########----------] 5s / 10s
```

La barra se calcula proporcionalmente según:

```
(segundos reproducidos / duración total) × ancho de barra
```

---

## Diseño y Arquitectura

El proyecto está dividido en dos módulos:

1. Librería de estructura de datos
2. Proyecto consumidor

Se creó la clase `SpotifyPlayer` para:

- Administrar las colas de prioridad
- Simular la reproducción
- Gestionar el historial
- Mostrar los logs

La clase `SpotifyApp` funciona únicamente como punto de entrada del sistema.

---

## 3) Cómo compilar el proyecto consumidor

Ingresar a:

```
queueHandler
```

Ejecutar:

```bash
mvn clean package
```

Se generará el archivo:

```
target/queueHandler-1.0-SNAPSHOT.jar
```

Debe finalizar con:

```
BUILD SUCCESS
```

---

## 4) Cómo ejecutar desde consola

En Windows:

```bash
java -cp "target/queueHandler-1.0-SNAPSHOT.jar;%USERPROFILE%\.m2\repository\umg\edu\gt\data-structure.queue\1.0-SNAPSHOT\data-structure.queue-1.0-SNAPSHOT.jar" umg.edu.gt.SpotifyApp
```

- `-cp` define el classpath
- Se incluyen ambos archivos `.jar`
- En Windows el separador es `;`
- En Linux/macOS se utiliza `:`

Si no se incluye la librería en el classpath, se producirá un error `NoClassDefFoundError`.

---

## Evidencias

La carpeta `evidencias/` incluye:

- Captura de `mvn clean install` en la librería
- Captura de `mvn clean package` en el handler
- Ejecución desde consola
- Logs mostrando reproducción segundo a segundo
- Evidencia del sistema de prioridad funcionando

---

## Conclusión

El proyecto cumple completamente con los requisitos solicitados:

- Implementación manual de estructura de datos
- Arquitectura modular con Maven
- Simulación realista segundo a segundo
- Sistema de prioridad sin uso de estructuras del JDK
- Extensiones adicionales de complejidad
- Ejecución totalmente desde consola
