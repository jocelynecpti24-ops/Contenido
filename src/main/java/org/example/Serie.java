// Archivo: Serie.java
package org.example;
public class Serie extends Contenido {
    private int numeroTemporadas;
    private int numeroEpisodios;

    public Serie() {}

    public Serie(String titulo, String genero, int duracion, int numeroTemporadas, int numeroEpisodios) {
        super(titulo, genero, duracion);
        setNumeroTemporadas(numeroTemporadas);
        setNumeroEpisodios(numeroEpisodios);
    }

    @Override
    public String obtenerTipoContenido() { return "Serie"; }

    @Override
    public int obtenerTiempoTotal() { return getDuracion() * getNumeroEpisodios(); }

    @Override
    public String obtenerDatosParticulares() {
        return "Temporadas: " + getNumeroTemporadas() + " | Episodios: " + getNumeroEpisodios();
    }

    public int getNumeroTemporadas() { return numeroTemporadas; }
    public void setNumeroTemporadas(int numeroTemporadas) { this.numeroTemporadas = numeroTemporadas; }
    public int getNumeroEpisodios() { return numeroEpisodios; }
    public void setNumeroEpisodios(int numeroEpisodios) { this.numeroEpisodios = numeroEpisodios; }
}