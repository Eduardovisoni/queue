package umg.edu.gt;

public class SpotifyApp {

    public static void main(String[] args) {

        System.out.println("[LOG] Starting playlist...");

        SpotifyPlayer player = new SpotifyPlayer();

        // ==============================
        // HIGH PRIORITY (1)
        // ==============================
        player.addSong(new Song("High 1", "Artist HP", 7, 1));
        player.addSong(new Song("High 2", "Artist HP", 9, 1));
        player.addSong(new Song("High 3", "Artist HP", 6, 1));

        // ==============================
        // NORMAL PRIORITY (2)
        // ==============================
        player.addSong(new Song("Normal 1", "Artist NP", 12, 2));
        player.addSong(new Song("Normal 2", "Artist NP", 8, 2));
        player.addSong(new Song("Normal 3", "Artist NP", 10, 2));
        player.addSong(new Song("Normal 4", "Artist NP", 15, 2));

        player.playAll();

        System.out.println("[LOG] Playlist finished.");

        // Evidencia: historial final (sin destruirlo)
        player.printHistory();
    }
}