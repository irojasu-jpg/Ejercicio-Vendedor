# Ejercicio Vendedor

Implementación del ejercicio **"Clase Vendedor"** del libro *Ejercicios de
programación orientada a objetos con Java y UML* (capítulo de genericidad,
excepciones y lectura/escritura de archivos, ejercicio 6.5).

## Enunciado (resumen)

Se pide implementar una clase `Vendedor` con los atributos `nombre`,
`apellidos` y `edad`, que disponga de:

- Un constructor que reciba el nombre y los apellidos del vendedor.
- Un método `imprimir()` que muestre en pantalla los datos del vendedor.
- Un método `verificarEdad(int edad)` que compruebe que la edad introducida
  es apropiada: el vendedor debe ser mayor de 18 años y la edad no puede ser
  negativa ni mayor de 120. Si no se cumplen estas condiciones, el método
  lanza una excepción `IllegalArgumentException` con un mensaje descriptivo.

El programa principal (`main`) solicita por teclado el nombre, los
apellidos y la edad del vendedor, crea el objeto, verifica la edad y, si es
correcta, imprime los datos del vendedor.

## Estructura del proyecto

```
Ejercicio-Vendedor/
├── README.md
├── src/
│   └── Excepciones/
│       ├── Vendedor.java       Clase original del libro (consola)
│       └── VendedorGUI.java    Interfaz gráfica Swing que reutiliza Vendedor
├── bin/                        Clases compiladas (.class)
└── diagrams/
    ├── generate_class_diagram.py
    ├── generate_use_case_diagram.py
    ├── class_diagram.png
    ├── use_case_diagram.png
    └── Diagramas_Vendedor.docx
```

## Clases

### `Excepciones.Vendedor`

Transcripción fiel de la solución del libro. Contiene los atributos
`nombre`, `apellidos` y `edad`, el constructor `Vendedor(String nombre,
String apellidos)`, el método `imprimir()` y el método
`verificarEdad(int edad)` que lanza `IllegalArgumentException` cuando la
edad no es válida. Incluye también el método `main` original que interactúa
por consola mediante `Scanner`.

### `Excepciones.VendedorGUI`

Interfaz gráfica de usuario realizada con `javax.swing` que **reutiliza**
la clase `Vendedor` (no duplica la lógica de negocio). Ofrece:

- Campos de texto para introducir Nombre, Apellidos y Edad.
- Un botón **"Registrar vendedor"** que crea un objeto `Vendedor` y llama a
  `verificarEdad(edad)` dentro de un bloque `try/catch`. Si se produce una
  `IllegalArgumentException`, se muestra el mensaje de error en un
  `JOptionPane` sin que la aplicación se cierre.
- Si la verificación es correcta, se muestran los datos del vendedor en un
  área de resultados, reutilizando el mismo formato de texto que el método
  `imprimir()`.

## Compilación

Desde la raíz del proyecto:

```bash
javac -d bin src/Excepciones/*.java
```

## Ejecución

### Versión de consola

```bash
java -cp bin Excepciones.Vendedor
```

El programa solicitará el nombre, los apellidos y la edad del vendedor por
teclado. Si la edad es menor de 18 años, o no está comprendida entre 0 y
120, se lanzará una excepción `IllegalArgumentException` con un mensaje
descriptivo del error (por ejemplo: *"El vendedor debe ser mayor de 18
años."*).

### Versión gráfica (GUI)

```bash
java -cp bin Excepciones.VendedorGUI
```

Se abrirá una ventana con los campos Nombre, Apellidos y Edad. Al pulsar
**"Registrar vendedor"**:

- Si los datos son válidos, se muestran los datos del vendedor en el área
  de resultados.
- Si la edad no es válida, se muestra un cuadro de diálogo de error con el
  mensaje de la excepción.

## Diagramas

En la carpeta `diagrams/` se incluyen:

- `class_diagram.png`: diagrama de clases UML del paquete `Excepciones`
  con la clase `Vendedor` (recreación de la Figura 6.12 del libro).
- `use_case_diagram.png`: diagrama de casos de uso propio, con el actor
  *Usuario* y los casos de uso *Registrar vendedor*, *Verificar edad del
  vendedor* y *Mostrar datos del vendedor*.
- `Diagramas_Vendedor.docx`: documento Word con ambos diagramas y su
  explicación.

Los diagramas se generan con los scripts Python (`generate_class_diagram.py`
y `generate_use_case_diagram.py`) usando la librería Pillow.
