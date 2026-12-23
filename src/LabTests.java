public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS " + name);
        } else {
            failed++;
            System.out.println("FAIL " + name);
        }
    }

    public static void main(String[] args) {
        Artist a1 = new Artist("Daite Tank (!)", "punk rock", 2011);
        check("Normal: Artist valid debutYear", a1.getDebutYear() == 2011);

        Song s1 = new Song("Iskander", a1, 210);
        Song s2 = new Song("Morning", a1, 185);
        s1.play();
        s1.play();
        s1.like();
        check("Normal: Song plays and likes", s1.getPlays() == 2 && s1.getLikes() == 1);

        Playlist p1 = new Playlist("Chill", 3);
        p1.add(s1);
        p1.add(s2);
        p1.moveUp(1);
        check("Normal: moveUp swaps songs", p1.get(0) == s2 && p1.get(1) == s1);

        Playlist p2 = new Playlist("Study", 2);
        p2.add(s1);
        p2.playAll();
        check("Normal: shared song plays sync", p1.get(1).getPlays() == p2.get(0).getPlays());

        Artist minYear = new Artist("Old", "rock", 1900);
        Artist maxYear = new Artist("New", "pop", 2026);
        check("Boundary: debutYear 1900 and 2026 valid",
                minYear.getDebutYear() == 1900 && maxYear.getDebutYear() == 2026);

        Playlist full = new Playlist("Full", 2);
        full.add(s1);
        full.add(s2);
        check("Boundary: cannot add to full playlist", !full.add(new Song("Extra", a1, 100)));

        Song removed = p1.remove(0);
        check("Boundary: remove shifts left", removed == s2 && p1.get(0) == s1);

        Artist invalidArtist = new Artist("   ", "", 1850);
        check("Invalid: artist year 1850 -> 0", invalidArtist.getDebutYear() == 0);

        Song invalidSong = new Song(null, null, -50);
        check("Invalid: negative song duration fixed", invalidSong.getSeconds() >= 0);

        Song[] copy = p2.getSongs();
        copy[0] = null;
        check("Invalid: mutating getSongs() copy does not break playlist", p2.get(0) != null);

        System.out.println("\nSummary: " + passed + " passed, " + failed + " failed");
    }
}