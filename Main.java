import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        MusicPlayer player = new MusicPlayer();

        ArrayList<Song> library = new ArrayList<>();
        library.add(new Song("Shape of You", "Ed Sheeran", "Divide"));
        library.add(new Song("Believer", "Imagine Dragons", "Evolve"));
        library.add(new Song("Levitating", "Dua Lipa", "Future Nostalgia"));

        Playlist playlist = new Playlist("My Playlist");

        while (true) {
            System.out.println("\n--- MUSIC PLAYER ---");
            System.out.println("1. View Music Library");
            System.out.println("2. Play Song");
            System.out.println("3. Pause");
            System.out.println("4. Stop");
            System.out.println("5. Add Song to Playlist");
            System.out.println("6. View Playlist");
            System.out.println("7. Increase Volume");
            System.out.println("8. Decrease Volume");
            System.out.println("9. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    for (int i = 0; i < library.size(); i++) {
                        System.out.println((i + 1) + ". " + library.get(i));
                    }
                    break;

                case 2:
                    System.out.print("Enter song number: ");
                    int songNo = sc.nextInt();
                    if (songNo > 0 && songNo <= library.size()) {
                        player.play(library.get(songNo - 1));
                    } else {
                        System.out.println("Invalid selection.");
                    }
                    break;

                case 3:
                    player.pause();
                    break;

                case 4:
                    player.stop();
                    break;

                case 5:
                    System.out.print("Enter song number to add: ");
                    int addNo = sc.nextInt();
                    if (addNo > 0 && addNo <= library.size()) {
                        playlist.addSong(library.get(addNo - 1));
                    }
                    break;

                case 6:
                    System.out.println("Playlist: " + playlist.getName());
                    playlist.showSongs();
                    break;

                case 7:
                    player.increaseVolume();
                    break;

                case 8:
                    player.decreaseVolume();
                    break;

                case 9:
                    System.out.println("Exiting Music Player.");
                    System.exit(0);

                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}
