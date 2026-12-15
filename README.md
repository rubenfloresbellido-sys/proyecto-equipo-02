proyecto-equipo-02/
├── README.md 
├── web/
│ ├── PresentacionProyecto.html <-- Página web sencilla explicando el programa
│ └── Styles.css <-- Hoja de estilos para dar color y diseño a la web
└── java/
 ├── CodigoOriginal.java <-- Ejercicio real traído de Programación (sin modificar)
 └── CodigoLimpio.java <-- El mismo código, pero ya limpio, mejorado y comentado

El programa realizado simula el funcionamiento de un restaurante,
pudiendo realizar las acciones básicas como pedir pagar etc, y teniendo
una carta de platos con su precio.

##Integrantes del equipo:
- Daniel Carreño Rodríguez - Refactorización java, pruebas y doumentación.
- Rubén Flores Bellido - Reactorización java y líder de Git.
- Abel Cadenas Rodríguez - Deasarrollo Web, pruebas y documentación.

##Mejoras realizadas en el código.

Lo primero que hicimos fue poner nombres más claros. La clase Main pasó a llamarse AppRestaurante, Restaurante ahora es Plato y Cliente es ClienteRefactorizado. También cambiamos algunos métodos, como ProductoDisponible() por hayStock().

Después dividimos el main, donde antes estaba casi todo, en métodos más pequeños como crearCuenta(), iniciarSesion(), hacerPedido() o mostrarTodosLosPedidos(). Así el código se lee y se corrige mucho mejor.

El cambio más importante fue quitar código repetido. Antes había un switch con un caso casi igual para cada uno de los 15 platos, y ahora usamos el número que elige el cliente para localizar el plato en el array, por lo que un solo bloque sirve para todos.

Además, cada clase se ocupa de lo suyo: Plato controla su propio stock y ClienteRefactorizado calcula el descuento en un método aparte.

Por último, quitamos atributos innecesarios, cambiamos los ArrayList por arrays (con un límite de 50 clientes y 50 pedidos guardados por cliente) y mejoramos algunos mensajes. El funcionamiento principal del programa sigue siendo el mismo.



## Evidencia del trabajo en equipo.

