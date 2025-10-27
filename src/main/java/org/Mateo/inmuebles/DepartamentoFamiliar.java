package org.Mateo.inmuebles;

/*
 * Author: Mateo Lasso
 * Fecha: 26-10-2025
 * Versión: 1.0
 * Descripción: Esta clase denominada DepartamentoFamiliar es una subclase de Departamento que representa
 *              un departamento familiar.
 * */

public class DepartamentoFamiliar extends Departamento {

    /*
     * Metodo constructor
     * @param identificador Parámetro que define el identificador del departamento familiar
     * @param area Parámetro que define el área del departamento familiar
     * @param direccion Parámetro que define la dirección del departamento familiar
     * @param numeroHabitaciones Parámetro que define el número de habitaciones del departamento familiar
     * @param numeroBanos Parámetro que define el número de baños del departamento familiar
     * @param valorAdministracion Parámetro que define el valor de administración del departamento familiar
     * */
    public DepartamentoFamiliar(int identificador, int area, String direccion, int numeroHabitaciones, int numeroBanos, double valorAdministracion) {
        super(identificador, area, direccion, numeroHabitaciones, numeroBanos, valorAdministracion);
    }

    /*
     * Metodo que calcula el precio de compra del departamento familiar
     * @return Precio de compra calculado para el departamento familiar
     * */
    @Override
    public double calcularPrecioCompra() {
        return area * 300; // $300 por m²
    }

    /*
     * Metodo que devuelve una representación en String del departamento familiar
     * @return Cadena de texto con la información del departamento familiar
     * */
    @Override
    public String toString() {
        return "DEPARTAMENTO FAMILIAR - " + super.toString();
    }
}
