<h2>MetalGear — Juego de Consola</h2>

Este es un proyecto universitario hecho para la asignatura Programación Básica, en el año 2025.

En este trabajo, se desarrolla una simulación de una historia ficticia, implementando conceptos de Programación Orientada a Objetos (POO), como herencia, interfaces y polimorfismo, inspirado en Metal Gear.

El objetivo fue diseñar un sistema de misiones en el que el protagonista, Snake, deba enfrentarse a distintos enemigos y completar objetivos. La estructura del juego está basada en clases, con interacciones entre personajes y enemigos.

Es un proyecto desarrollado con Netbeans / Ant.

<h4>Requisitos</h4>
<ul>Java 11+</ul>
<ul>Apache Ant para compilar</ul>
<ul>Sistema operativo: multiplataforma (solo consola)</ul>

<h4>Contenido del repositorio</h4>
<ul>
<li>build/, dist/ — artefactos de compilación (JAR, clases compiladas).</li>
<li>nbproject/ — configuración de NetBeans.</li>
<li>src/com/utn/juego — código fuente:</li>
<ul>
<li>Juego.java</li>
<li>misiones/ — Mision.java, MisionIntermedia.java, MisionFinal.java</li>
<li>personajes/ — Snake, Guardia, MetalGear (Rex), Personaje, Enemigo.</li>
<li>entorno/ — Mapa, Celda, Item, Posicion.</li>
</ul>
</ul>

<h4>Ejecución</h4>
<ul>
<li>Abrir el proyecto en NetBeans y usar Build.</li>
</ul>

<h4>Uso / Controles</h4>
Al iniciar el proyecto se muestra un menú principal con opciones.
<pre>---Menú----
<br>1. Iniciar misión
<br>2. Guardar estado
<br>3. Cargar estado
<br>4. Salir
<br>Seleccione una opción:</pre>

Iniciar misión comienza el juego desde el principio. Al finalizar cada misión se puede producir un código para guardar el juego y luego cargarlo como estado en una nueva sesión.