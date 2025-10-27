package org.Mateo.inmuebles;

/*
 * Author: Mateo Lasso
 * Fecha: 26-10-2025
 * Versión: 1.0
 * Descripción: Esta clase denominada LocalComercial es una subclase de Local que representa
 *              un local comercial dentro de un centro comercial.
 * */

public class LocalComercial extends Local {
    private String centroComercial;

    /*
     * Metodo constructor
     * @param identificador Parámetro que define el identificador del local comercial
     * @param area Parámetro que define el área del local comercial
     * @param direccion Parámetro que define la dirección del local comercial
     * @param localizacion Parámetro que define la localización del local comercial
     * @param centroComercial Parámetro que define el centro comercial donde se encuentra el local
     * */
    public LocalComercial(int identificador, int area, String direccion, String localizacion, String centroComercial) {
        super(identificador, area, direccion, localizacion);
        this.centroComercial = centroComercial;
    }

    /*
     * Metodo que calcula el precio de compra del local comercial
     * @return Precio de compra calculado para el local comercial
     * */
    @Override
    public double calcularPrecioCompra() {
        return area * 400; // $400 por m²
    }

    /*
     * Metodo getter para el centro comercial
     * @return Nombre del centro comercial
     * */
    public String getCentroComercial() { return centroComercial; }

    /*
     * Metodo que devuelve una representación en String del local comercial
     * @return Cadena de texto con la información del local comercial
     * */
    @Override
    public String toString() {
        return "LOCAL COMERCIAL - " + super.toString() + String.format(", Centro Comercial: %s", centroComercial);
    }
}
