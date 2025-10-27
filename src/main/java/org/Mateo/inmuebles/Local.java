package org.Mateo.inmuebles;

/*
 * Author: Mateo Lasso
 * Fecha: 26-10-2025
 * Versión: 1.0
 * Descripción: Esta clase abstracta denominada Local es una subclase de Inmueble que representa
 *              un local comercial con localización específica.
 * */

public abstract class Local extends Inmueble {
    protected String localizacion;

    /*
     * Metodo constructor
     * @param identificador Parámetro que define el identificador del local
     * @param area Parámetro que define el área del local
     * @param direccion Parámetro que define la dirección del local
     * @param localizacion Parámetro que define la localización del local
     * */
    public Local(int identificador, int area, String direccion, String localizacion) {
        super(identificador, area, direccion);
        this.localizacion = localizacion;
    }

    /*
     * Metodo getter para la localización
     * @return Localización del local
     * */
    public String getLocalizacion() { return localizacion; }

    /*
     * Metodo abstracto que calcula el precio de compra del local
     * @return Precio de compra calculado para el local
     * */
    @Override
    public abstract double calcularPrecioCompra();

    /*
     * Metodo que devuelve una representación en String del local
     * @return Cadena de texto con la información del local
     * */
    @Override
    public String toString() {
        return super.toString() + String.format(", Localización: %s", localizacion);
    }
}
