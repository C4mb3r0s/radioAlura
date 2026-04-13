package com.aluracursos.radioalura.principal;
import com.aluracursos.radioalura.modelos.Cancion;
import com.aluracursos.radioalura.modelos.MisFavoritos;
import com.aluracursos.radioalura.modelos.Podcast;

public class Principal {
    public static void main(String[] args) {

        // Creamos una nueva instancia de la clase de cancion
        Cancion miCancion = new Cancion();
        miCancion.setTitulo("Forever");
        miCancion.setCantante("Kiss");

        // Creamos una nueva instancia de la clase de Podcast
        Podcast miPodcats = new Podcast();
        miPodcats.setPresentador("Gabriela Aguilar");
        miPodcats.setTitulo("Cafe.Tech");

        // Añadimos los megusta y reproducciones de la instancia de Cancion
        for (int i = 0; i < 100; i++) {
            miCancion.meGusta();
        }
        for (int i = 0; i < 2000; i++) {
           miCancion.reproduce();
        }

        // Añadimos los megusta y reproducciones de la instancia de Podcast
        for (int i = 0; i < 100; i++) {
            miPodcats.meGusta();
        }
        for (int i = 0; i < 8000; i++) {
            miPodcats.reproduce();
        }

        // Imprimimos el total de las reproducciones de la isntancia de Cancion
        System.out.println("Total de reproducciones: "+ miCancion.getTotalDeReproducciones());
        System.out.println("Total de me gustas: " + miCancion.getTotalDeMeGusta());

        // Imprimimos el podcast favorito del usuario al igual que la canción favorita
        MisFavoritos favoritos = new MisFavoritos();
        favoritos.adiciona(miPodcats);
        favoritos.adiciona(miCancion);
    }
}
