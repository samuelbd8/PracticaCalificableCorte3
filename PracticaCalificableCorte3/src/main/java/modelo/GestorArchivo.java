/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
import java.io.*;
import java.util.ArrayList;
/**
 *
 * @author samue
 */


public class GestorArchivo {

    private final String RUTA_ARCHIVO = "estudiantes.txt";

    private ArrayList<Estudiante> listaEstudiantes;

    public GestorArchivo() {

        listaEstudiantes = new ArrayList<>();

        cargarDatos();
    }

    public ArrayList<Estudiante> getListaEstudiantes() {

        return listaEstudiantes;
    }

    public void agregarEstudiante(Estudiante e) {

        listaEstudiantes.add(e);

        guardarDatos();
    }

    public Estudiante buscarEstudiante(int codigo) {

        for (Estudiante e : listaEstudiantes) {

            if (e.getCodigo() == codigo) {

                return e;
            }
        }

        return null;
    }

    public boolean eliminarEstudiante(int codigo) {

        Estudiante e = buscarEstudiante(codigo);

        if (e != null) {

            listaEstudiantes.remove(e);

            guardarDatos();

            return true;
        }

        return false;
    }

    public void guardarDatos() {

        try {

            BufferedWriter bw =
                    new BufferedWriter(
                            new FileWriter(RUTA_ARCHIVO));

            for (Estudiante e : listaEstudiantes) {

                bw.write(e.toString());

                bw.newLine();
            }

            bw.close();

        } catch (IOException e) {

            System.out.println("Error guardando archivo");
        }
    }

    public void cargarDatos() {

        File archivo = new File(RUTA_ARCHIVO);

        if (!archivo.exists()) {

            return;
        }

        try {

            BufferedReader br =
                    new BufferedReader(
                            new FileReader(RUTA_ARCHIVO));

            String linea;

            while ((linea = br.readLine()) != null) {

                String[] datos = linea.split(";");

                int codigo =
                        Integer.parseInt(datos[0]);

                String nombre = datos[1];

                double notaDesarrollo =
                        Double.parseDouble(datos[2]);

                double notaMatematica =
                        Double.parseDouble(datos[3]);

                Estudiante estudiante =
                        new Estudiante(
                                codigo,
                                nombre,
                                notaDesarrollo,
                                notaMatematica);

                listaEstudiantes.add(estudiante);
            }

            br.close();

        } catch (IOException e) {

            System.out.println("Error cargando archivo");
        }
    }
}
