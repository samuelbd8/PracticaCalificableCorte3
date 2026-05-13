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

    private GestorArchivo
            gestorArchivo;

    public Controlador() {

        gestorArchivo =
                new GestorArchivo();
    }

    public boolean registrar(
            int codigo,
            String nombre,
            double desarrollo,
            double matematica) {

        if (gestorArchivo
                .buscarEstudiante(codigo)
                != null) {

            return false;
        }

        Estudiante e =
                new Estudiante(
                        codigo,
                        nombre,
                        desarrollo,
                        matematica);

        gestorArchivo
                .agregarEstudiante(e);

        return true;
    }

    public Estudiante consultar(
            int codigo) {

        return gestorArchivo
                .buscarEstudiante(codigo);
    }

    public boolean actualizar(
            int codigo,
            String nombre,
            double desarrollo,
            double matematica) {

        Estudiante e =
                gestorArchivo
                        .buscarEstudiante(codigo);

        if (e != null) {

            e.setNombre(nombre);

            e.setNotaDesarrollo(
                    desarrollo);

            e.setNotaMatematica(
                    matematica);

            gestorArchivo
                    .guardarDatos();

            return true;
        }

        return false;
    }

    public boolean eliminar(
            int codigo) {

        return gestorArchivo
                .eliminarEstudiante(codigo);
    }

    public GestorArchivo
            getGestorArchivo() {

        return gestorArchivo;
    }
}