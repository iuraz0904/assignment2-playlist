public class Main {
    public static void main(String[] args) {
        System.out.println("1. Artists and Songs");
        Artist artist1 = new Artist("Daite Tank (!)", "punk rock", 2011);
        Artist artist2 = new Artist("John Michael Howell", "indie pop", 2019);

        Song s1 = new Song("Iskander", artist1, 210);
        Song s2 = new Song("Morning", artist1, 185);
        Song s3 = new Song("Fairy", artist2, 240);
        Song s4 = new Song("The Book", artist2, 195);

        Artist invalidArtist = new Artist("   ", "", 1850);
        Song invalidSong = new Song(null, null, -50);

        System.out.println("Artist 1: " + artist1);
        System.out.println("Artist 2: " + artist2);
        System.out.println("Invalid Artist: " + invalidArtist);
        System.out.println("Invalid Song: " + invalidSong);

        System.out.println("\n2. Playlists and Shared Song");
        Playlist p1 = new Playlist("Chill Time", 5);
        Playlist p2 = new Playlist("Study", 5);

        p1.add(s1);
        p1.add(s2);
        p1.add(s3); 

        p2.add(s3); 
        p2.add(s4);

        p1.playAll();
        p1.playAll();
        p1.playAll();

        s1.like();
        s1.like();
        s3.like();

        p2.playAll();

        System.out.println("Playlist 1");
        p1.printReport();
        System.out.println("Playlist 2");
        p2.printReport();

        System.out.println("\n3. Proof Shared Song Has Same Plays");
        System.out.println("Plays in Playlist 1 (s3): " + p1.get(2).getPlays());
        System.out.println("Plays in Playlist 2 (s3): " + p2.get(0).getPlays());

        System.out.println("\n4. moveUp, remove, mostPlayed");
        p1.moveUp(2); 
        System.out.println("After moveUp(2) on Playlist 1:");
        p1.printReport();

        Song removed = p1.remove(1);
        System.out.println("Removed song: " + removed);
        System.out.println("After remove(1) on Playlist 1:");
        p1.printReport();

        System.out.println("Most played in Playlist 1: " + p1.mostPlayed());
        System.out.println("Most played in Playlist 2: " + p2.mostPlayed());

        System.out.println("\n5. Proof getSongs() Returns a Copy");
        Song[] copy = p2.getSongs();
        copy[0] = null; // change the copy
        System.out.println("Copy[0] after modification: " + copy[0]);
        System.out.println("Playlist 2 get(0) still intact: " + p2.get(0));
    }
}
