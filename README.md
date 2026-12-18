# 🏎️ TURBO RUSH

Juego de carreras y gestión de coches por consola. Empiezas con un saldo inicial de **100.000 €**, compras tu primer coche y compites en distintos circuitos para ganar dinero, con el que podrás comprar y mejorar los mejores coches del mercado.

---

## 📑 Índice

- [Descripción](#-descripción)
- [Menú principal](#-menú-principal)
- [Coches disponibles](#-coches-disponibles)
- [Mejoras](#-mejoras)
- [Circuitos](#-circuitos)
- [Ejecución](#-ejecución)

---

## 📖 Descripción

El jugador comienza con **100.000 €** y debe:

1. Comprar su primer coche.
2. Competir en circuitos para ganar dinero.
3. Mejorar su coche o comprar modelos más potentes.

El juego se controla mediante un menú gestionado con una estructura `switch`.

---

## 🎮 Menú principal


| Opción | Modo | Descripción |
|:------:|------|-------------|
| 1 | **Ver garaje** | Muestra los coches que tienes comprados. |
| 2 | **Comprar coches** | Accede al catálogo de coches disponibles. |
| 3 | **Mejorar el coche** | Mejora Motor, Turbo, Transmisión y Ruedas. |
| 4 | **Competir** | Elige un circuito y compite para ganar dinero. |
| 5 | **Salir del juego** | Cierra el juego. |


---


## 🚗 Coches disponibles

Cada coche muestra sus características de serie y las que alcanza **mejorado al máximo**.
Cuando alcanza el nivel maximo el juego muestra un mensaje de que el componente esta ya al nivel maximo

### BMW M3 CS

| Característica | De serie | Mejorado al máximo |
|----------------|:--------:|:------------------:|
| Potencia | 450 CV | 550 CV |
| Velocidad máxima | 240 km/h | 302 km/h |
| 0 a 100 km/h | 5,4 s | 3,4 s |

### Mercedes-AMG GT 63

| Característica | De serie | Mejorado al máximo |
|----------------|:--------:|:------------------:|
| Potencia | 480 CV | 585 CV |
| Velocidad máxima | 230 km/h | 315 km/h |
| 0 a 100 km/h | 4,3 s | 3,2 s |

### Ferrari SF90

| Característica | De serie | Mejorado al máximo |
|----------------|:--------:|:------------------:|
| Potencia | 880 CV | 1.000 CV |
| Velocidad máxima | 240 km/h | 340 km/h |
| 0 a 100 km/h | 3,2 s | 2,5 s |

### Porsche GT3 RS

| Característica | De serie | Mejorado al máximo |
|----------------|:--------:|:------------------:|
| Potencia | 450 CV | 552 CV |
| Velocidad máxima | 196 km/h | 296 km/h |
| 0 a 100 km/h | 4,2 s | 3,2 s |

---

## 🔧 Mejoras

Hay **4 componentes** que se pueden mejorar, cada uno con **4 niveles** (el nivel 4 es el máximo):

| Componente | Niveles |
|------------|:-------:|
| Motor | 1 → 4 |
| Turbo | 1 → 4 |
| Transmisión | 1 → 4 |
| Ruedas | 1 → 4 |

---

## 🏁 Circuitos

Al competir, el jugador podrá elegir entre los siguientes circuitos:

| Circuito | País |
|----------|------|
| Circuito de Mónaco | Mónaco |
| Circuito del Jarama | España |
| Circuito de Nürburgring | Alemania |
| Circuito de Jerez | España |

---

## 🛠️ Tecnologías

- Lenguaje: Java
- Control del menú mediante estructura `switch.`

---

## ▶️ Ejecución

en terminal

## 📌 Estado del proyecto

- v1.2: implementacion de modularizacion en el codigo.
- Implementacion de colores en el codigo para la mejor experiencia en la ejecucion en terminal
- Implementacion de el archivo LeerConsola (numeros enteros, numeros decimales y texto que inserte el jugador)

`PENDIENTE POR DESARROLLAR`

- clase Jugador y coche

🚧 En desarrollo.

---

## 👤 Autor

Creado por **Lucas Rodriguez Martinez**.
