package com.aluracursos.radioalura.modelos;

public class Cancion extends Audio{

    // Añadimos atributos de la instancia Cancion
    private String album;
    private String cantante;
    private String genero;

    // Sobre-escribimos el metodo getClasificacion que se encuentra en el la cklase madre
    @Override
    public int getClasificacion() {
        if (getTotalDeMeGusta() > 5000) {
            return 8;
        } else {
            return 4;
        }
    }

    // Añadimos getters y setters de los atributos de la clase hija
    public String getAlbum() {
        return album;
    }

    public void setAlbum(String album) {
        this.album = album;
    }

    public String getCantante() {
        return cantante;
    }

    public void setCantante(String cantante) {
        this.cantante = cantante;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }
}
