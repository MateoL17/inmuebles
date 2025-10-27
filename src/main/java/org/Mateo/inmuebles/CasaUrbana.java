package org.Mateo.inmuebles;

/*
 * Author: Mateo Lasso
 * Fecha: 26-10-2025
 * Versión: 1.0
 * Descripción: Esta clase abstracta denominada CasaUrbana es una subclase de Casa que representa
 *              una casa urbana.
 * */

public abstract class CasaUrbana extends Casa {

    /*
     * Metodo constructor
     * @param identificador Parámetro que define el identificador de la casa urbana
     * @param area Parámetro que define el área de la casa urbana
     * @param direccion Parámetro que define la dirección de la casa urbana
     * @param numeroHabitaciones Parámetro que define el número de habitaciones de la casa urbana
     * @param numeroBanos Parámetro que define el número de baños de la casa urbana
     * @param cantidadPisos Parámetro que define la cantidad de pisos de la casa urbana
     * */
    public CasaUrbana(int identificador, int area, String direccion, int numeroHabitaciones, int numeroBanos, int cantidadPisos) {
        super(identificador, area, direccion, numeroHabitaciones, numeroBanos, cantidadPisos);
    }

    /*
     * Metodo abstracto que calcula el precio de compra de la casa urbana
     * @return Precio de compra calculado para la casa urbana
     * */
    @Override
    public abstract double calcularPrecioCompra();
}
