package com.utn.juego.entorno;

import com.utn.juego.personajes.Personaje;
import com.utn.juego.entorno.Item;
import com.utn.juego.entorno.Posicion;

public class Celda {
    
    private Personaje personaje;
    private Item objeto;
    private boolean puertaBloqueada;
    private Posicion posicion;

    public Celda(int x, int y) {
        this.personaje = null;
        this.objeto = null;
        this.puertaBloqueada = false;
        this.posicion = new Posicion(x, y);
    }

    public Celda() {
    }

    public Personaje getPersonaje() {
        return personaje;
    }

    public void setPersonaje(Personaje personaje) {
        this.personaje = personaje;
    }

    public Posicion getPosicion() {
        return posicion;
    }

    public void setPosicion(Posicion posicion) {
        this.posicion = posicion;
    }

    public Item getObjeto() {
        return objeto;
    }

    public void setObjeto(Item objeto) {
        this.objeto = objeto;
    }

    public boolean isPuertaBloqueada() {
        return puertaBloqueada;
    }

    public void setPuertaBloqueada(boolean puertaBloqueada) {
        this.puertaBloqueada = puertaBloqueada;
    }
}
