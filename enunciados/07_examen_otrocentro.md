# Examen otro centro
Esto son los ejercicios de un examen de otro instituto en el año 2004.

## Ejercicio 1 (2,5 puntos):
Generar en el main una lista de 20 numeros aleatorios entre [1..10].

Después, hay que crear un método denominado _busqueda_array_unidimensional()_. Se le pasarán 2 parámetros:  
- Un valor entero que se leerá por teclado previamente en el main.
- Un array unidimensional de números enteros (también leído previamente en el main).

El método debe devolver un número entero indicando la primera posición en la que se encuentra el valor en el array, si existe. En caso de que dicho valor no exista, debe devolver el valor -1. Supondremos que el array no tiene por qué estar ordenado.


## Ejercicio 2 (2,5 puntos):
Hay que crear un método denominado _competición_atletismo()_. Se le pasarán 2 parámetros:

- Un valor entero indicando el número de atletas n.
- Otro valor entero indicando el número de pruebas m en las que participarán dichos atletas.

Las pruebas consistirán en el lanzamiento de martillo:   
- Los valores se generarán al azar en el rango [10..60] y serán valores reales.
- Se usará un array bidimensional para guardar los datos anteriores (las filas serán los atletas n y las columnas las marcas obtenidas en los lanzamientos m).

El método no devolverá nada, calculará los siguientes valores:
- Mejor lanzamiento de martillo de todos los atletas, junto con el número del atleta.  
- Peor lanzamiento de martillo de todos los atletas, junto con el número del atleta.
- Valor del lanzamiento medio total.


## Ejercicio 3 (2,5 puntos):
Hay que crear un método denominado ruleta con dos parámetros de entrada:

- Un valor real llamado apuesta (que representa la cantidad a apostar).
- Un valor entero llamado casilla que representa el número sobre el que apostar.

Reglas del juego:

- El juego de la ruleta consiste en lanzar una bola en una ruleta donde pueden existir valores en el rango [0..36].
- Se realizarán 6 tiradas en la ruleta cuyos resultados al azar en dicho rango se almacenarán en un array unidimensional. No se podrán repetir dichos resultados, por lo que habrá que seguir jugando hasta completar los 6 resultados. El array se ordenará al final del proceso.
- El cliente duplicará su apuesta si la casilla donde ha apostado aparece en el array y perderá si no existe.
El método devolverá la ganancia obtenida.


## Ejercicio 4 (2,5 puntos):
Hay que crear un método denominado _matriz_aleatoria()_ pasándole un único parámetro n (número entero). Dicho número n estará en el rango [1..10]. Se generará una matriz bidimensional de tamaño n x n que posteriormente será devuelta. Si se introduce un valor de entrada fuera del rango [1..10], se mostrará un mensaje indicando que se ha producido un error, y el método devolverá la matriz vacía creada previamente.

Requisitos de la matriz:
- En esta matriz se guardarán datos enteros generados al azar en el rango [1..1000].
- Los números no se podrán repetir.

El método devolverá la matriz sin números repetidos.
