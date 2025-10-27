package org.Mateo.inmuebles;

/*
 * Author: Mateo Lasso
 * Fecha: 26-10-2025
 * Versión: 1.0
 * Descripción: Esta clase abstracta denominada Vivienda es una subclase de Inmueble que representa
 *              una vivienda con número de habitaciones y baños.
 * */

public abstract class Vivienda extends Inmueble {
    protected int numeroHabitaciones;
    protected int numeroBanos;

    /*
     * Metodo constructor
     * @param identificador Parámetro que define el identificador de la vivienda
     * @param area Parámetro que define el área de la vivienda
     * @param direccion Parámetro que define la dirección de la vivienda
     * @param numeroHabitaciones Parámetro que define el número de habitaciones de la vivienda
     * @param numeroBanos Parámetro que define el número de baños de la vivienda
     * */
    public Vivienda(int identificador, int area, String direccion, int numeroHabitaciones, int numeroBanos) {
        super(identificador, area, direccion);
        this.numeroHabitaciones = numeroHabitaciones;
        this.numeroBanos = numeroBanos;
    }

    // Getters
    /*
     * Metodo getter para el número de habitaciones
     * @return Número de habitaciones de la vivienda
     * */
    public int getNumeroHabitaciones() { return numeroHabitaciones; }

    /*
     * Metodo getter para el número de baños
     * @return Número de baños de la vivienda
     * */
    public int getNumeroBanos() { return numeroBanos; }

    /*
     * Metodo que devuelve una representación en String de la vivienda
     * @return Cadena de texto con la información de la vivienda
     * */
    @Override
    public String toString() {
        return super.toString() + String.format(", Habitaciones: %d, Baños: %d", numeroHabitaciones, numeroBanos);
    }
}
