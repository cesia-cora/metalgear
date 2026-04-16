package com.utn.juego.entorno;

import com.utn.juego.personajes.Personaje;
import com.utn.juego.personajes.Snake;
import com.utn.juego.entorno.Posicion;

public class Item {
    
    private String tipo;
    private Posicion posicion;

    public Item(int x, int y, String tipo) {
        this.tipo = tipo;
        this.posicion = new Posicion(x, y);
    }

    public Posicion getPosicion() {
        return posicion;
    }

    public void setPosicion(Posicion posicion) {
        this.posicion = posicion;
    }

    public String getTipo() {
        return tipo;
    }
    
    public void recoger(Personaje p) {
        if (p instanceof Snake) {
            ((Snake) p).setTieneObjeto(true);
            System.out.println(p.getNombre() + " ha recogido la llave!");
        }
    }
}
