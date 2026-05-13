/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import modelo.Estudiante;
import modelo.GestorArchivo;

/**
 *
 * @author samue
 */


public class Controlador {

    private GestorArchivo gestor;

    public Controlador() {

        gestor = new GestorArchivo();
    }

    public GestorArchivo getGestor() {

        return gestor;
    }

    public boolean registrar(
            int codigo,
            String nombre,
            double desarrollo,
            double matematica) {

        if (codigo <= 21000) {

            return false;
        }

        if (gestor.buscarEstudiante(codigo) != null) {

            return false;
        }

        Estudiante e =
                new Estudiante(
                        codigo,
                        nombre,
                        desarrollo,
                        matematica);

        gestor.agregarEstudiante(e);

        return true;
    }

    public Estudiante consultar(int codigo) {

        return gestor.buscarEstudiante(codigo);
    }

    public boolean actualizar(
            int codigo,
            String nombre,
            double desarrollo,
            double matematica) {

        Estudiante e =
                gestor.buscarEstudiante(codigo);

        if (e != null) {

            e.setNombre(nombre);

            e.setNotaDesarrollo(desarrollo);

            e.setNotaMatematica(matematica);

            gestor.guardarDatos();

            return true;
        }

        return false;
    }

    public boolean eliminar(int codigo) {

        return gestor.eliminarEstudiante(codigo);
    }
}
