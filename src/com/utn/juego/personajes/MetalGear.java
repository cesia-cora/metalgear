package com.utn.juego.personajes;

import com.utn.juego.personajes.Enemigo;
import com.utn.juego.personajes.Personaje;

public class MetalGear extends Personaje implements Enemigo {

    public MetalGear(int x, int y, int vida, String nombre) {
        super(x, y, vida, nombre);
    }
    
    @Override
    public void atacar(int daño) {
        
    }
    
    @Override
    public void atrapar() {
    }
    
    public void recibirDaño(int daño) {
        this.vida -= daño;
    }
    
    @Override
    public void mover(int dx, int dy) {
        if (dx >= 0 && dy >= 0) {
            getPosicion().mover(dx, dy);
        }
    }
}
