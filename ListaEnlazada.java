public class ListaEnlazada {

    private Nodo cabeza;

    public ListaEnlazada() {
        this.cabeza = null;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }

    public void insertarFinal(Alumno alumno) {
        Nodo nuevo = new Nodo(alumno);

        if (estaVacia()) {
            cabeza = nuevo;
        } else {
            Nodo actual = cabeza;

            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }

            actual.siguiente = nuevo;
        }
    }

    public void mostrarLista() {
        if (estaVacia()) {
            System.out.println("La lista esta vacia.");
            return;
        }

        Nodo actual = cabeza;

        System.out.println("Carnet | Nombre | Curso | Seccion | Nota");
        System.out.println("------------------------------------------");

        while (actual != null) {
            System.out.println(actual.alumno);
            actual = actual.siguiente;
        }
    }

    // =========================================================
    // OPCION 3: ORDEN ASCENDENTE POR NOMBRE
    // =========================================================

    public void mostrarOrdenadoPorNombre() {
        if (estaVacia()) {
            System.out.println("La lista esta vacia.");
            return;
        }

        ListaEnlazada listaOrdenada = new ListaEnlazada();
        Nodo actual = cabeza;

        System.out.println("\nSimulacion de ordenamiento por Nombre:");
        System.out.println("--------------------------------------");

        while (actual != null) {
            System.out.println("Insertando en orden por nombre: " + actual.alumno.getNombre());
            listaOrdenada.insertarOrdenadoPorNombre(actual.alumno);
            actual = actual.siguiente;
        }

        System.out.println("\nDatos ordenados ascendentemente por Nombre:");
        System.out.println("-------------------------------------------");

        listaOrdenada.mostrarAgrupadoPorCursoYSeccion();
    }

    public void insertarOrdenadoPorNombre(Alumno alumno) {
        Nodo nuevo = new Nodo(alumno);

        if (cabeza == null || compararPorGrupoYNombre(alumno, cabeza.alumno) < 0) {
            nuevo.siguiente = cabeza;
            cabeza = nuevo;
        } else {
            Nodo actual = cabeza;

            while (actual.siguiente != null &&
                    compararPorGrupoYNombre(alumno, actual.siguiente.alumno) > 0) {
                actual = actual.siguiente;
            }

            nuevo.siguiente = actual.siguiente;
            actual.siguiente = nuevo;
        }
    }

    private int compararPorGrupoYNombre(Alumno a1, Alumno a2) {
        int comparacionCurso = a1.getCodigoCurso().compareToIgnoreCase(a2.getCodigoCurso());

        if (comparacionCurso != 0) {
            return comparacionCurso;
        }

        int comparacionSeccion = a1.getSeccion().compareToIgnoreCase(a2.getSeccion());

        if (comparacionSeccion != 0) {
            return comparacionSeccion;
        }

        return a1.getNombre().compareToIgnoreCase(a2.getNombre());
    }

    // =========================================================
    // OPCION 4: ORDEN ASCENDENTE POR CARNET
    // =========================================================

    public void mostrarOrdenadoPorCarnet() {
        if (estaVacia()) {
            System.out.println("La lista esta vacia.");
            return;
        }

        ListaEnlazada listaOrdenada = new ListaEnlazada();
        Nodo actual = cabeza;

        System.out.println("\nSimulacion de ordenamiento por Carnet:");
        System.out.println("--------------------------------------");

        while (actual != null) {
            System.out.println("Insertando en orden por carnet: " + actual.alumno.getCarnet());
            listaOrdenada.insertarOrdenadoPorCarnet(actual.alumno);
            actual = actual.siguiente;
        }

        System.out.println("\nDatos ordenados ascendentemente por Carnet:");
        System.out.println("-------------------------------------------");

        listaOrdenada.mostrarAgrupadoPorCursoYSeccion();
    }

    public void insertarOrdenadoPorCarnet(Alumno alumno) {
        Nodo nuevo = new Nodo(alumno);

        if (cabeza == null || compararPorGrupoYCarnet(alumno, cabeza.alumno) < 0) {
            nuevo.siguiente = cabeza;
            cabeza = nuevo;
        } else {
            Nodo actual = cabeza;

            while (actual.siguiente != null &&
                    compararPorGrupoYCarnet(alumno, actual.siguiente.alumno) > 0) {
                actual = actual.siguiente;
            }

            nuevo.siguiente = actual.siguiente;
            actual.siguiente = nuevo;
        }
    }

    private int compararPorGrupoYCarnet(Alumno a1, Alumno a2) {
        int comparacionCurso = a1.getCodigoCurso().compareToIgnoreCase(a2.getCodigoCurso());

        if (comparacionCurso != 0) {
            return comparacionCurso;
        }

        int comparacionSeccion = a1.getSeccion().compareToIgnoreCase(a2.getSeccion());

        if (comparacionSeccion != 0) {
            return comparacionSeccion;
        }

        return Integer.compare(a1.getCarnet(), a2.getCarnet());
    }

    // =========================================================
    // OPCION 5: ORDEN DESCENDENTE POR NOTA
    // =========================================================

    public void mostrarOrdenadoPorNotaDescendente() {
        if (estaVacia()) {
            System.out.println("La lista esta vacia.");
            return;
        }

        ListaEnlazada listaOrdenada = new ListaEnlazada();
        Nodo actual = cabeza;

        System.out.println("\nSimulacion de ordenamiento por Nota descendente:");
        System.out.println("-----------------------------------------------");

        while (actual != null) {
            System.out.println("Insertando en orden por nota: " + actual.alumno.getNombre()
                    + " - " + actual.alumno.getNota());
            listaOrdenada.insertarOrdenadoPorNotaDesc(actual.alumno);
            actual = actual.siguiente;
        }

        System.out.println("\nDatos ordenados descendentemente por Nota:");
        System.out.println("------------------------------------------");
        System.out.println("Nota | Carnet | Nombre | Curso | Seccion");
        System.out.println("------------------------------------------");

        actual = listaOrdenada.cabeza;

        while (actual != null) {
            System.out.println(actual.alumno.getNota()
                    + " | " + actual.alumno.getCarnet()
                    + " | " + actual.alumno.getNombre()
                    + " | " + actual.alumno.getCodigoCurso()
                    + " | " + actual.alumno.getSeccion());

            actual = actual.siguiente;
        }
    }

    public void insertarOrdenadoPorNotaDesc(Alumno alumno) {
        Nodo nuevo = new Nodo(alumno);

        if (cabeza == null || alumno.getNota() > cabeza.alumno.getNota()) {
            nuevo.siguiente = cabeza;
            cabeza = nuevo;
        } else {
            Nodo actual = cabeza;

            while (actual.siguiente != null &&
                    alumno.getNota() <= actual.siguiente.alumno.getNota()) {
                actual = actual.siguiente;
            }

            nuevo.siguiente = actual.siguiente;
            actual.siguiente = nuevo;
        }
    }

    // =========================================================
    // OPCION 6: 5 NOTAS MAS ALTAS Y 5 MAS BAJAS POR SECCION
    // =========================================================

    public void mostrarNotasAltasYBajasPorSeccion() {
        if (estaVacia()) {
            System.out.println("La lista esta vacia.");
            return;
        }

        ListaEnlazada listaPorGrupo = new ListaEnlazada();
        Nodo actual = cabeza;

        while (actual != null) {
            listaPorGrupo.insertarOrdenadoPorGrupo(actual.alumno);
            actual = actual.siguiente;
        }

        actual = listaPorGrupo.cabeza;

        System.out.println("\nNotas mas altas y notas mas bajas por seccion:");
        System.out.println("----------------------------------------------");

        while (actual != null) {
            String cursoActual = actual.alumno.getCodigoCurso();
            String seccionActual = actual.alumno.getSeccion();

            ListaEnlazada grupo = new ListaEnlazada();

            while (actual != null
                    && actual.alumno.getCodigoCurso().equalsIgnoreCase(cursoActual)
                    && actual.alumno.getSeccion().equalsIgnoreCase(seccionActual)) {

                grupo.insertarFinal(actual.alumno);
                actual = actual.siguiente;
            }

            System.out.println("\nCurso: " + cursoActual + " | Seccion: " + seccionActual);

            System.out.println("\n5 notas mas altas:");
            grupo.mostrarTopAltas(5);

            System.out.println("\n5 notas mas bajas:");
            grupo.mostrarTopBajas(5);
        }
    }

    private void mostrarTopAltas(int limite) {
        ListaEnlazada ordenada = new ListaEnlazada();
        Nodo actual = cabeza;

        while (actual != null) {
            ordenada.insertarOrdenadoPorNotaDesc(actual.alumno);
            actual = actual.siguiente;
        }

        actual = ordenada.cabeza;
        int contador = 1;

        while (actual != null && contador <= limite) {
            System.out.println(contador + ". " + actual.alumno.getNombre()
                    + " | Carnet: " + actual.alumno.getCarnet()
                    + " | Nota: " + actual.alumno.getNota());

            contador++;
            actual = actual.siguiente;
        }
    }

    private void mostrarTopBajas(int limite) {
        ListaEnlazada ordenada = new ListaEnlazada();
        Nodo actual = cabeza;

        while (actual != null) {
            ordenada.insertarOrdenadoPorNotaAsc(actual.alumno);
            actual = actual.siguiente;
        }

        actual = ordenada.cabeza;
        int contador = 1;

        while (actual != null && contador <= limite) {
            System.out.println(contador + ". " + actual.alumno.getNombre()
                    + " | Carnet: " + actual.alumno.getCarnet()
                    + " | Nota: " + actual.alumno.getNota());

            contador++;
            actual = actual.siguiente;
        }
    }

    private void insertarOrdenadoPorNotaAsc(Alumno alumno) {
        Nodo nuevo = new Nodo(alumno);

        if (cabeza == null || alumno.getNota() < cabeza.alumno.getNota()) {
            nuevo.siguiente = cabeza;
            cabeza = nuevo;
        } else {
            Nodo actual = cabeza;

            while (actual.siguiente != null &&
                    alumno.getNota() >= actual.siguiente.alumno.getNota()) {
                actual = actual.siguiente;
            }

            nuevo.siguiente = actual.siguiente;
            actual.siguiente = nuevo;
        }
    }

    // =========================================================
    // OPCION 7: PROMEDIO POR SECCION
    // =========================================================

    public void mostrarPromedioPorSeccion() {
        if (estaVacia()) {
            System.out.println("La lista esta vacia.");
            return;
        }

        ListaEnlazada listaPorGrupo = new ListaEnlazada();
        Nodo actual = cabeza;

        while (actual != null) {
            listaPorGrupo.insertarOrdenadoPorGrupo(actual.alumno);
            actual = actual.siguiente;
        }

        actual = listaPorGrupo.cabeza;

        System.out.println("\nPromedio de notas por seccion:");
        System.out.println("------------------------------");

        while (actual != null) {
            String cursoActual = actual.alumno.getCodigoCurso();
            String seccionActual = actual.alumno.getSeccion();

            double suma = 0;
            int cantidad = 0;

            while (actual != null
                    && actual.alumno.getCodigoCurso().equalsIgnoreCase(cursoActual)
                    && actual.alumno.getSeccion().equalsIgnoreCase(seccionActual)) {

                suma += actual.alumno.getNota();
                cantidad++;
                actual = actual.siguiente;
            }

            double promedio = suma / cantidad;

            System.out.println("\nCurso: " + cursoActual + " | Seccion: " + seccionActual);
            System.out.println("Cantidad de alumnos: " + cantidad);
            System.out.println("Promedio: " + String.format("%.2f", promedio));
        }
    }

    // =========================================================
    // METODOS DE APOYO
    // =========================================================

    public void insertarOrdenadoPorGrupo(Alumno alumno) {
        Nodo nuevo = new Nodo(alumno);

        if (cabeza == null || compararSoloGrupo(alumno, cabeza.alumno) < 0) {
            nuevo.siguiente = cabeza;
            cabeza = nuevo;
        } else {
            Nodo actual = cabeza;

            while (actual.siguiente != null &&
                    compararSoloGrupo(alumno, actual.siguiente.alumno) > 0) {
                actual = actual.siguiente;
            }

            nuevo.siguiente = actual.siguiente;
            actual.siguiente = nuevo;
        }
    }

    private int compararSoloGrupo(Alumno a1, Alumno a2) {
        int comparacionCurso = a1.getCodigoCurso().compareToIgnoreCase(a2.getCodigoCurso());

        if (comparacionCurso != 0) {
            return comparacionCurso;
        }

        return a1.getSeccion().compareToIgnoreCase(a2.getSeccion());
    }

    public void mostrarAgrupadoPorCursoYSeccion() {
        if (estaVacia()) {
            System.out.println("La lista esta vacia.");
            return;
        }

        Nodo actual = cabeza;
        String grupoActual = "";

        while (actual != null) {
            String grupo = actual.alumno.getCodigoCurso() + " - " + actual.alumno.getSeccion();

            if (!grupo.equals(grupoActual)) {
                grupoActual = grupo;

                System.out.println("\nCurso: " + actual.alumno.getCodigoCurso()
                        + " | Seccion: " + actual.alumno.getSeccion());

                System.out.println("Carnet | Nombre | Nota");
                System.out.println("----------------------");
            }

            System.out.println(actual.alumno.getCarnet()
                    + " | " + actual.alumno.getNombre()
                    + " | " + actual.alumno.getNota());

            actual = actual.siguiente;
        }
    }
}