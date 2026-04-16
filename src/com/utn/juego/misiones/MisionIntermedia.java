package com.utn.juego.misiones;

import com.utn.juego.misiones.Mision;
import java.util.Random;
import java.util.Scanner;
import com.utn.juego.entorno.Celda;
import com.utn.juego.personajes.Guardia;
import com.utn.juego.entorno.Item;
import com.utn.juego.entorno.Mapa;
import com.utn.juego.personajes.Snake;

public class MisionIntermedia extends Mision {
    
    // Declaramos el tipo de misión para luego utilizarlo en el main class

    public enum TipoMision {
        HANGAR_ENTRADA,
        ALMACEN_ARMAS
    }

    private Mapa mapa;
    private Snake snake;
    private Guardia[] guardias;
    private Item itemMision;
    private Celda puertaSalida;
    private Random random;
    public boolean misionCompleta;
    private TipoMision tipoMision;
    private int mapaFilas;
    private int mapaColumnas;
    private int cantidadGuardias;
    private Scanner leer;

    public MisionIntermedia(TipoMision tipoMision) {
        this.tipoMision = tipoMision;
        this.random = new Random();
        this.misionCompleta = false;
        this.leer = new Scanner(System.in);

        if (tipoMision == TipoMision.HANGAR_ENTRADA) {
            this.mapaFilas = 7;
            this.mapaColumnas = 7;
            this.cantidadGuardias = 3;
        } else if (tipoMision == TipoMision.ALMACEN_ARMAS) {
            this.mapaFilas = 9;
            this.mapaColumnas = 9;
            this.cantidadGuardias = 3;
        }
        this.mapa = new Mapa(mapaFilas, mapaColumnas);
        this.guardias = new Guardia[cantidadGuardias];
    }

    public void iniciar() {
        System.out.println("=== Mision " + (tipoMision == TipoMision.HANGAR_ENTRADA ? "Hangar de Entrada" : "Almacen de Armas") + " ===");

        colocarPersonajes();
        colocarItemMision();
        colocarSalida();

        System.out.println("Se han colocado los items.");

        imprimirMapa();
        mostrarEstado();

        while (true) {
            if (atraparSnake()) {
                break;
            }

            if (!puertaSalida.isPuertaBloqueada()) {
                misionCompleta = true;
                System.out.println("Mision completa: " + misionCompleta);
                break;
            }

            moverSnakeUsuario();
            moverEnemigos();

            // Redibujamos el mapa después de cada movimiento
            imprimirMapa();
            mostrarEstado();
        }
        System.out.println("\nLa mision ha terminado.");
    }

    private void colocarItemMision() {
        int itemX, itemY;
        String tipoItem;

        if (tipoMision == TipoMision.HANGAR_ENTRADA) {
            tipoItem = "llave";
        } else {
            tipoItem = "explosivo";
        }

        do {
            itemX = random.nextInt(mapaFilas);
            itemY = random.nextInt(mapaColumnas);
        } while (mapa.getCelda(itemX, itemY).getPersonaje() != null);

        this.itemMision = new Item(itemX, itemY, tipoItem);
        mapa.getCelda(itemX, itemY).setObjeto(this.itemMision);

        System.out.println("El " + tipoItem + " se encuentra en la posicion: " + "(" + itemX + ", " + itemY + ")");
    }

    private void colocarSalida() {
        int salidaX, salidaY;

        do {
            salidaX = random.nextInt(mapaFilas);
            salidaY = random.nextInt(mapaColumnas);
        } while (
            mapa.getCelda(salidaX, salidaY).getPersonaje() != null ||
            mapa.getCelda(salidaX, salidaY).getObjeto() != null ||
            (salidaX == snake.getPosicion().getX() && salidaY == snake.getPosicion().getY())
        );

        puertaSalida = new Celda(salidaX, salidaY);
        puertaSalida.setPuertaBloqueada(true);

        System.out.println("La celda de salida se encuentra en la posicion: " + "(" + salidaX + ", " + salidaY + ")");
        System.out.println("La celda de salida está bloqueada: " + puertaSalida.isPuertaBloqueada());
    }
    
