// Archivo: Main.java
package org.example;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class Main {
    static Contenido contenido;
    static ArrayList<Contenido> datos = new ArrayList<Contenido>();
    static BufferedReader leer = new BufferedReader(new InputStreamReader(System.in));

    static void nuevaPelicula() throws IOException {
        System.out.print("Titulo: "); String t = leer.readLine();
        System.out.print("Género: "); String g = leer.readLine();
        System.out.print("Duración (min): "); int d = Integer.parseInt(leer.readLine());
        System.out.print("Director: "); String dir = leer.readLine();

        contenido = new Pelicula(t, g, d, dir);
        datos.add(contenido);
        System.out.println("¡Película registrada con éxito!");
    }

    static void nuevaSerie() throws IOException {
        System.out.print("Titulo: "); String t = leer.readLine();
        System.out.print("Género: "); String g = leer.readLine();
        System.out.print("Duración prom. por episodio (min): "); int d = Integer.parseInt(leer.readLine());
        System.out.print("Número de temporadas: "); int temp = Integer.parseInt(leer.readLine());
        System.out.print("Número total de episodios: "); int epi = Integer.parseInt(leer.readLine());

        contenido = new Serie(t, g, d, temp, epi);git init

        datos.add(contenido);
        System.out.println("¡Serie registrada con éxito!");
    }

    static void nuevoPodcast() throws IOException {
        System.out.print("Titulo: "); String t = leer.readLine();
        System.out.print("Genero: "); String g = leer.readLine();
        System.out.print("Duración (min): "); int d = Integer.parseInt(leer.readLine());
        System.out.print("Presentador: "); String pres = leer.readLine();

        contenido = new Podcast(t, g, d, pres);
        datos.add(contenido);
        System.out.println("¡Podcast registrado con éxito!");
    }

    static void mostrarTipos() {
        System.out.println("\n--- TIPOS DE CONTENIDOS INGRESADOS ---");
        for (Contenido c : datos) {
            System.out.println("Contenido: " + c.getTitulo() + " | Tipo: " + c.obtenerTipoContenido());
        }
    }

    static void mostrarTiemposTotales() {
        System.out.println("\n--- TIEMPOS TOTALES DE REPRODUCCIÓN ---");
        for (Contenido c : datos) {
            System.out.println("\"" + c.getTitulo() + "\" requiere un tiempo total de: " + c.obtenerTiempoTotal() + " min.");
        }
    }

    static void mostrarEpisodiosSeries() {
        System.out.println("\n--- NUMERO DE EPISODIOS (SOLO SERIES) ---");
        for (Contenido c : datos) {
            if (c instanceof Serie) {
                Serie s = (Serie) c;
                System.out.println("Serie: " + s.getTitulo() + " | Total de Episodios: " + s.getNumeroEpisodios());
            }
        }
    }

    static void mostrarDatosGenerales() {
        System.out.println("\n--- DATOS GENERALES (CLASE PADRE) ---");
        for (Contenido c : datos) {
            System.out.println(c.obtenerDatosGenerales());
        }
    }

    static void mostrarDatosParticulares() {
        System.out.println("\n--- DATOS PARTICULARES (CLASES HIJAS) ---");
        for (Contenido c : datos) {
            System.out.println("\"" + c.getTitulo() + "\" (" + c.obtenerTipoContenido() + "): " + c.obtenerDatosParticulares());
        }
    }

    public static void main(String[] args) throws IOException {
        int opcion = 0;

        while (opcion != 9) {
            System.out.println("\n========== PLATAFORMA MULTIMEDIA SELECCIÓN ==========");
            System.out.println("1. Registrar Pelicula");
            System.out.println("2. Registrar Serie");
            System.out.println("3. Registrar Podcast");
            System.out.println("4. Ver exclusivamente el TIPO de contenido ingresado");
            System.out.println("5. Ver TIEMPO TOTAL de reproducción");
            System.out.println("6. Ver NÚMERO DE EPISODIOS de las series");
            System.out.println("7. Ver DATOS GENERALES (Clase Padre)");
            System.out.println("8. Ver DATOS PARTICULARES (Clases Hijas)");
            System.out.println("9. Salir");
            System.out.print("Elige una opción: ");

            try {
                opcion = Integer.parseInt(leer.readLine());
            } catch (NumberFormatException e) {
                opcion = 0;
            }

            switch (opcion) {
                case 1: nuevaPelicula(); break;
                case 2: nuevaSerie(); break;
                case 3: nuevoPodcast(); break;
                case 4: mostrarTipos(); break;
                case 5: mostrarTiemposTotales(); break;
                case 6: mostrarEpisodiosSeries(); break;
                case 7: mostrarDatosGenerales(); break;
                case 8: mostrarDatosParticulares(); break;
                case 9: System.out.println("¡Regresa pronto!"); break;
                default: System.out.println("Opción no válida"); break;
            }
        }
    }
}