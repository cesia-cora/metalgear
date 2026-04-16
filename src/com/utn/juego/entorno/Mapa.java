package com.utn.juego.entorno;

import com.utn.juego.entorno.Celda;
import com.utn.juego.personajes.Personaje;
import com.utn.juego.entorno.Posicion;

public class Mapa {
    
    private Celda[][] celdas;
    private int filas;
    private int columnas;

    public Mapa(int filas, int columnas) {

        this.filas = filas;
        this.columnas = columnas;

        celdas = new Celda[filas][columnas];

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                celdas[i][j] = new Celda();
            }
        }
    }

    public Celda[][] getCeldas() {
        return celdas;
    }

    public void setCeldas(Celda[][] celdas) {
        this.celdas = celdas;
    }

    public int getFilas() {
        return filas;
    }

    public void setFilas(int filas) {
        this.filas = filas;
    }

    public int getColumnas() {
        return columnas;
    }

    public void setColumnas(int columnas) {
        this.columnas = columnas;
    }

    public Celda getCelda(int x, int y) {
        return celdas[x][y];
    }

    public void colocarPersonaje(Personaje p, int x, int y) {
        celdas[x][y].setPersonaje(p);
    }
    
    public void moverPersonaje(Personaje p, int x, int y) {
        Celda celdaActual = getCelda(p.getPosicion().getX(), p.getPosicion().getY());
        celdaActual.setPersonaje(null);
        
        if (x >= 0 && x <= filas && y >= 0 && y <= columnas) {
            celdas[x][y].setPersonaje(p);
            p.setPosicion(new Posicion(x, y));
        } else {
            System.out.println("Movimiento fuera de limites: (" + x + ", " + y + ")");
        }
    }
    
    public void mostrar() {
        // código...
    }
}
