import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        String nombreArchivo = "";
        ListaEnlazada lista = new ListaEnlazada();

        boolean archivoEstablecido = false;
        boolean datosCargados = false;

        int opcion = 0;

        do {
            System.out.println("\n========================================");
            System.out.println(" PROYECTO 3 - LISTA ENLAZADA ORDENADA");
            System.out.println("========================================");
            System.out.println("1. Establecer y visualizar archivo original");
            System.out.println("2. Cargar datos a la lista con simulacion");
            System.out.println("3. Visualizar datos ordenados por Nombre");
            System.out.println("4. Visualizar datos ordenados por Carnet");
            System.out.println("5. Visualizar datos ordenados por Nota descendente");
            System.out.println("6. Visualizar nota mas alta y mas baja por seccion");
            System.out.println("7. Visualizar promedio por seccion");
            System.out.println("8. Salir");
            System.out.print("Seleccione una opcion: ");

            try {
                opcion = Integer.parseInt(entrada.nextLine());
            } catch (Exception e) {
                System.out.println("\nDebe ingresar un numero valido.");
                continue;
            }

            switch (opcion) {

                case 1:
                    do {
                        System.out.print("\nIngrese el nombre del archivo: ");
                        nombreArchivo = entrada.nextLine();

                        if (ArchivoAlumno.existeArchivo(nombreArchivo)) {
                            archivoEstablecido = true;
                            ArchivoAlumno.mostrarArchivoOriginal(nombreArchivo);
                        } else {
                            System.out.println("\nEl archivo no existe o el nombre esta mal escrito.");
                            System.out.println("Intente nuevamente. Ejemplo: alumnos.txt");
                        }

                    } while (!archivoEstablecido);

                    break;

                case 2:
                    if (!archivoEstablecido) {
                        System.out.println("\nPrimero debe ingresar y visualizar el archivo en la opcion 1.");
                    } else {
                        lista = ArchivoAlumno.cargarArchivoALista(nombreArchivo);
                        datosCargados = true;

                        System.out.println("\nLista cargada actualmente:");
                        lista.mostrarLista();
                    }
                    break;

                case 3:
                    if (!datosCargados) {
                        System.out.println("\nPrimero debe cargar los datos en la opcion 2.");
                    } else {
                        lista.mostrarOrdenadoPorNombre();
                    }
                    break;

                case 4:
                    if (!datosCargados) {
                        System.out.println("\nPrimero debe cargar los datos en la opcion 2.");
                    } else {
                        lista.mostrarOrdenadoPorCarnet();
                    }
                    break;

                case 5:
                    if (!datosCargados) {
                        System.out.println("\nPrimero debe cargar los datos en la opcion 2.");
                    } else {
                        lista.mostrarOrdenadoPorNotaDescendente();
                    }
                    break;

                case 6:
                    if (!datosCargados) {
                        System.out.println("\nPrimero debe cargar los datos en la opcion 2.");
                    } else {
                        lista.mostrarNotasAltasYBajasPorSeccion();
                    }
                    break;

                case 7:
                    if (!datosCargados) {
                        System.out.println("\nPrimero debe cargar los datos en la opcion 2.");
                    } else {
                        lista.mostrarPromedioPorSeccion();
                    }
                    break;

                case 8:
                    System.out.println("\nSaliendo del programa...");
                    System.out.println("Gracias por utilizar el sistema.");
                    break;

                default:
                    System.out.println("\nOpcion no valida. Intente nuevamente."); 
                    break;
            }

        } while (opcion != 8);

        entrada.close();
    }
}