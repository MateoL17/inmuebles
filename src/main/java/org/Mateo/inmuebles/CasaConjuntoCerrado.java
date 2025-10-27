package org.Mateo.inmuebles;

/*
 * Author: Mateo Lasso
 * Fecha: 26-10-2025
 * Versión: 1.0
 * Descripción: Esta clase denominada CasaConjuntoCerrado es una subclase de CasaUrbana que representa
 *              una casa en conjunto cerrado con áreas verdes, áreas comunes y valor de administración.
 * */

public class CasaConjuntoCerrado extends CasaUrbana {
    private boolean tieneAreasVerdes;
    private boolean tieneAreasComunes;
    private double valorAdministracion;

    /*
     * Metodo constructor
     * @param identificador Parámetro que define el identificador de la casa
     * @param area Parámetro que define el área de la casa
     * @param direccion Parámetro que define la dirección de la casa
     * @param numeroHabitaciones Parámetro que define el número de habitaciones de la casa
     * @param numeroBanos Parámetro que define el número de baños de la casa
     * @param cantidadPisos Parámetro que define la cantidad de pisos de la casa
     * @param tieneAreasVerdes Parámetro que define si la casa tiene áreas verdes
     * @param tieneAreasComunes Parámetro que define si la casa tiene áreas comunes
     * @param valorAdministracion Parámetro que define el valor de administración de la casa
     * */
    public CasaConjuntoCerrado(int identificador, int area, String direccion,int numeroHabitaciones, int numeroBanos, int cantidadPisos,
                               boolean tieneAreasVerdes, boolean tieneAreasComunes,
                               double valorAdministracion) {
        super(identificador, area, direccion, numeroHabitaciones, numeroBanos, cantidadPisos);
        this.tieneAreasVerdes = tieneAreasVerdes;
        this.tieneAreasComunes = tieneAreasComunes;
        this.valorAdministracion = valorAdministracion;
    }

    /*
     * Metodo que calcula el precio de compra de la casa en conjunto cerrado
     * @return Precio de compra calculado para la casa en conjunto cerrado
     * */
    @Override
    public double calcularPrecioCompra() {
        return area * 350; // $350 por m²
    }

    // Getters
    /*
     * Metodo getter para áreas verdes
     * @return Valor booleano que indica si tiene áreas verdes
     * */
    public boolean isTieneAreasVerdes() { return tieneAreasVerdes; }

    /*
     * Metodo getter para áreas comunes
     * @return Valor booleano que indica si tiene áreas comunes
     * */
    public boolean isTieneAreasComunes() { return tieneAreasComunes; }

    /*
     * Metodo getter para el valor de administración
     * @return Valor de administración de la casa
     * */
    public double getValorAdministracion() { return valorAdministracion; }

    /*
     * Metodo que devuelve una representación en String de la casa en conjunto cerrado
     * @return Cadena de texto con la información de la casa en conjunto cerrado
     * */
    @Override
    public String toString() {
        return "CASA CONJUNTO CERRADO - " + super.toString() +
                String.format(", Áreas Verdes: %s, Áreas Comunes: %s, Administración: $%.0f",
                        tieneAreasVerdes ? "Sí" : "No",
                        tieneAreasComunes ? "Sí" : "No", valorAdministracion);
    }
}
