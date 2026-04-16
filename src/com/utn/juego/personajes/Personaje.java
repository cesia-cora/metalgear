package com.utn.juego.personajes;

import com.utn.juego.entorno.Posicion;

public abstract class Personaje {
    private Posicion posicion;
    int vida;
    private String nombre;

    public Personaje(int x, int y, int vida, String nombre) {
        this.posicion = new Posicion(x, y);
        this.vida = vida;
        this.nombre = nombre;
    }

    public Posicion getPosicion() {
        return posicion;
    }

    public void setPosicion(Posicion posicion) {
        this.posicion = posicion;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public abstract void mover(int personajeX, int personajeY);
}