    // Aplicamos los personajes aleatoriamente
    private void colocarPersonajes() {
        int snakeX = random.nextInt(mapaFilas);
        int snakeY = random.nextInt(mapaColumnas);

        this.snake = new Snake(snakeX, snakeY, 100, "Snake");
        mapa.colocarPersonaje(this.snake, snakeX, snakeY);
        
        // Aplicamos a los guardias a más de 2 celdas de distancia
        // Para eso asignamos una posición aleatoria
        // y luego calculamos la distancia por ambos ejes con Math.abs (valor absoluto)
        for (int i = 0; i < guardias.length; i++) {
            int guardiaX, guardiaY;

            do {
                guardiaX = random.nextInt(mapaFilas);
                guardiaY = random.nextInt(mapaColumnas);
            } while (Math.abs(guardiaX - snakeX) < 2 && Math.abs(guardiaY - snakeY) < 2);

            guardias[i] = new Guardia(guardiaX, guardiaY, 50, "Guardia " + (i + 1));
            mapa.colocarPersonaje(guardias[i], guardiaX, guardiaY);
        }
    }

    private void moverSnakeUsuario() {
        int nuevoSnakeX = snake.getPosicion().getX();
        int nuevoSnakeY = snake.getPosicion().getY();

        System.out.print("Mueve a Snake (W: arriba, A: izquierda, S: abajo, D: derecha): ");
        String movimiento = leer.nextLine().trim().toLowerCase();

        switch (movimiento) {
            case "w":
                nuevoSnakeX--;
                break;
            case "s":
                nuevoSnakeX++;
                break;
            case "a":
                nuevoSnakeY--;
                break;
            case "d":
                nuevoSnakeY++;
                break;
            default:
                System.out.println("Movimiento inválido. Usa W, A, S o D.");
                return;
        }

        if (nuevoSnakeX >= 0 && nuevoSnakeX < mapa.getFilas() &&
            nuevoSnakeY >= 0 && nuevoSnakeY < mapa.getColumnas()) {

            boolean puedeMover = true;
            if (tipoMision == TipoMision.ALMACEN_ARMAS && snake.tieneObjeto()) {
                if (nuevoSnakeX == puertaSalida.getPosicion().getX() &&
                    nuevoSnakeY == puertaSalida.getPosicion().getY() &&
                    hayEnemigosCercaSalida(3)) {
                    System.out.println("Hay enemigos cerca de la celda de salida. Snake no puede moverse allí.");
                    puedeMover = false;
                }
            }

            if (puedeMover) {
                mapa.moverPersonaje(snake, nuevoSnakeX, nuevoSnakeY);
                snake.mover(nuevoSnakeX, nuevoSnakeY);
            }

        } else {
            System.out.println("No puedes mover a Snake fuera del mapa.");
        }

        Celda celdaActual = mapa.getCelda(snake.getPosicion().getX(), snake.getPosicion().getY());
        if (celdaActual.getObjeto() != null && celdaActual.getObjeto().getTipo().equals(itemMision.getTipo())) {
            celdaActual.getObjeto().recoger(snake);
            celdaActual.setObjeto(null);
            System.out.println("¡Snake ha recogido el " + itemMision.getTipo() + "!");
        }

        if (snake.tieneObjeto() &&
            snake.getPosicion().getX() == puertaSalida.getPosicion().getX() &&
            snake.getPosicion().getY() == puertaSalida.getPosicion().getY()) {

            if (tipoMision == TipoMision.HANGAR_ENTRADA && itemMision.getTipo().equals("llave")) {
                puertaSalida.setPuertaBloqueada(false);
                System.out.println("La puerta ha sido desbloqueada con la llave. ¡Snake ha logrado escapar!");
            } else if (tipoMision == TipoMision.ALMACEN_ARMAS && itemMision.getTipo().equals("explosivo")) {
                puertaSalida.setPuertaBloqueada(false);
                System.out.println("La puerta ha sido detonada con el C4. ¡Snake ha logrado escapar!");
            }
        }
    }

