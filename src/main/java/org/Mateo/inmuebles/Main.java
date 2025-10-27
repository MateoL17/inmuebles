package org.Mateo.inmuebles;

/*
 * Author: Mateo Lasso
 * Fecha: 26-10-2025
 * Versión: 1.0
 * Descripción: Esta clase denominada Main es la clase principal que contiene el método main
 *              para ejecutar el sistema de gestión de inmuebles.
 * */

public class Main {
    /*
     * Metodo principal que ejecuta el sistema de gestión de inmuebles
     * @param args Argumentos de línea de comandos
     * */

    public static void main(String[] args) {
        System.out.println("- Sistema de Gestión de Inmuebles -");

        CasaRural casaRural = new CasaRural(1, 150, "Calle San Jose", 3, 2, 2, 50, 1200);
        CasaConjuntoCerrado casaCerrada = new CasaConjuntoCerrado(2, 200, "Conjunto Buena Vista Norte", 4, 3, 2, true, true, 500000);
        DepartamentoFamiliar deptoFamiliar = new DepartamentoFamiliar(3, 80, "Av. 6 de diciembre", 2, 1, 300000);
        LocalComercial local = new LocalComercial(4, 100, "Centro Comercial El Recreo", "Interno", "EL Recreo");

        // Mostrar información
        System.out.println("\n--- INMUEBLES REGISTRADOS ---");
        System.out.println(casaRural);
        System.out.println("\n" + casaCerrada);
        System.out.println("\n" + deptoFamiliar);
        System.out.println("\n" + local);

        // Calcular precios
        System.out.println("\n--- PRECIOS DE COMPRA ---");
        System.out.println("Casa Rural: $" + casaRural.calcularPrecioCompra());
        System.out.println("Casa Conjunto Cerrado: $" + casaCerrada.calcularPrecioCompra());
        System.out.println("Departamento Familiar: $" + deptoFamiliar.calcularPrecioCompra());
        System.out.println("Local Comercial: $" + local.calcularPrecioCompra());
    }
}
