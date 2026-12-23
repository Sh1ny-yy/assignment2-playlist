public class Main {
    public static void main(String[] args) {
        Artist a1 = new Artist("And One", "Bodypop", 2006);
        Artist a2 = new Artist("I Monster", "Electronic", 2003);

        Song s1 = new Song("Military Fashion Show", a1, 268);
        Song s2 = new Song("Wounds", a1, 235);
        Song s3 = new Song("Daydream In Blue", a2, 201);
        Song s4 = new Song("Aishat", a2, 200);

        System.out.println("Artists:");
        System.out.println(a1);
        System.out.println(a2);

        System.out.println("\nInvalid data:");
        Artist badArtist = new Artist(null, "", 1800);
        Song badSong = new Song("", null, -10);

        System.out.println(badArtist);
        System.out.println(badSong);

        Playlist p1 = new Playlist("Favorites", 5);
        Playlist p2 = new Playlist("Classic", 4);

        p1.add(s1);
        p1.add(s2);
        p1.add(s3);
        p1.add(s4);

        p2.add(s1);
        p2.add(s3);

        p1.playAll();
        p1.playAll();
        p2.playAll();

        s1.like();
        s1.like();
        s2.like();
        s3.like();

        System.out.println("\nPlaylists:");
        p1.printReport();
        p2.printReport();

        System.out.println("\nShared song:");
        System.out.println("Favorites plays: " + p1.get(0).getPlays());
        System.out.println("Classic plays: " + p2.get(0).getPlays());
        System.out.println("Same object: " + (p1.get(0) == p2.get(0)));

        System.out.println("\nAfter moveUp:");
        p1.moveUp(1);
        p1.printReport();

        System.out.println("\nAfter remove:");
        System.out.println("Removed: " + p1.remove(2));
        p1.printReport();

        System.out.println("\nMost played:");
        System.out.println(p1.mostPlayed());

        System.out.println("\nArray copy:");
        Song[] copy = p1.getSongs();
        copy[0] = null;

        System.out.println("Copy first song: " + copy[0]);
        System.out.println("Original first song: " + p1.get(0));
    }
}