    private void moverEnemigos() {
        for (int i = 0; i < guardias.length; i++) {
            int moverGuardiaX = guardias[i].getPosicion().getX();
            int moverGuardiaY = guardias[i].getPosicion().getY();

            int direccion = random.nextInt(4);
            switch (direccion) {
                case 0: moverGuardiaX--; break;
                case 1: moverGuardiaX++; break;
                case 2: moverGuardiaY--; break;
                case 3: moverGuardiaY++; break;
            }

            if (moverGuardiaX >= 0 && moverGuardiaX < mapa.getFilas() &&
                moverGuardiaY >= 0 && moverGuardiaY < mapa.getColumnas() &&
                (moverGuardiaX != guardias[i].getPosicion().getX() ||
                 moverGuardiaY != guardias[i].getPosicion().getY())) {
                mapa.moverPersonaje(guardias[i], moverGuardiaX, moverGuardiaY);
                guardias[i].mover(moverGuardiaX, moverGuardiaY);
            }
        }
    }

    private boolean atraparSnake() {
        if (!puertaSalida.isPuertaBloqueada()) {
            return false;
        }

        for (int i = 0; i < guardias.length; i++) {
            int guardiaX = guardias[i].getPosicion().getX();
            int guardiaY = guardias[i].getPosicion().getY();

            int snakeX = snake.getPosicion().getX();
            int snakeY = snake.getPosicion().getY();

            // Verificamos si el guardia está en una celda adyacente (no diagonal) a Snake
            // Esto sucede si están en la misma fila y la columna del guardia es una unidad diferente a la de Snake
            // O si están en la misma columna y la fila del guardia es una unidad diferente a la de Snake
            if ((guardiaX == snakeX && Math.abs(guardiaY - snakeY) < 1) ||
                (guardiaY == snakeY && Math.abs(guardiaX - snakeX) < 1)) {

                guardias[i].atrapar();
                System.out.println(guardias[i].getNombre() + " ha atrapado a Snake!");
                return true;
            }
        }
        return false;
    }
    
    // Detectamos si hay enemigos cerca de la celda P
    private boolean hayEnemigosCercaSalida(int distancia) {
        int salidaX = puertaSalida.getPosicion().getX();
        int salidaY = puertaSalida.getPosicion().getY();

        for (int i = 0; i < guardias.length; i++) {
            int guardiaX = guardias[i].getPosicion().getX();
            int guardiaY = guardias[i].getPosicion().getY();
            if (Math.abs(guardiaX - salidaX) <= distancia && Math.abs(guardiaY - salidaY) <= distancia) {
                return true;
            }
        }
        return false;
    }
    
    // Con este método imprimimos la posición de los personajes
    private void mostrarEstado() {
        System.out.println(snake.getNombre() + " está en: (" + snake.getPosicion().getX() + ", " + snake.getPosicion().getY() + ")");
        for (int i = 0; i < guardias.length; i++) {
            System.out.println(guardias[i].getNombre() + " está en: (" + guardias[i].getPosicion().getX() + ", " + guardias[i].getPosicion().getY() + ")");
        }
    }
    
    // Con este método hacemos un mapa simple para visualizar a los personajes
    private void imprimirMapa() {
        System.out.println("Mapa:");
        for (int i = 0; i < mapaFilas; i++) {
            for (int j = 0; j < mapaColumnas; j++) {
                
                if (i == snake.getPosicion().getX() && j == snake.getPosicion().getY()) {
                    System.out.print("S ");
                }
                else if (esPosicionGuardia(i, j)) {
                    System.out.print("G ");
                }

                else if (itemMision != null && i == itemMision.getPosicion().getX() && j == itemMision.getPosicion().getY() && mapa.getCelda(i,j).getObjeto() != null) {
                    if (tipoMision == TipoMision.HANGAR_ENTRADA) {
                        System.out.print("L ");
                    } else if (tipoMision == TipoMision.ALMACEN_ARMAS) {
                        System.out.print("C4 ");
                    }
                }
                // Si es la posición de la puerta de salida imprimimos 'P'
                else if (i == puertaSalida.getPosicion().getX() && j == puertaSalida.getPosicion().getY()) {
                    System.out.print("P ");
                }
                // De lo contrario imprimimos un guión
                else {
                    System.out.print("- ");
                }
            }
            System.out.println();
        }
        System.out.println();
    }

    private boolean esPosicionGuardia(int x, int y) {
        for (int i = 0; i < guardias.length; i++) {
            if (guardias[i].getPosicion().getX() == x && guardias[i].getPosicion().getY() == y) {
                return true;
            }
        }
        return false;
    }
}