// Archivo: Contenido.java
package org.example;
public abstract class Contenido {
    private String titulo;
    private String genero;
    private int duracion;

    public Contenido() {}

    public Contenido(String titulo, String genero, int duracion) {
        setTitulo(titulo);
        setGenero(genero);
        setDuracion(duracion);
    }

    public void reproducir() {
        System.out.println("Reproduciendo: " + getTitulo() + " (" + getGenero() + ") - " + getDuracion() + " min.");
    }

    public abstract String obtenerTipoContenido();

    public int obtenerTiempoTotal() {
        return getDuracion();
    }

    public String obtenerDatosGenerales() {
        return "Titulo: " + getTitulo() + " | Género: " + getGenero() + " | Duración: " + getDuracion() + " min";
    }

    public abstract String obtenerDatosParticulares();

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
    public int getDuracion() { return duracion; }
    public void setDuracion(int duracion) { this.duracion = duracion; }

    @Override
    public String toString() {
        return obtenerDatosGenerales() + " | " + obtenerDatosParticulares();
    }
}