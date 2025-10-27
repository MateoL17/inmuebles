package org.Mateo.inmuebles;

/*
 * Author: Mateo Lasso
 * Fecha: 26-10-2025
 * Versión: 1.0
 * Descripción: Esta clase denominada CasaRural es una subclase de Casa que representa
 *              una casa rural con distancia a la capital y altitud.
 * */

public class CasaRural extends Casa {
    private double distanciaCapital;
    private double altitud;

    /*
     * Metodo constructor
     * @param identificador Parámetro que define el identificador de la casa rural
     * @param area Parámetro que define el área de la casa rural
     * @param direccion Parámetro que define la dirección de la casa rural
     * @param numeroHabitaciones Parámetro que define el número de habitaciones de la casa rural
     * @param numeroBanos Parámetro que define el número de baños de la casa rural
     * @param cantidadPisos Parámetro que define la cantidad de pisos de la casa rural
     * @param distanciaCapital Parámetro que define la distancia a la capital en km
     * @param altitud Parámetro que define la altitud en metros sobre el nivel del mar
     * */
    public CasaRural(int identificador, int area, String direccion, int numeroHabitaciones, int numeroBanos, int cantidadPisos, double distanciaCapital, double altitud) {
        super(identificador, area, direccion, numeroHabitaciones, numeroBanos, cantidadPisos);
        this.distanciaCapital = distanciaCapital;
        this.altitud = altitud;
    }

    /*
     * Metodo que calcula el precio de compra de la casa rural
     * @return Precio de compra calculado para la casa rural
     * */
    @Override
    public double calcularPrecioCompra() {
        return area * 200; // $200 por m²
    }

    // Getters
    /*
     * Metodo getter para la distancia a la capital
     * @return Distancia a la capital en km
     * */
    public double getDistanciaCapital() { return distanciaCapital; }

    /*
     * Metodo getter para la altitud
     * @return Altitud en metros sobre el nivel del mar
     * */
    public double getAltitud() { return altitud; }

    /*
     * Metodo que devuelve una representación en String de la casa rural
     * @return Cadena de texto con la información de la casa rural
     * */
    @Override
    public String toString() {
        return "CASA RURAL - " + super.toString() + String.format(", Distancia a capital: %.1f km, Altitud: %.1f m", distanciaCapital, altitud);
    }
}
