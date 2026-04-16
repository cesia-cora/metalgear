package com.utn.juego.personajes;

import com.utn.juego.personajes.Personaje;

public class Snake extends Personaje {

    private boolean tieneObjeto = false;
    
    public Snake(int x, int y, int vida, String nombre) {
        super(x, y, vida, nombre);
    }
    
    public void atacar(int daño) {
    }
    
    public void esquivar() {
    }
    
    public void recibirDaño(int daño) {
        this.vida -= daño;
    }

    public boolean tieneObjeto() {
        return tieneObjeto;
    }

    public void setTieneObjeto(boolean tieneObjeto) {
        this.tieneObjeto = tieneObjeto;
    }
    
    @Override
    public void mover(int moverSnakeX, int moverSnakeY) {
        if (moverSnakeX >= 0 && moverSnakeY >= 0) {
            getPosicion().mover(moverSnakeX, moverSnakeY);
        }
    }
}
