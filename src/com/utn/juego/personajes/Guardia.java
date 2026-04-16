package com.utn.juego.personajes;

import com.utn.juego.personajes.Enemigo;
import com.utn.juego.personajes.Personaje;

public class Guardia extends Personaje implements Enemigo {

    public Guardia(int x, int y, int vida, String nombre) {
        super(x, y, vida, nombre);
    }
    
    @Override
    public void atacar(int daño) {
    }
    
    @Override
    public void atrapar() {
    }

    @Override
    public void mover(int dx, int dy) {
        if (dx >= 0 && dy >= 0) {
            getPosicion().mover(dx, dy);
        }
    }
}
