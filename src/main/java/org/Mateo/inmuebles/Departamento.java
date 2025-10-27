package org.Mateo.inmuebles;

/*
 * Author: Mateo Lasso
 * Fecha: 26-10-2025
 * Versión: 1.0
 * Descripción: Esta clase abstracta denominada Departamento es una subclase de Vivienda que representa
 *              un departamento con valor de administración.
 * */

public abstract class Departamento extends Vivienda {
    protected double valorAdministracion;

    /*
     * Metodo constructor
     * @param identificador Parámetro que define el identificador del departamento
     * @param area Parámetro que define el área del departamento
     * @param direccion Parámetro que define la dirección del departamento
     * @param numeroHabitaciones Parámetro que define el número de habitaciones del departamento
     * @param numeroBanos Parámetro que define el número de baños del departamento
     * @param valorAdministracion Parámetro que define el valor de administración del departamento
     * */
    public Departamento(int identificador, int area, String direccion, int numeroHabitaciones, int numeroBanos, double valorAdministracion) {
        super(identificador, area, direccion, numeroHabitaciones, numeroBanos);
        this.valorAdministracion = valorAdministracion;
    }

    /*
     * Metodo getter para el valor de administración
     * @return Valor de administración del departamento
     * */
    public double getValorAdministracion() { return valorAdministracion; }

    /*
     * Metodo que devuelve una representación en String del departamento
     * @return Cadena de texto con la información del departamento
     * */
    @Override
    public String toString() {
        return super.toString() + String.format(", Administración: $%.0f", valorAdministracion);
    }
}
