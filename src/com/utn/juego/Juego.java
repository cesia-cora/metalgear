package com.utn.juego;

import com.utn.juego.misiones.MisionIntermedia;
import com.utn.juego.misiones.MisionFinal;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Random;

public class Juego {
    
    private static Random random = new Random();
    private static final Scanner leer = new Scanner(System.in);
    private static MisionIntermedia mision;
    private static MisionFinal misionFinal;
    
    private static final int CODIGO_MISION_INTERMEDIA = random.nextInt(3);
    private static final int CODIGO_MISION_FINAL = random.nextInt(3);

    public static void main(String[] args) {
        
        Map<Integer, Runnable> acciones = crearAcciones();
       
        int opcion;
        
        do {
            mostrarEstado();
            mostrarMenu();
            opcion = leerOpcion(1, 4);
            acciones.getOrDefault(opcion, () -> System.out.println("Opción incorrecta")).run();
        } while (opcion != 4);
    }
    
    private static Map<Integer, Runnable> crearAcciones() {
        Map<Integer, Runnable> acciones = new LinkedHashMap<>();
        acciones.put(1, Juego::iniciarMision);
        acciones.put(2, Juego::guardarEstado);
        acciones.put(3, Juego::cargarEstado);
        acciones.put(4, () -> {
            System.out.println("Saliendo del juego...");
        });
        return acciones;
    }
    
    private static void mostrarMenu() {
        System.out.println("----Menu----");
        System.out.println("1. Iniciar misión");
        System.out.println("2. Guardar estado");
        System.out.println("3. Cargar estado");
        System.out.println("4. Salir");
        System.out.print("Seleccione una opción: ");
    }
    
    private static int leerOpcion(int min, int max) {
        int opcion = -1;
        while (true) {
            if (leer.hasNextInt()) {
                opcion = leer.nextInt();
                leer.nextLine(); // consumir newline
                if (opcion >= min && opcion <= max) {
                    return opcion;
                } else {
                    System.out.printf("Ingrese un número entre %d y %d.%n", min, max);
                }
            } else {
                String invalido = leer.nextLine();
                System.out.println("Entrada no válida (" + invalido + "). Por favor, ingrese un número.");
            }
            System.out.print("Seleccione una opción: ");
        }
    }

    private static void mostrarEstado() {
        System.out.println();
        System.out.println("Estado actual:");
        if (mision != null) {
            System.out.println("- Misión intermedia activa: " + mision.getClass().getSimpleName() + " (completa: " + valorMisionCompleta(mision) + ")");
        } else {
            System.out.println("- No hay misión intermedia activa.");
        }
        if (misionFinal != null) {
            System.out.println("- Misión final activa: " + misionFinal.getClass().getSimpleName() + " (completa: " + valorMisionCompleta(misionFinal) + ")");
        } else {
            System.out.println("- No hay misión final activa.");
        }
        System.out.println();
    }
    
    // Accede al campo de completado sin asumir nombre exacto del campo público
    private static boolean valorMisionCompleta(Object m) {
        try {
            // Intenta acceder a campo booleano 'misionCompleta' (original del código)
            var field = m.getClass().getDeclaredField("misionCompleta");
            field.setAccessible(true);
            return field.getBoolean(m);
        } catch (Exception e) {
            // Si no existe, no se puede determinar; devolver false por seguridad
            return false;
        }
    }
    
    private static void iniciarMision() {
        mision = new MisionIntermedia(MisionIntermedia.TipoMision.HANGAR_ENTRADA);
        mision.iniciar();
    }
    
    private static void guardarEstado() {
        if (mision != null && valorMisionCompleta(mision)) {
            int codigo = CODIGO_MISION_INTERMEDIA;
            System.out.println("Este es tu código para empezar la misión final: " + codigo);
        } else if (misionFinal != null && valorMisionCompleta(misionFinal)) {
            int codigo = CODIGO_MISION_FINAL;
            System.out.println("Este es tu codigo para empezar la misión final: " + codigo);
        } else {
            System.out.println("No hay misión activa.");
        }
        
    }
    
    private static void cargarEstado() {
        System.out.println("Ingrese un código para comenzar una nueva misión: ");
        String codigoIngr = leer.nextLine().trim().toUpperCase();
        
        if (codigoIngr.equals(CODIGO_MISION_INTERMEDIA)) {
            mision = new MisionIntermedia(MisionIntermedia.TipoMision.ALMACEN_ARMAS);
            mision.iniciar();
        } else if (codigoIngr.equals(CODIGO_MISION_FINAL)) {
            misionFinal = new MisionFinal();
            misionFinal.iniciar();
        } else {
            System.out.println("Código incorrecto");
        }
    }
    
}
