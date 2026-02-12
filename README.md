Conersor de monedas
Proyecto desarrollado en Java 25 que permite convertir una moneda a otra ingresando el monto deseado por el usuario.
El programa obtiene las tasas de cambio en tiempo real utilizando la ExchangeRate-API ([Exchange Free API).](https://www.exchangerate-api.com/docs/java-currency-api)

Este proyecto fue realizado como parte del Challenge Conversor de Monedas - Alura Latam.


Conversión de una moneda base a una moneda destino.

Ingreso dinámico del monto a convertir.

Consumo de API externa para obtener tasas actualizadas.

Manejo de respuestas en formato JSON.

Interacción mediante consola.
 Tecnologías Utilizadas

Java 21

HttpClient (java.net.http)

Manejo de JSON (Gson / Jackson si aplica)

ExchangeRate-API (versión gratuita)


JDK 21 instalado

Conexión a internet

Clave de API de ExchangeRate-API




Compilar el proyecto:

javac Main.java


Ejecutar el programa:

java Main


Ingresar:

Moneda base (ejemplo: USD)

Moneda destino (ejemplo: MXN)

Cantidad a convertir

📌 Ejemplo de Uso
Ingrese la moneda base: USD
Ingrese la moneda destino: MXN
Ingrese la cantidad a convertir: 100

Resultado:
100 USD equivalen a 1705.32 MXN

Respuesta JSON simplificada:

{
  "result": "success",
  "base_code": "USD",
  "target_code": "MXN",
  "conversion_rate": 17.0532
}



Objetivo del Proyecto

Este proyecto tiene como finalidad:

Practicar consumo de APIs REST en Java.

Aplicar manejo de JSON.


Reforzar conceptos de programación orientada a objetos.

📚 Challenge Alura

Proyecto desarrollado como parte del:

Challenge Conversor de Monedas - Alura Latam

👨‍💻 Autor

Desarrollado por Jesus Huerta
Challenge Alura Latam 🚀
