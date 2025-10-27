package org.Mateo.inmuebles;

/*
 * Author: Mateo Lasso
 * Fecha: 26-10-2025
 * Versión: 1.0
 * Descripción: Esta clase denominada CasaIndependiente es una subclase de CasaUrbana que representa
 *              una casa independiente.
 * */

public class CasaIndependiente extends CasaUrbana {

    /*
     * Metodo constructor
     * @param identificador Parámetro que define el identificador de la casa
     * @param area Parámetro que define el área de la casa
     * @param direccion Parámetro que define la dirección de la casa
     * @param numeroHabitaciones Parámetro que define el número de habitaciones de la casa
     * @param numeroBanos Parámetro que define el número de baños de la casa
     * @param cantidadPisos Parámetro que define la cantidad de pisos de la casa
     * */
    public CasaIndependiente(int identificador, int area, String direccion, int numeroHabitaciones, int numeroBanos, int cantidadPisos) {
        super(identificador, area, direccion, numeroHabitaciones, numeroBanos, cantidadPisos);
    }

    /*
     * Metodo que calcula el precio de compra de la casa independiente
     * @return Precio de compra calculado para la casa independiente
     * */
    @Override
    public double calcularPrecioCompra() {
        return area * 400; // $400 por m²
    }

    /*
     * Metodo que devuelve una representación en String de la casa independiente
     * @return Cadena de texto con la información de la casa independiente
     * */
    @Override
    public String toString() {
        return "CASA INDEPENDIENTE - " + super.toString();
    }
}
