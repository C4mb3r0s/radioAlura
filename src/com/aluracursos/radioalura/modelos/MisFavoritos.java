package com.aluracursos.radioalura.modelos;

public class MisFavoritos {

    // Creaos un coportamiento para las instancias de la clase madre Audio para determinar la cancion y podcast favorito
    // del usuario
   public void adiciona(Audio audio){
       if (audio.getClasificacion() >= 8){
           System.out.println(audio.getTitulo() + " Es uno de los favoritos del momento");
       }else{
           System.out.println(audio.getTitulo() + " También es uno de los favoritos");
       }
   }
}
