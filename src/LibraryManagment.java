import java.util.Scanner;

// INTERFACE: Playable
interface Playable {
    void play();
}

// ABSTRACT CLASS: Media
abstract class Media {
    protected String title;
    protected int duration; // in seconds

    public Media(String title, int duration) {
        this.title = title;
        this.duration = duration;
    }
    public String getTitle()    { return title; }
    public int getDuration()    { return duration; }
}

// CLASS: Song
class Song extends Media implements Playable {
    public Song(String title, int duration) {
        super(title, duration);
    }
    @Override
    public void play() {
        System.out.println("-----------------------------");
        System.out.println("  [SONG PLAYING]");
        System.out.println("  Title    : " + title);
        System.out.println("  Duration : " + duration + " seconds");
        System.out.println("  Note     : Playing music... Enjoy the melody!");
        System.out.println("-----------------------------");
    }
}

// CLASS: Video
class Video extends Media implements Playable {
    public Video(String title, int duration) {
        super(title, duration);
    }
    @Override
    public void play() {
        System.out.println("=============================");
        System.out.println("  [VIDEO PLAYING]");
        System.out.println("  Title    : " + title);
        System.out.println("  Duration : " + duration + " seconds");
        System.out.println("  Note     : Streaming video... Sit back and watch!");
        System.out.println("=============================");
    }
}

// MAIN CLASS

public class LibraryManagment {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Playable[] library = new Playable[4];

        // Song 1
        System.out.println("--- Enter details for Song 1 ---");
        System.out.print("Song Title   : ");
        String s1Title = sc.nextLine();
        System.out.print("Duration (seconds): ");
        int s1Duration = Integer.parseInt(sc.nextLine().trim());
        library[0] = new Song(s1Title, s1Duration);

        // Song 2
        System.out.println("\n--- Enter details for Song 2 ---");
        System.out.print("Song Title   : ");
        String s2Title = sc.nextLine();
        System.out.print("Duration (seconds): ");
        int s2Duration = Integer.parseInt(sc.nextLine().trim());
        library[1] = new Song(s2Title, s2Duration);

        // Video 1
        System.out.println("\n--- Enter details for Video 1 ---");
        System.out.print("Video Title  : ");
        String v1Title = sc.nextLine();
        System.out.print("Duration (seconds): ");
        int v1Duration = Integer.parseInt(sc.nextLine().trim());
        library[2] = new Video(v1Title, v1Duration);

        // Video 2
        System.out.println("\n--- Enter details for Video 2 ---");
        System.out.print("Video Title  : ");
        String v2Title = sc.nextLine();
        System.out.print("Duration (seconds): ");
        int v2Duration = Integer.parseInt(sc.nextLine().trim());
        library[3] = new Video(v2Title, v2Duration);

        // Polymorphism Demo
        System.out.println("\nNOW PLAYING - ALL MEDIA IN LIBRARY\n");
        for (Playable item : library) {
            item.play();
            System.out.println();
        }
        sc.close();
    }
}

