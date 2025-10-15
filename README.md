Está muy bien y claro. Solo ajustaría 3 cosillas:

1. En **Descarga** pone *NumerosLoteria.jar* (debería ser el JAR del ahorcado).
2. Hay un bloque de código con cierre de **4 backticks** en CMD y un **```** suelto al final; eso rompe el Markdown.
3. Homogeneiza el nombre del archivo: si tu JAR es `Juego_Del_Ahorcado.jar`, usa ese en todas las secciones.

Te lo dejo corregido y listo para pegar:

````markdown
# PROGRAMA JUEGO DEL AHORCADO EN JAVA

Hola!! Soy **Adrián Chozas**, estudiante de Grado Superior de Diseño de Aplicaciones Multiplataforma.

Esta aplicación se basa en el juego del ahorcado:

Se disponen de **7 vidas en total** y cada vez que aciertes o falles, te irá avisando del número de vidas que te quedan, aparte de las letras que has usado y de las que llevas acertadas.

Aparte verás impreso el **dibujo del ahorcado** cada vez que vayas fallando.

Si hay alguna mejora que te gustaría que añadiese, **simplemente dímelo**.

---

## Descarga

Ve a la sección **Releases** de este repositorio y baja el archivo **Juego_Del_Ahorcado.jar**.

---

## Cómo ejecutarlo

> **Requisito:** tener **Java 17+** instalado (`java -version`).

Tienes dos opciones:

### 1) Desde tu IDE favorito
1. Descarga el proyecto.
2. Ábrelo con tu IDE (IntelliJ, Eclipse, VS Code…).
3. Ejecuta la clase `main`. ¡A disfrutar!

### 2) Desde la terminal (sin IDE)

Descarga la carpeta o el archivo **`Juego_Del_Ahorcado.jar`** (por ejemplo en **Descargas/Downloads**) y, según la terminal/sistema que uses, ejecuta:

#### CMD (Windows)
```bat
cd C:\Users\TU_USUARIO\Downloads\Juego_Del_Ahorcado
java -jar Juego_Del_Ahorcado.jar
````

#### PowerShell (Windows)

```powershell
cd ~\Downloads\Juego_Del_Ahorcado
java -jar .\Juego_Del_Ahorcado.jar
```

#### Git Bash (Windows)

```bash
cd ~/Downloads/Juego_Del_Ahorcado
java -jar ./Juego_Del_Ahorcado.jar
```

#### Linux / Ubuntu (y macOS similar)

```bash
cd ~/Descargas/Juego_Del_Ahorcado   # o ~/Downloads/Juego_Del_Ahorcado según el idioma del sistema
java -jar ./Juego_Del_Ahorcado.jar
```

> **Nota:** si haces doble clic al `.jar` y la ventana se cierra al instante, ejecútalo **desde la terminal** como arriba.

---

## Contacto

Estoy empezando y sé que es simple, pero prometo mejorar 😊

* **LinkedIn**: [https://www.linkedin.com/in/adrichdev/](https://www.linkedin.com/in/adrichdev/)
* **GitHub**: [https://github.com/AdrichDev](https://github.com/AdrichDev)

Un saludo,
**Adrián Chozas**
