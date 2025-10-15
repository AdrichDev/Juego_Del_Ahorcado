package com.hotmail.achozas9;

import java.util.Scanner;

public class JuegoAhorcado {

    public static void main(String[] args) {
        // Creamos la palabra a encontrar
        Palabra palabraBuscada = new Palabra();
        Horcas horca = new Horcas(palabraBuscada);
        pintarTitulo();

        // Declaramos una introducción y las normas del juego
        System.out.println("""  
                          Bienvenido/a al juego del AHORCADO:
                          
                                - A continuación tendrás que introducir diferentes letras para ir resolviendo la palabra. En caso de que aciertes la letra, las irás viendo en pantalla, en caso que falles se te restará 1 vida. El total de vidas disponibles es de 7.
                                - El juego terminará cuando o bien aciertes la palabra antes de que se te acaben las vidas, o bien en el momento en el que se acaben las vidas y no hayas sacado la palabra. 
                                - Introduce "N" o "S" si quieres que empecemos a jugar o no.\n""");

        // Creamos el escaner a partir del cual iremos metiendo las letras
        Scanner teclado = new Scanner(System.in);
        System.out.print("¿Quieres jugar? (S/N) \uD83D\uDE0A: ");

        // Comprobamos si las letras introducidas son las correctas y no son números. Solo continuamos si el jugador pulsa S, si no, salimos del juego.
        do {
            String respuesta = teclado.nextLine();
            palabraBuscada.setLetra(Character.toUpperCase(respuesta.charAt(0)));
            if (palabraBuscada.getLetra() != 'S' && palabraBuscada.getLetra() != 'N') {
                System.out.print("  Por favor introduce \"N\" o \"S\" correctamente \uD83E\uDD14 : ");
            }
        } while (palabraBuscada.getLetra() != 'N' && palabraBuscada.getLetra() != 'S');

        if (palabraBuscada.getLetra() == 'N' || palabraBuscada.getLetra() == 'n') {
            System.out.println("    Perfecto, quizás en otra ocasión \uD83D\uDE0E \uD83D\uDE0E");
            System.exit(0);
        }

        do {
            palabraBuscada.reiniciar();

            // Como el jugador ha indicado que quiere jugar, le indicamos que vamos a empezar. Además indicamos el número de letras que tiene la palabra
            System.out.println("Perfecto, COMENCEMOS!!!! \uD83D\uDE0D \u2764\uFE0F : ");

            System.out.println("La palabra que tienes que buscar tiene " + palabraBuscada.getPalabra().length() + (palabraBuscada.getPalabra().length() == 1 ? " letra. " : " letras." + " Comienzas con 7 vidas, suerte!! \uD83D\uDE80\uD83D\uDE80\uD83D\uDE80 \n"));
            // Ahora sí comienza el juego (durará mientras las vidas sean mayor que 0.

            while (palabraBuscada.getVidasTotales() > 0) {
                System.out.print("Por favor introduce la letra que desees: ");
                String respuesta = teclado.nextLine();
                //Asignamos la letra que se ha introducido a través del String y cogemos el primer char, lo pasamos a Mayúsculas y se lo asignamos al atributo letra
                palabraBuscada.setLetra(Character.toUpperCase(respuesta.charAt(0)));

                // Comprobamos que el caracter que se ha indicado es una letra y no un número
                do {
                    if (Character.isDigit(palabraBuscada.getLetra())) {
                        System.out.print("¡¡ERROR!! Has introducido un número \uD83D\uDE22. Por favor introduce una letra: ");
                        respuesta = teclado.nextLine();
                        palabraBuscada.setLetra(Character.toUpperCase(respuesta.charAt(0)));
                    }

                } while (Character.isDigit(palabraBuscada.getLetra()));

                // Comprobamos a través del método si la palabra ya se ha usado o no, si se ha usado emite mensaje y si no la añade.
                if (palabraBuscada.anadeLetrasUsadas(palabraBuscada.getLetra())) {
                    System.out.print("Ya has introducido esta letra. ");
                    continue;
                }
                String resultado = palabraBuscada.comparaPalabra();
                System.out.println(resultado);

                // Comprobamos si nuestra palabra tiene guiones o no, y ya no los tiene es que la hemos adivinado.
                if (!resultado.contains("_")) {
                    System.out.println("¡Felicidades! Has adivinado la palabra: " + palabraBuscada.getPalabra());
                    return;
                } // Comprobamos si la letra elegida está en la palabra, imprime la lista de letras usadas si hemos hacertado y si no esta, resta una vida e imprime las letras
                else if (!palabraBuscada.getPalabra().contains(String.valueOf(palabraBuscada.getLetra()))) {
                    palabraBuscada.setVidasTotales(palabraBuscada.getVidasTotales() - 1);
                    System.out.println("Letra incorrecta. Te quedan " + palabraBuscada.getVidasTotales() + " vidas.");
                }
                palabraBuscada.imprimeletrasusadas();
                horca.pintaHorcas();
            }
            // Cuando salimos del bucle porque ya no quedan vidas emitimos mensaje
            System.out.println("Lo siento!! Te quedaste sin vidas \uD83D\uDE22\uD83D\uDE48. La palabra era: " + palabraBuscada.getPalabra() + ". La próxima vez será \uD83D\uDE0A");
            String respuestaFin;
            do {
                System.out.print("¿Quiéres volver a jugar \uD83D\uDE1C ? (S/N):  ");
                respuestaFin = teclado.nextLine();
                palabraBuscada.setLetra(Character.toUpperCase(respuestaFin.charAt(0)));
                if (palabraBuscada.getLetra() != 'S' && palabraBuscada.getLetra() != 'N') {
                    System.out.print("Por favor introduce \"N\" o \"S\" correctamente \uD83E\uDD14 : ");
                }
                System.out.println();
            } while (palabraBuscada.getLetra() != 'N' && palabraBuscada.getLetra() != 'S');

            if (respuestaFin.charAt(0) == 'N') {

            }

        } while (palabraBuscada.getLetra() == 'S');
        System.out.println("Estupendo, que tengas un maravilloso día. \uD83D\uDE0B ¡Hasta Pronto!!\n");
        teclado.close();
        System.exit(0);

    }
    

    public static void pintarTitulo() {
        String letrero = "  JUEGO DEL AHORCADO   ";
        int fila = 3;
        int columna = letrero.length() + 2;

        for (int f = 0; f < fila; f++) {
            for (int c = 0; c < columna; c++) {
                // Esquinas
                if (f == 0 && c == 0) {
                    System.out.print('\u250C'); // Esquina superior izquierda
                } else if (f == 0 && c == columna - 1) {
                    System.out.print('\u2510'); // Esquina superior derecha
                } else if (f == fila - 1 && c == 0) {
                    System.out.print('\u2514'); // Esquina inferior izquierda
                } else if (f == fila - 1 && c == columna - 1) {
                    System.out.print('\u2518'); // Esquina inferior derecha
                } // Bordes horizontales
                else if (f == 0 || f == fila - 1) {
                    System.out.print('\u2500'); // Borde horizontal
                } // Bordes verticales
                else if (c == 0 || c == columna - 1) {
                    System.out.print('\u2502'); // Borde vertical
                } // Mensaje centrado
                else if (f == 1 && c == 1) {
                    System.out.print(letrero); // Imprimir el mensaje
                }
            }
            System.out.println(); // Salto de línea al final de cada fila
        }
        System.out.println();
    }


}
