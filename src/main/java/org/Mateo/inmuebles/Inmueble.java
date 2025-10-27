package org.Mateo.inmuebles;

/*
 * Author: Mateo Lasso
 * Fecha: 25-10-2025
 * Versión: 1.0
 * Descripción: Esta clase abstracta denominada Inmueble es la clase padre donde se heredarán
 *              diferentes variables y métodos abstractos para representar propiedades inmobiliarias.
 * */

public abstract class Inmueble {
    protected int identificador;
    protected int area;
    protected String direccion;

    /*
     * Metodo constructor
     * @param identificador Parámetro que define el identificador del inmueble
     * @param area Parámetro que define el área del inmueble
     * @param direccion Parámetro que define la dirección del inmueble
     * */
    public Inmueble(int identificador, int area, String direccion) {
        this.identificador = identificador;
        this.area = area;
        this.direccion = direccion;
    }

    /*
     * Metodo abstracto que calcula el precio de compra del inmueble
     * @return Precio de compra calculado para el inmueble
     * */
    public abstract double calcularPrecioCompra();

    // Getters
    /*
     * Metodo getter para el identificador
     * @return Identificador del inmueble
     * */
    public int getIdentificador() { return identificador; }

    /*
     * Metodo getter para el área
     * @return Área del inmueble
     * */
    public int getArea() { return area; }

    /*
     * Metodo getter para la dirección
     * @return Dirección del inmueble
     * */
    public String getDireccion() { return direccion; }

    /*
     * Metodo que devuelve una representación en String del inmueble
     * @return Cadena de texto con la información básica del inmueble
     * */
    @Override
    public String toString() {
        return String.format("ID: %d, Área: %d m², Dirección: %s", identificador, area, direccion);
    }
}
