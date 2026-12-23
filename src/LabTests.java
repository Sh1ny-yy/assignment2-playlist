public class LabTests {
    private static int passed = 0, failed = 0;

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
        Artist a = new Artist("And One", "Bodypop", 2006);
        Song s = new Song("Military Fashion Show", a, 268);
        Playlist p = new Playlist("Favorites", 5);

        check("Artist name", a.getName().equals("And One"));
        check("Song duration", s.duration().equals("4:28"));
        check("Add song", p.add(s));

        Artist first = new Artist("Artist", "pop", 1900);
        Song shortSong = new Song("Short", a, 1);
        Playlist big = new Playlist("Big", 100);

        check("Minimum year", first.getDebutYear() == 1900);
        check("Minimum duration", shortSong.getSeconds() == 1);
        check("Maximum capacity", big.getCapacity() == 100);

        Artist badArtist = new Artist(null, "", 1800);

        check("Invalid name", badArtist.getName().equals("Unknown artist"));
        check("Null song", !p.add(null));
        check("Invalid index", p.get(-1) == null);

        Song[] copy = p.getSongs();
        copy[0] = null;

        check("Array copy", p.get(0) == s);

        System.out.println("\nPassed: " + passed);
        System.out.println("Failed: " + failed);
    }
}

