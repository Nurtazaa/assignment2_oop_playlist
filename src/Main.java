public class Main {
    public static void main(String[] args) {
        Artist a1 = new Artist("Aru Nova", "pop", 2018);
        Artist a2 = new Artist("The Neighbourhood", "alt", 2011);
        Artist invalidArtist = new Artist("  ", null, 1800);

        Song s1 = new Song("Night Drive", a1, 185);
        Song s2 = new Song("Nurtaza", a1, 210);
        Song s3 = new Song("Softcore", a2, 206);
        Song s4 = new Song("Reflections", a2, 240);
        Song invalidSong = new Song("", null, 9999);

        System.out.println("Invalid artist: " + invalidArtist);
        System.out.println("Invalid song: " + invalidSong);

        Playlist p1 = new Playlist("Morning", 10);
        Playlist p2 = new Playlist("Shared", 10);

        p1.add(s1);
        p1.add(s2);
        p1.add(s3);
        p1.add(s4);

        p2.add(s3); // общий объект песни между двумя плейлистами
        p2.add(s1);

        p1.playAll();
        p1.playAll();
        p1.playAll();

        s1.like();
        s2.like();
        s2.like();
        s3.like();

        p1.printReport();
        p2.printReport();

        System.out.println("Shared song plays in p1: " + p1.get(2).getPlays()
                + ", in p2: " + p2.get(0).getPlays());

        p1.moveUp(2);
        System.out.println("After moveUp(2) in p1, index 1 is: " + p1.get(1).getTitle());

        Song removed = p1.remove(3);
        System.out.println("Removed from p1: " + (removed != null ? removed.getTitle() : "null"));

        Song top = p1.mostPlayed();
        System.out.println("Most played in p1: " + (top != null ? top.getTitle() : "null"));

        Song[] snapshot = p1.getSongs();
        Song originalFirst = p1.get(0);
        snapshot[0] = null;
        System.out.println("Copy check -> playlist[0] still: " + p1.get(0).getTitle()
                + " (same ref: " + (p1.get(0) == originalFirst) + ")");
    }
}