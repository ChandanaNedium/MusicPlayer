import java.util.*;

// Song Class (Metadata)
class Song {
    String title;
    String artist;
    int duration;

    Song(String title, String artist, int duration) {
        this.title = title;
        this.artist = artist;
        this.duration = duration;
    }

    public String toString() {
        return title + " - " + artist + " (" + duration + " sec)";
    }
}

// Playlist Class
class Playlist {
    String name;
    List<Song> songs = new ArrayList<>();

    Playlist(String name) {
        this.name = name;
    }

    void addSong(Song song) {
        songs.add(song);
        System.out.println("Song added to playlist!");
    }

    void removeSong(int index) {
        if (index >= 0 && index < songs.size()) {
            songs.remove(index);
            System.out.println("Song removed!");
        }
    }

    void showSongs() {
        System.out.println("Playlist: " + name);
        for (int i = 0; i < songs.size(); i++) {
            System.out.println((i + 1) + ". " + songs.get(i));
        }
    }
}

// Main Music Player
public class musicplayer {

    static Scanner sc = new Scanner(System.in);
    static List<Song> library = new ArrayList<>();
    static Playlist playlist;
    static int volume = 50;

    public static void main(String[] args) {

        // Preloaded Songs
        library.add(new Song("Shape of You", "Ed Sheeran", 240));
        library.add(new Song("Believer", "Imagine Dragons", 210));
        library.add(new Song("Perfect", "Ed Sheeran", 230));

        while (true) {
            System.out.println("\n===== MUSIC PLAYER =====");
            System.out.println("1. View Library");
            System.out.println("2. Play Song");
            System.out.println("3. Pause");
            System.out.println("4. Stop");
            System.out.println("5. Create Playlist");
            System.out.println("6. Add Song to Playlist");
            System.out.println("7. View Playlist");
            System.out.println("8. Adjust Volume");
            System.out.println("9. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    showLibrary();
                    break;
                case 2:
                    playSong();
                    break;
                case 3:
                    System.out.println("Music Paused");
                    break;
                case 4:
                    System.out.println("Music Stopped");
                    break;
                case 5:
                    createPlaylist();
                    break;
                case 6:
                    addToPlaylist();
                    break;
                case 7:
                    viewPlaylist();
                    break;
                case 8:
                    adjustVolume();
                    break;
                case 9:
                    System.exit(0);
            }
        }
    }

    static void showLibrary() {
        System.out.println("\n--- Music Library ---");
        for (int i = 0; i < library.size(); i++) {
            System.out.println((i + 1) + ". " + library.get(i));
        }
    }

    static void playSong() {
        showLibrary();
        System.out.print("Select song number: ");
        int num = sc.nextInt();
        System.out.println("Playing: " + library.get(num - 1));
    }

    static void createPlaylist() {
        sc.nextLine();
        System.out.print("Enter Playlist Name: ");
        String name = sc.nextLine();
        playlist = new Playlist(name);
        System.out.println("Playlist Created!");
    }

    static void addToPlaylist() {
        if (playlist == null) {
            System.out.println("Create playlist first!");
            return;
        }

        showLibrary();
        System.out.print("Select song: ");
        int num = sc.nextInt();
        playlist.addSong(library.get(num - 1));
    }

    static void viewPlaylist() {
        if (playlist == null) {
            System.out.println("No playlist available.");
        } else {
            playlist.showSongs();
        }
    }

    static void adjustVolume() {
        System.out.print("Enter volume (0-100): ");
        volume = sc.nextInt();
        System.out.println("Volume set to: " + volume);
    }
}
