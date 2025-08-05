package com.aluracursos.radioalura.principal;
import com.aluracursos.radioalura.modelos.*;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Cancion miCancion = new Cancion();
        miCancion.setTitulo("Forever");
        miCancion.setCantante("kiss");

        Podcast miPodcast = new Podcast();
        miPodcast.setPresentador("Gabriel Aguilar");
        miPodcast.setTitulo("Cafe.Tech");

        for (int i = 0; i < 15000; i++) {
            miCancion.meGusta();
        }
        for (int i = 0; i < 2000; i++) {
            miCancion.reproduce();
        }

        for (int i = 0; i < 100; i++) {
            miPodcast.meGusta();
        }
        for (int i = 0; i < 8000; i++) {
            miPodcast.reproduce();
        }

        System.out.println("Total de reproducciones "+miCancion.getTotalDeReproducciones());
        System.out.println("Total de Me Gusta "+miCancion.getTotalDeMeGusta());

        MisFavoritos favoritos = new MisFavoritos();
        favoritos.adicione(miCancion);
        favoritos.adicione(miPodcast);
    }
}