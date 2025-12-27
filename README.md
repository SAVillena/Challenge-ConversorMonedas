# 💰 Conversor de Monedas - Challenge Alura

¡Bienvenido al **Conversor de Monedas**! Este proyecto es parte del desafío Back End de Alura Latam. Es una aplicación de consola en Java que permite realizar conversiones de divisas en tiempo real utilizando la API de ExchangeRate-API.

## 🚀 Funcionalidades

-   **Conversiones Predefinidas**: Menú rápido para convertir entre Dólar (USD), Peso Argentino (ARS), Real Brasileño (BRL) y Peso Colombiano (COP).
-   **Conversión Personalizada**: Soporte para cualquier moneda admitida por la API (ej: EUR, JPY, GBP, MXN) ingresando el código manualmente.
-   **Historial de Conversiones**: Registro detallado de todas las operaciones realizadas en la sesión actual, incluyendo la fecha y hora exacta.
-   **Datos en Tiempo Real**: Consume la [ExchangeRate-API](https://www.exchangerate-api.com/) para obtener las tasas de cambio más recientes.

## 🛠️ Tecnologías Utilizadas

-   **Java 17+**: Lenguaje principal.
-   **Maven**: Gestión de dependencias.
-   **Gson**: Biblioteca de Google para parsear los datos JSON de la API.
-   **Dotenv-java**: Para gestión segura de variables de entorno (API Keys).
-   **Java.net.http**: Cliente HTTP nativo para las peticiones a la API.

## ⚙️ Configuración y Ejecución

### 1. Requisitos Previos
Asegúrate de tener instalado:
-   Java JDK 17 o superior.
-   Maven (opcional si usas un IDE como IntelliJ o Eclipse que lo trae integrado).

### 2. Obtener API Key
Este proyecto utiliza una API Key para funcionar.
1.  Regístrate gratis en [ExchangeRate-API](https://www.exchangerate-api.com/).
2.  Obtén tu clave de API.

### 3. Configuración del Entorno
Por seguridad, la API Key no está incluida en el código.
1.  En la raíz del proyecto, crea un archivo llamado `.env` (puedes copiar el archivo `.env.example`).
2.  Agrega tu clave en el archivo `.env` de la siguiente manera:
    ```env
    API_KEY=tu_clave_de_api_aqui
    ```

### 4. Ejecutar el Proyecto
Abre el proyecto en tu IDE favorito (IntelliJ IDEA, Eclipse, VS Code).
1.  Espera a que Maven descargue las dependencias.
2.  Busca la clase `Principal.java` en `src/main/java/com/alura/conversor/Principal.java`.
3.  Ejecuta el método `main`.

## 🖥️ Ejemplo de Uso

```text
*************************************************
Sea bienvenido/a al Conversor de Moneda =]

1) Dólar => Peso argentino
2) Peso argentino => Dólar
...
7) Otra conversión (ingresar códigos manualmente)
8) Ver historial de conversiones
9) Salir
*************************************************
```

---
Desarrollado durante el programa Oracle Next Education (ONE).
