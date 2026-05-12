package br.net.venson;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Playlist playlist = new Playlist();
        playlist.addSong("Song 1 (Ending Credits)", "audio/song1.wav");
        playlist.addSong("Song 2 (Level 1)", "audio/song2.wav");
        playlist.addSong("Song 3 (Level 2)", "audio/song3.wav");
        playlist.addSong("Song 4 (Level 3)", "audio/song4.wav");
        playlist.addSong("Song 5 (Title Screen)", "audio/song5.wav");

        // Marcando algumas músicas como favoritas
        playlist.getSong(0).setFavorite(true); // Song 1
        playlist.getSong(2).setFavorite(true); // Song 3
        playlist.getSong(4).setFavorite(true); // Song 5

        PlaylistIterator iterator = playlist.createShuffleIterator();
        Player player = new Player(iterator);

        Scanner sc = new Scanner(System.in);
        System.out.println("\n=== PLAYER DE MÚSICA ===");
        System.out.println("Comandos: play, next, previous, stop, favorites, normal, shuffle, exit");
        System.out.println("Total de músicas: " + playlist.getTotalSongs());

        while (true) {
            String cmd = sc.nextLine().toLowerCase().trim();

            switch (cmd) {
                case "play":
                    player.play();
                    break;
                case "next":
                    player.next();
                    break;
                case "previous":
                    player.previous();
                    break;
                case "stop":
                    player.stop();
                    break;
                case "favorites":
                    player.stop();
                    FavoritesIterator favIterator = (FavoritesIterator) playlist.createFavoritesIterator();
                    if (favIterator.getFavoritesCount() > 0) {
                        System.out.println("\n*** Modo: FAVORITAS ***");
                        System.out.println("Músicas favoritas: " + favIterator.getFavoritesCount());
                        iterator = favIterator;
                        player = new Player(iterator);
                    } else {
                        System.out.println("Nenhuma música marcada como favorita!");
                    }
                    break;
                case "normal":
                    player.stop();
                    System.out.println("\n*** Modo: NORMAL ***");
                    iterator = playlist.createNormalIterator();
                    player = new Player(iterator);
                    break;
                case "shuffle":
                    player.stop();
                    System.out.println("\n*** Modo: ALEATÓRIO ***");
                    iterator = playlist.createShuffleIterator();
                    player = new Player(iterator);
                    break;
                case "exit":
                    player.stop();
                    sc.close();
                    System.out.println("Encerrando...");
                    return;
                default:
                    System.out.println("Comando inválido! Use: play, next, previous, stop, favorites, normal, shuffle, exit");
            }
        }
    }
}
