public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("[PASS] " + name);
        } else {
            failed++;
            System.out.println("[FAIL] " + name);
        }
    }

    public static void main(String[] args) {
        // 1-3: Normal cases
        Artist artist = new Artist("Aru Nova", "pop", 2018);
        Song song = new Song("Track", artist, 185);
        Playlist playlist = new Playlist("Mix", 5);
        check("Normal: Artist fields & isActiveIn",
                artist.getName().equals("Aru Nova") && artist.isActiveIn(2026) && !artist.isActiveIn(2017));
        check("Normal: Song duration & likeRate",
                song.duration().equals("3:05") && song.likeRate() == 0.0);
        check("Normal: Playlist add & mostPlayed",
                playlist.add(song) && playlist.mostPlayed() == song);

        // 4-6: Boundary cases
        Artist minYear = new Artist("Old", "jazz", 1900);
        Artist maxYear = new Artist("New", "rock", 2026);
        Playlist minCap = new Playlist("Tiny", 0);
        Playlist maxCap = new Playlist("Huge", 500);
        check("Boundary: debutYear 1900 & 2026",
                minYear.getDebutYear() == 1900 && maxYear.getDebutYear() == 2026);
        check("Boundary: capacity clamp 1..100",
                minCap.getCapacity() == 1 && maxCap.getCapacity() == 100);
        check("Boundary: moveUp(0) is false & no shift",
                !playlist.moveUp(0) && playlist.get(0) == song);

        // 7-9: Invalid cases
        Artist badArtist = new Artist(null, " ", 3000);
        Song badSong = new Song("", null, -5);
        check("Invalid: Artist defaults",
                badArtist.getName().equals("Unknown artist")
                        && badArtist.getGenre().equals("other")
                        && badArtist.getDebutYear() == 0);
        check("Invalid: Song defaults & duration",
                badSong.getArtist().getName().equals("Unknown artist")
                        && badSong.getSeconds() == 0
                        && badSong.duration().equals("-:--"));
        check("Invalid: add null & duplicate rejected",
                !playlist.add(null) && !playlist.add(song));

        // 10-12: Extra checks (like cap, remove without gaps, defensive copy)
        song.play();
        song.play();
        check("Extra: like() capped by plays & likeRate()",
                song.like() && song.like() && !song.like() && song.likeRate() == 1.0);

        Song second = new Song("Second", artist, 120);
        playlist.add(second);
        Song removed = playlist.remove(0);
        check("Extra: remove shifts left & clears gap",
                removed == song && playlist.getCount() == 1 && playlist.get(0) == second);

        Song[] copy = playlist.getSongs();
        copy[0] = null;
        check("Extra: getSongs returns defensive copy",
                playlist.get(0) == second && copy.length == 1);

        System.out.println("Passed: " + passed + ", Failed: " + failed);
    }
}