package org.Mateo.inmuebles;

/*
 * Author: Mateo Lasso
 * Fecha: 26-10-2025
 * Versión: 1.0
 * Descripción: Esta clase denominada ApartaEstudio es una subclase de Departamento que representa
 *              un apartamento tipo estudio con una habitación y un baño.
 * */

public class ApartaEstudio extends Departamento {

    /*
     * Metodo constructor
     * @param identificador Parámetro que define el identificador del apartaestudio
     * @param area Parámetro que define el área del apartaestudio
     * @param direccion Parámetro que define la dirección del apartaestudio
     * @param valorAdministracion Parámetro que define el valor de administración del apartaestudio
     * */
    public ApartaEstudio(int identificador, int area, String direccion, double valorAdministracion) {
        super(identificador, area, direccion, 1, 1, valorAdministracion); // Siempre 1 habitación y 1 baño
    }

    /*
     * Metodo que calcula el precio de compra del apartaestudio
     * @return Precio de compra calculado para el apartaestudio
     * */
    @Override
    public double calcularPrecioCompra() {
        return area * 200; // $200 por m²
    }

    /*
     * Metodo que devuelve una representación en String del apartaestudio
     * @return Cadena de texto con la información del apartaestudio
     * */
    @Override
    public String toString() {
        return "APARTAESTUDIO - " + super.toString();
    }
}
