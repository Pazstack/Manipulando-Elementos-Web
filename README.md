# 🧪 Manipulando Elementos Web con Selenium

Este proyecto forma parte del estudio de caso propuesto por Alkemy, enfocado en la automatización de pruebas mediante la manipulación de elementos HTML con Selenium WebDriver en Java.

## 📋 Descripción

El script automatiza una página de ejemplo realizando las siguientes acciones:

- Ingresa texto en un campo de entrada
- Hace clic en un botón
- Verifica la aparición de un mensaje

## 🛠️ Tecnologías utilizadas

- Java
- Selenium WebDriver
- Visual Studio Code
- ChromeDriver
- ExtentReports (para generación de reportes)

## 📁 Estructura del proyecto

Manipulando Elementos Web/ ├── src/ │   └── Main.java ├── lib/ │   └── (JARs de Selenium y ExtentReports) ├── drivers/ │   └── chromedriver.exe ├── reports/ │   └── index.html (reporte generado)


## 🚀 Ejecución

### Compilar

```bash
javac -cp "lib/*;src" src/Main.java
java -cp "lib/*;src" Main

## ✅ Resultado esperado 

Al ejecutar el script, se espera que aparezca el sgte. mensaje:
"Test exitoso: Mensaje visible".
 



