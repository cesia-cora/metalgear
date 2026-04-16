package com.utn.juego.misiones;

import java.util.Random;
import java.util.Scanner;
import com.utn.juego.entorno.Mapa;
import com.utn.juego.personajes.MetalGear;
import com.utn.juego.personajes.Snake;

public class MisionFinal {
    
    private static final Scanner leer = new Scanner(System.in);
    private Mapa mapa;
    private Snake snake;
    private MetalGear rex;
    private Random random;
    private boolean esquivado;
    public boolean misionCompleta;

    public MisionFinal() {
        this.mapa = new Mapa(2, 2);
        this.snake = new Snake(0, 0, 100, "Snake");
        this.rex = new MetalGear(0, 2, 100, "Rex");
        this.random = new Random();
        this.esquivado = false;
        this.misionCompleta = false;
    }
    
    public void iniciar(){
        System.out.println("===Mision Hangar de Metal Gear===");
               
        System.out.println("Metal Gear Rex aparece!");
        
        System.out.println("Tu vida: " + snake.getVida() + " HP | Vida de Rex: " + rex.getVida() + " HP");
        
        int opcion;
        
        do {
            int turno = 1;
                        
            System.out.println("Elija dos opciones");
            System.out.println("1 para disparar misil");
            System.out.println("2 para esquivar");
            opcion = leer.nextInt();
            leer.nextLine();
            
            System.out.println("Turno " + turno++);
                                    
            switch (opcion) {
                case 1:
                    snakeAtaca();
                    rexAtaca();
                    break;
                case 2:
                    esquivado = true;
                    rexAtaca();
                    break;
            }
        } while (snake.getVida() > 0 && rex.getVida() > 0);
            
            if (snake.getVida() <= 0) {
                System.out.println("Snake ha muerto.");
            }
            
            if (rex.getVida() <= 0) {
                System.out.println("Rex ha muerto.");
            }
        
        System.out.println("La mision ha terminado.");
    }
    
    private void snakeAtaca() {
        
        System.out.println("Snake ha lanzado un misil!");
        int dañoPorSnake = random.nextInt(21) + 10;
        snake.atacar(dañoPorSnake);
        System.out.println("Le diste a Rex! (-" + dañoPorSnake + ")");
        rex.recibirDaño(dañoPorSnake);
        System.out.println("HP total de Rex: " + rex.getVida());
        
    }
        
    private void rexAtaca() {
        
        int dañoPorRex = random.nextInt(40 - 15 + 1) + 15;
        
        if (esquivado) {
            System.out.println("Snake ha esquivado el ataque!");
            int dañoReducido = (int) (dañoPorRex * (0.5 + random.nextDouble() * 0.5));
            snake.recibirDaño(dañoReducido);
            System.out.println("Snake recibio un danio reducido de " + dañoReducido);
            System.out.println("HP total de Snake: " + snake.getVida());
        } else {
            rex.atacar(dañoPorRex);
            System.out.println("Metal Gear Rex lanza un canion misil!");

            snake.recibirDaño(dañoPorRex);
            System.out.println("Rex te ataco! (-" + dañoPorRex + ")");
            System.out.println("HP total de Snake: " + snake.getVida());
        }
    }

}
