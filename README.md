# Primer Parcial - Programación III
**Estructura implementada: Cola (Queue)**

## Arquitectura por Capas

El proyecto está diseñado bajo una estricta arquitectura de 4 capas para separar las responsabilidades:
1. **Controller (`QueueController.java`)**: Es la capa de presentación REST. Recibe las peticiones HTTP (`POST`, `GET`, `DELETE`), extrae la información (body o parámetros), invoca a la capa de servicio y formatea la respuesta HTTP adecuada incluyendo los códigos de estado (`201 CREATED`, `200 OK`, `204 NO CONTENT`, `400 BAD REQUEST`, `404 NOT FOUND`).
2. **Service (`QueueService.java`)**: Contiene la lógica de negocio. Valida que los datos de entrada sean correctos (ej. que el título no esté vacío) y se encarga de llamar a las operaciones del repositorio.
3. **Repository (`QueueRepository.java`)**: Administra la estructura de datos en memoria. Aquí reside la lógica principal de la **Cola**.
4. **Model (`QueueItem.java`, `Node.java`)**: Define la entidad principal (`QueueItem`) y la estructura del nodo (`Node`) necesaria para la lista enlazada que conforma la cola.

## Funcionamiento Técnico de la Cola (Queue)

La cola es una estructura de datos lineal que opera bajo el principio **FIFO** (First In, First Out) o "Primero en entrar, primero en salir". En lugar de usar colecciones nativas (`java.util.Queue` o `ArrayList`), se implementó manualmente utilizando referencias a nodos (`Node`) en forma de lista enlazada unidireccional para evidenciar la lógica interna:

* **Nodos**: Cada elemento de la cola es un `Node` que contiene la información (`QueueItem`) y un puntero `next` hacia el siguiente elemento.
* **Punteros Globales**: El repositorio mantiene dos punteros: `head` (cabeza/frente) y `tail` (cola/final).
* **Enqueue (Añadir)**: Cuando llega un nuevo elemento, se envuelve en un nodo. Si la cola está vacía, `head` y `tail` apuntan a este nuevo nodo. Si no, se enlaza al final (`tail.setNext(nuevo)`) y el puntero `tail` se actualiza al nuevo nodo. Es una operación $O(1)$.
* **Dequeue (Procesar/Sacar)**: Para sacar un elemento, siempre se toma el que está al frente (apuntado por `head`). Luego, `head` se actualiza al siguiente nodo (`head = head.getNext()`). Si el nuevo `head` es nulo, la cola quedó vacía, por lo que `tail` también se vuelve nulo. Esta operación también es $O(1)$.

## Flujo de una Petición (Ejemplo: `POST /queue`)
1. El cliente envía un JSON: `{"title": "Procesar pago"}` a `POST /queue`.
2. Spring Boot intercepta la petición y la enruta a `QueueController.enqueue(QueueItem item)`.
3. El controlador delega al servicio llamando a `QueueService.enqueue(item)`.
4. El servicio valida que el título no esté vacío ni sea nulo.
5. El servicio llama a `QueueRepository.enqueue(item)`.
6. El repositorio crea un nuevo `Node` con el `item`, actualiza los punteros `tail` para enlazarlo al final de la cola y aumenta el tamaño.
7. El flujo retorna desde el repositorio al servicio, y del servicio al controlador.
8. El controlador construye un objeto `ResponseEntity` con código `201 CREATED` y el JSON del ítem creado, que es devuelto al cliente.

## Endpoints

* `POST /queue`: Añade una tarea a la cola (necesita `{"title": "..."}`).
* `GET /queue/front`: Muestra la tarea actual al frente para ser procesada sin sacarla.
* `DELETE /queue`: Saca/procesa la tarea al frente de la cola.
* `GET /queue`: Listar toda la cola (Endpoint de utilidad).

## Preguntas Clave del Repaso

**1. ¿Se utilizó Java con Spring Boot o NestJS y por qué?**
Se utilizó **Java con Spring Boot**. La razón, en palabras sencillas, es que Java es más estricto con los tipos de datos y objetos. Esto nos obliga a construir los "Nodos" y enlazarlos paso a paso, cumpliendo perfectamente con el requerimiento de hacer la estructura desde cero y evidenciar cómo funciona internamente. Además, Spring Boot ya trae la estructura de "Controller, Service, Repository" por defecto, lo que garantiza tener esa separación de capas obligatoria sin esfuerzo extra.

**2. ¿El proyecto tiene lista enlazada, pila o cola?**
El proyecto implementa una **Cola (Queue)**. Una cola funciona como una fila de supermercado: el primero que llega es el primero en ser atendido (principio FIFO: Primero en Entrar, Primero en Salir). Sin embargo, *por debajo*, para guardar cada persona de la fila en la memoria, se construyó utilizando *Nodos*, lo que técnicamente la convierte en una cola respaldada por una **Lista Enlazada simple**.

**3. Explícame de forma breve y técnica cómo funciona la estructura y qué ocurre con una petición:**
* **Funcionamiento de la estructura:** Se usan Nodos. Cada Nodo guarda el dato y un "cable" que apunta al nodo de atrás. Tenemos dos punteros: `head` (el líder de la fila) y `tail` (el último). Cuando alguien entra, se conecta detrás del `tail`. Cuando alguien sale, simplemente atendemos al `head` y la fila avanza.
* **Flujo de la petición:** Cuando un cliente manda un dato (ej. `POST` con la tarea), la petición entra por el **Controller**. El Controller se la pasa al **Service** para verificar que el dato no venga vacío o malo. Si todo está bien, el Service se la pasa al **Repository**. El Repository agarra el dato, crea el Nodo y lo mete en la estructura (lo engancha al `tail`). Finalmente, devuelve un "OK" que viaja de regreso al usuario.

## ¿Cómo ejecutar y probar el proyecto?

### Ejecución Local
Abre tu terminal, navega a la carpeta principal de este proyecto (`primer_parcial_progra_3`) y coloca el siguiente comando:
```bash
./mvnw spring-boot:run
```
El servidor por defecto levantará en el entorno de pruebas local en el puerto `8080`.

### Verificación mediante Herramientas (Postman/cURL)
Una vez que el proyecto esté corriendo, puedes utilizar herramientas como Postman o cURL en una nueva pestaña de la consola para verificar que la cola se comporta según la lógica esperada:

1. **Añadir tarea a la Cola (POST)**
   * **URL:** `http://localhost:8080/queue`
   * **Body (JSON):** `{"title": "Mi Primera Tarea"}`
   * *Si usas cURL:*
     ```bash
     curl -X POST -H "Content-Type: application/json" -d '{"title": "Hacer la tarea"}' http://localhost:8080/queue
     ```

2. **Ver quién es el siguiente en fila sin procesarlo (GET)**
   * **URL:** `http://localhost:8080/queue/front`
   * Puedes abrir esta URL cómodamente en tu navegador.
   * *Si usas cURL:*
     ```bash
     curl http://localhost:8080/queue/front
     ```

3. **Sacar de la Fila (DELETE)**
   * **URL:** `http://localhost:8080/queue`
   * *Salida:* Devolverá un HTTP status code `204 No Content` certificando que la tarea que encabezaba la lista se ha extraído exitosamente.
