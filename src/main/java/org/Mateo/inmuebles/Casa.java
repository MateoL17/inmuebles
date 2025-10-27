package org.Mateo.inmuebles;

/*
 * Author: Mateo Lasso
 * Fecha: 26-10-2025
 * Versión: 1.0
 * Descripción: Esta clase abstracta denominada Casa es una subclase de Vivienda que representa
 *              una casa con cantidad de pisos.
 * */

public abstract class Casa extends Vivienda {
    protected int cantidadPisos;

    /*
     * Metodo constructor
     * @param identificador Parámetro que define el identificador de la casa
     * @param area Parámetro que define el área de la casa
     * @param direccion Parámetro que define la dirección de la casa
     * @param numeroHabitaciones Parámetro que define el número de habitaciones de la casa
     * @param numeroBanos Parámetro que define el número de baños de la casa
     * @param cantidadPisos Parámetro que define la cantidad de pisos de la casa
     * */
    public Casa(int identificador, int area, String direccion, int numeroHabitaciones, int numeroBanos, int cantidadPisos) {
        super(identificador, area, direccion, numeroHabitaciones, numeroBanos);
        this.cantidadPisos = cantidadPisos;
    }

    /*
     * Metodo getter para la cantidad de pisos
     * @return Cantidad de pisos de la casa
     * */
    public int getCantidadPisos() { return cantidadPisos; }

    /*
     * Metodo abstracto que calcula el precio de compra de la casa
     * @return Precio de compra calculado para la casa
     * */
    @Override
    public abstract double calcularPrecioCompra();

    /*
     * Metodo que devuelve una representación en String de la casa
     * @return Cadena de texto con la información de la casa
     * */
    @Override
    public String toString() {
        return super.toString() + String.format(", Pisos: %d", cantidadPisos);
    }
}
