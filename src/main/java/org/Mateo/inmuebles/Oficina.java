package org.Mateo.inmuebles;

/*
 * Author: Mateo Lasso
 * Fecha: 26-10-2025
 * Versión: 1.0
 * Descripción: Esta clase denominada Oficina es una subclase de Local que representa
 *              una oficina que puede ser gubernamental o no.
 * */

public class Oficina extends Local {
    private boolean esGubernamental;

    /*
     * Metodo constructor
     * @param identificador Parámetro que define el identificador de la oficina
     * @param area Parámetro que define el área de la oficina
     * @param direccion Parámetro que define la dirección de la oficina
     * @param localizacion Parámetro que define la localización de la oficina
     * @param esGubernamental Parámetro que define si la oficina es gubernamental
     * */
    public Oficina(int identificador, int area, String direccion, String localizacion, boolean esGubernamental) {
        super(identificador, area, direccion, localizacion);
        this.esGubernamental = esGubernamental;
    }

    /*
     * Metodo que calcula el precio de compra de la oficina
     * @return Precio de compra calculado para la oficina
     * */
    @Override
    public double calcularPrecioCompra() {
        return area * 450; // $450 por m²
    }

    /*
     * Metodo getter para verificar si es gubernamental
     * @return Valor booleano que indica si la oficina es gubernamental
     * */
    public boolean isEsGubernamental() { return esGubernamental; }

    /*
     * Metodo que devuelve una representación en String de la oficina
     * @return Cadena de texto con la información de la oficina
     * */
    @Override
    public String toString() {
        return "OFICINA - " + super.toString() + String.format(", Gubernamental: %s", esGubernamental ? "Sí" : "No");
    }
}
