import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class ArchivoAlumno {

    public static boolean existeArchivo(String nombreArchivo) {
        File archivo = new File(nombreArchivo);
        return archivo.exists() && archivo.isFile();
    }

    public static void mostrarArchivoOriginal(String nombreArchivo) {
        try {
            BufferedReader lector = new BufferedReader(new FileReader(nombreArchivo));

            String linea;

            System.out.println("\nContenido original del archivo:");
            System.out.println("--------------------------------");

            while ((linea = lector.readLine()) != null) {
                System.out.println(linea);
            }

            lector.close();

        } catch (IOException e) {
            System.out.println("Error: No se pudo abrir el archivo.");
            System.out.println("Verifica que el archivo exista y que el nombre este bien escrito.");
        }
    }

    public static ListaEnlazada cargarArchivoALista(String nombreArchivo) {
        ListaEnlazada lista = new ListaEnlazada();

        try {
            BufferedReader lector = new BufferedReader(new FileReader(nombreArchivo));

            String linea;

            System.out.println("\nSimulacion de carga de datos:");
            System.out.println("-----------------------------");

            while ((linea = lector.readLine()) != null) {
                if (linea.trim().isEmpty()) {
                    continue;
                }

                String[] partes = linea.split(",");

                int carnet = Integer.parseInt(partes[0].trim());
                String nombre = partes[1].trim();
                String codigoCurso = partes[2].trim();
                String seccion = partes[3].trim();
                double nota = Double.parseDouble(partes[4].trim());

                Alumno alumno = new Alumno(carnet, nombre, codigoCurso, seccion, nota);

                System.out.println("\nLeyendo registro:");
                System.out.println(linea);

                System.out.println("Insertando en lista...");
                lista.insertarFinal(alumno);

                System.out.println("Registro agregado correctamente.");
            }

            lector.close();

        } catch (IOException e) {
            System.out.println("Error: No se pudo abrir el archivo.");
        } catch (Exception e) {
            System.out.println("Error al procesar el archivo.");
            System.out.println("Revisa que los datos tengan el formato correcto.");
        }

        return lista;
    }
}