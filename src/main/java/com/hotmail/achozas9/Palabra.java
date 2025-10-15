package com.hotmail.achozas9;

import java.util.Arrays;
import java.util.Random;

public class Palabra {
    private String palabra;
    private char[] letrasPalabra;
    private  char[] letrasUsadas;
    private int vidasTotales = 7;
    private char letra;


    public Palabra(){
        palabra = generarPalabra();
        letrasPalabra = new char[palabra.length()];
        letrasUsadas = new char[0];
    }

    public String getPalabra() {
        return palabra;
    }
    public char getLetra() {
        return letra;
    }
    public int getVidasTotales() {
        return vidasTotales;
    }

    public void setVidasTotales(int vidasTotales) {
        this.vidasTotales = vidasTotales;
    }

    public void setLetra(char letra) {
        this.letra = letra;
    }

    public String generarPalabra(){
        Random numRandom = new Random();
        int indiceRandom = numRandom.nextInt(0,Diccionario.todasPalabras.length);
        palabra = Diccionario.todasPalabras[indiceRandom];
        return palabra;
    }

    public char[] rellenarArrLetrasPalabra(){
        letrasPalabra = Arrays.copyOf(letrasPalabra, palabra.length());
        for (int i = 0; i < palabra.length(); i++) {
            letrasPalabra [i] = palabra.charAt(i);
        }
        return letrasPalabra;
    }


    public boolean anadeLetrasUsadas(char letra) {
        for (char c : letrasUsadas) {
            if (c == letra) {
                return true;
            }
        }
        letrasUsadas = Arrays.copyOf(letrasUsadas, letrasUsadas.length + 1);
        letrasUsadas[letrasUsadas.length - 1] = letra;
        return false;
    }

    public void imprimeletrasusadas() {
        System.out.print("Letras usadas: [");
        for (char c : letrasUsadas) {
            System.out.print(c + " ");
        }
        System.out.println("]");
    }


    public String comparaPalabra(){
        StringBuilder resultado = new StringBuilder();
        for (char c : this.palabra.toCharArray()) {
            boolean letraAdivinada = false;
            for (char l : letrasUsadas) {
                if (l == c) {
                    letraAdivinada = true;
                    break;
                }
            }
            if (letraAdivinada) {
                resultado.append(c).append(" ");
            } else {
                resultado.append("_ ");
            }

        }

        return resultado.toString();
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append(getPalabra());
        return sb.toString();
    }

    public void reiniciar() {
        // Restablecer las vidas totales (por ejemplo, a 6)
        vidasTotales = 7;
        palabra = generarPalabra();
        letrasPalabra = new char[0];
        letrasUsadas = new char[0];
        letra = ' ';
    }
}


