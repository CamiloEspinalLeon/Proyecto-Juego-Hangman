# Proyecto Juego Hangman

Aplicación de escritorio del clásico juego del ahorcado (Hangman), desarrollada con Java y JavaFX. Permite iniciar partidas con el nombre de un jugador, adivinar una palabra letra por letra y consultar el historial de resultados guardados.

## Características

- Selección aleatoria de palabras desde un banco de palabras.
- Ingreso de letras mediante el teclado.
- Hasta seis errores permitidos por partida.
- Mensajes de acierto, error y letras repetidas.
- Detección de victoria o derrota y revelación de la palabra al finalizar.
- Registro de partidas con el nombre del jugador, la palabra, el resultado y el número de errores.
- Consulta del historial desde la interfaz gráfica.
- Interfaz desarrollada con JavaFX y FXML, organizada con el patrón MVC.

## Tecnologías

- Java 11 como versión de compilación configurada en Maven.
- JavaFX 21.0.6 (controles y FXML).
- Maven y Maven Wrapper.
- CSS para los estilos de la interfaz.
- JUnit 5 configurado como dependencia de pruebas.

> Para ejecutar JavaFX 21 se necesita un JDK compatible (JDK 17 o superior recomendado).

## Requisitos

- JDK 17 o superior.
- Git, si se desea clonar el repositorio.

No es necesario instalar Maven por separado: el proyecto incluye Maven Wrapper.

## Instalación y ejecución

Clona el repositorio y entra en su directorio:

```bash
git clone https://github.com/CamiloEspinalLeon/Proyecto-Juego-Hangman.git
cd Proyecto-Juego-Hangman
```

Ejecuta la aplicación con Maven Wrapper.

### Linux o macOS

```bash
./mvnw clean javafx:run
```

### Windows

```bat
mvnw.cmd clean javafx:run
```

También puedes importar el proyecto como proyecto Maven en un IDE compatible con JavaFX.

## Cómo jugar

1. Inicia la aplicación e ingresa el nombre del jugador.
2. Selecciona **Nueva partida**.
3. Escribe letras en el teclado para intentar descubrir la palabra.
4. Cada letra incorrecta consume un intento. La partida termina al descubrir la palabra o al alcanzar seis errores.
5. Al finalizar, el resultado se guarda en el historial. Usa la opción **Ver historial** para consultar las partidas registradas.

## Estructura del proyecto

```text
Proyecto-Juego-Hangman/
├── docs/
│   └── uml_inicial.png                 # Diagrama UML inicial
├── src/
���   └── main/
│       ├── java/
│       │   ├── module-info.java
│       │   └── co/edu/univalle/poe/mvc/
│       │       ├── HangmanApplication.java
│       │       ├── Launcher.java
│       │       ├── controller/
│       │       │   └── HangmanController.java
│       │       └── model/
│       │           ├── BancoPalabras.java
│       │           ├── EstadoPartida.java
│       │           ├── HistorialPartidas.java
│       │           ├── Partida.java
│       │           ├── RegistroPartida.java
│       │           ├── ResultadoJugada.java
│       │           ├── ValidadorNombre.java
│       │           └── datos/
│       │               └── palabras.txt
│       └── resources/
│           └── co/edu/univalle/poe/mvc/
│               ├── images/
│               └── view/
│                   ├── hangman-view.fxml
│                   └── hangman.css
├── pom.xml
├── mvnw
└── mvnw.cmd
```

## Archivos principales

- `HangmanApplication.java`: punto de entrada de la interfaz JavaFX.
- `HangmanController.java`: conecta la vista con la lógica del juego y gestiona las acciones del usuario.
- `model/Partida.java`: controla los intentos, las letras descubiertas y el estado de la partida.
- `model/BancoPalabras.java`: carga `palabras.txt` y selecciona la palabra para una partida.
- `model/HistorialPartidas.java`: lee y guarda los resultados de las partidas.
- `view/hangman-view.fxml`: define la interfaz gráfica.
- `view/hangman.css`: contiene los estilos de la interfaz.
- `pom.xml`: configura las dependencias y la ejecución con Maven.

## Banco de palabras e historial

El banco de palabras se encuentra en `src/main/java/co/edu/univalle/poe/mvc/model/datos/palabras.txt`. Cada palabra debe estar en una línea; se aceptan letras de la `a` a la `z` y la letra `ñ`.

El historial se guarda en `historial.txt` dentro del directorio `src/main/java/co/edu/univalle/poe/mvc/model/datos/`. La aplicación crea el archivo al guardar la primera partida. No elimines `palabras.txt`, ya que es necesario para iniciar nuevas partidas.

## Documentación

El diagrama UML inicial se encuentra en [`docs/uml_inicial.png`](docs/uml_inicial.png).

El diagrama UML final se encuentra en [`docs/uml_final.png`](docs/uml_final.png).

## Autor

Camilo Espinal León — [GitHub](https://github.com/CamiloEspinalLeon)

## Repositorio

[CamiloEspinalLeon/Proyecto-Juego-Hangman](https://github.com/CamiloEspinalLeon/Proyecto-Juego-Hangman)
