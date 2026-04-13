package com.aluracursos.radioalura.modelos;

public class Podcast extends Audio {

    // Añadimos atributos del objeto Podcast
    private String presentador;
    private String descripcion;

    // Sobre escribimos nuevammente el get clasificacion de la clase madre
    @Override
    public int getClasificacion() {
       if (getTotalDeReproducciones() >= 2000){
           return 9;
       }else{
           return 2;
       }
    }

    // Getters and setters of de instancie
    public String getPresentador() {
        return presentador;
    }

    public void setPresentador(String presentador) {
        this.presentador = presentador;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
