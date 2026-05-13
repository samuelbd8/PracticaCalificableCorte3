/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author samue
 */


public class Estudiante implements IEvaluable {

    private int codigo;
    private String nombre;
    private double notaDesarrollo;
    private double notaMatematica;

    public Estudiante(
            int codigo,
            String nombre,
            double notaDesarrollo,
            double notaMatematica) {

        this.codigo = codigo;
        this.nombre = nombre;
        this.notaDesarrollo = notaDesarrollo;
        this.notaMatematica = notaMatematica;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public double getNotaDesarrollo() {
        return notaDesarrollo;
    }

    public double getNotaMatematica() {
        return notaMatematica;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setNotaDesarrollo(
            double notaDesarrollo) {

        this.notaDesarrollo =
                notaDesarrollo;
    }

    public void setNotaMatematica(
            double notaMatematica) {

        this.notaMatematica =
                notaMatematica;
    }

    @Override
    public double calcularDefinitivo() {

        return (notaDesarrollo * 0.6)
                + (notaMatematica * 0.4);
    }

    @Override
    public String obtenerEstadoAprobacion() {

        if (calcularDefinitivo() >= 3.5) {

            return "SI APRUEBA";
        }

        return "NO APRUEBA";
    }

    @Override
    public String toString() {

        return codigo
                + ";"
                + nombre
                + ";"
                + notaDesarrollo
                + ";"
                + notaMatematica;
    }
}