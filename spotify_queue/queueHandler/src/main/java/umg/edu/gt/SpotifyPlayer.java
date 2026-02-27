package umg.edu.gt;

import umg.edu.gt.Queue;

public class SpotifyPlayer {

    private final Queue<Song> highPriority;
    private final Queue<Song> normalPriority;

    private final Queue<Song> history;

    private static final int PROGRESS_BAR_WIDTH = 20;

    public SpotifyPlayer() {
        this.highPriority = new Queue<>();
        this.normalPriority = new Queue<>();
        this.history = new Queue<>();
    }

    public void addSong(Song song) {
        if (song.getPriority() == 1) {
            highPriority.enqueue(song);
            System.out.println("[LOG] Added to HIGH PRIORITY queue: " + song.getTitle());
        } else {
            normalPriority.enqueue(song);
            System.out.println("[LOG] Added to NORMAL PRIORITY queue: " + song.getTitle());
        }
    }

    public void playAll() {
        while (!highPriority.isEmpty() || !normalPriority.isEmpty()) {
            Song current = nextSong();
            playSong(current);
            history.enqueue(current);
        }
    }

    private Song nextSong() {
        if (!highPriority.isEmpty()) {
            return highPriority.dequeue();
        }
        return normalPriority.dequeue();
    }

    private void playSong(Song song) {
        System.out.println("[LOG] Now playing: " + song);

        for (int sec = 1; sec <= song.getDuration(); sec++) {
            sleepOneSecond();

            String bar = renderProgressBar(sec, song.getDuration(), PROGRESS_BAR_WIDTH);

            System.out.println("[LOG] Playing: "
                    + song.getTitle()
                    + " | "
                    + bar + " "
                    + sec + "s / "
                    + song.getDuration() + "s");
        }

        System.out.println("[LOG] Finished: " + song.getTitle());
    }

    private void sleepOneSecond() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private String renderProgressBar(int currentSec, int totalSec, int width) {
        if (totalSec <= 0) return "[]";

        int filled = (int) Math.round(((double) currentSec / (double) totalSec) * width);
        if (filled < 0) filled = 0;
        if (filled > width) filled = width;

        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < width; i++) {
            sb.append(i < filled ? "#" : "-");
        }
        sb.append("]");
        return sb.toString();
    }

    public void printHistory() {
        System.out.println("[LOG] Playback history:");

        if (history.isEmpty()) {
            System.out.println("[LOG] (empty)");
            return;
        }

        Queue<Song> temp = new Queue<>();

        int index = 1;
        while (!history.isEmpty()) {
            Song s = history.dequeue();
            System.out.println("[LOG] " + index + ". " + s.getTitle() + " - " + s.getArtist());
            temp.enqueue(s);
            index++;
        }

        while (!temp.isEmpty()) {
            history.enqueue(temp.dequeue());
        }
    }
}