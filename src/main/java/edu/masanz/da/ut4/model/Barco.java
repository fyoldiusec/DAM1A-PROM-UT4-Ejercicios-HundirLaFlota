package edu.masanz.da.ut4.model;

import edu.masanz.da.ut4.util.Util;

import java.util.Random;

public class Barco {

    private int fila;
    private int columna;
    private boolean esVertical;
    private int longitud;
    private int vidas;
    private String color;

    Random generador = new Random();

    public Barco(int fila, int columna, boolean esVertical, int longitud, String color) {
        this.fila = fila;
        this.columna = columna;
        this.esVertical = esVertical;
        this.longitud = longitud;
        if (longitud > Util.LONG_MAX_BARCO) {
            this.longitud = Util.LONG_MAX_BARCO;
        }
        if (longitud < Util.LONG_MIN_BARCO) {
            this.longitud = Util.LONG_MIN_BARCO;
        }
        this.color = color;
        this.vidas = Util.VIDAS_BARCO;
    }

    public Barco() {
        this.fila = generador.nextInt(Util.ANCHURA_TABLERO);
        this.columna = generador.nextInt(Util.ALTURA_TABLERO);
        this.esVertical = generador.nextBoolean();
        this.longitud = generador.nextInt(Util.LONG_MIN_BARCO, Util.LONG_MAX_BARCO + 1);
        int numColor = generador.nextInt(1, 6);
        String color;
        switch (numColor) {
            case 1:
                color = Util.VERDE;
                break;
            case 2:
                color = Util.AMARILLO;
                break;
            case 3:
                color = Util.ROJO;
                break;
            case 4:
                color = Util.MAGENTA;
                break;
            case 5:
                color = Util.CIAN;
                break;
            default:
                color = Util.RESET;
        }
        this.color = color;
        this.vidas = Util.VIDAS_BARCO;

    }

    @Override
    public String toString() {
        return color + "Barco{" +
                "fila: \"" + fila + "\"" +
                ", columna: \"" + columna + "\"" +
                ", esVertical: \"" + esVertical + "\"" +
                ", longitud: \"" + longitud + "\"" +
                ", vidas: \"" + vidas + "\"" +
                "}" + Util.RESET ;
    }

    public boolean estaEn(int fila, int columna) {
        if (esVertical){
            return (this.fila <= fila && this.fila + longitud >= fila) && this.columna == columna;
        }else {
            return this.fila == fila && (this.columna <= columna && this.columna >= columna);
        }
    }

    public void tocado(int numBarco, String nombreJugador){

    }
}
