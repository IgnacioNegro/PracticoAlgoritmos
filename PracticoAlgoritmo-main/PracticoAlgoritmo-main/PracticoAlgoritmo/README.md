## Cómo Compilar y Ejecutar

### Opción 1: Compilar todo desde la raíz
```bash
# Desde la carpeta del proyecto
javac src/interfaces/*.java src/modelos/*.java src/pilas/*.java src/colas/*.java src/Main.java

# Ejecutar
java -cp src Main
```

### Opción 2: Usar un IDE (recomendado)
- IntelliJ IDEA
- Eclipse
- NetBeans
- VS Code con extensión de Java

Solo importa la carpeta del proyecto y ejecuta Main.java

## Estructuras Implementadas

### Pilas (Stack - LIFO)
- **PilaArray**: Implementación con array de tamaño fijo
- **PilaLista**: Implementación con lista enlazada (tamaño dinámico)

### Colas (Queue - FIFO)
- **ColaArray**: Implementación circular con array
- **ColaLista**: Implementación con lista enlazada

## Operaciones Disponibles

### Pila
- `push(elemento)` - Agregar al tope
- `pop()` - Eliminar y retornar del tope
- `peek()` - Consultar el tope
- `isEmpty()` - Verificar si está vacía
- `size()` - Obtener tamaño
- `mostrar()` - Mostrar contenido

### Cola
- `enqueue(elemento)` - Agregar al final
- `dequeue()` - Eliminar y retornar del frente
- `peek()` - Consultar el frente
- `isEmpty()` - Verificar si está vacía
- `size()` - Obtener tamaño
- `mostrar()` - Mostrar contenido

## Autor
Gabriel Caffarel
*/