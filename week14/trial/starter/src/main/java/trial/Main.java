package trial;

import java.util.List;

// Given. Do not change this class. When your classes are finished, the output must match the paper.
public class Main {
    public static void main(String[] args) {
        Playlist playlist = new Playlist();
        try {
            playlist.add(new Song("Summer Rain", "The Owls", 215));
            playlist.add(new Song("Night Train", "Mila Stone", 340));
            playlist.add(new Song("Slow River", "The Owls", 290));
            playlist.add(new Song("Blue Door", "Mila Stone", 185));
            playlist.add(new Song("Stay Awake", "Kiro", 340));
            System.out.println("Added twice? " + playlist.add(new Song("Blue Door", "Mila Stone", 185)));
            playlist.add(new Song("Silence", "Nobody", 0));
            System.out.println("This line is never printed");
        } catch (InvalidSongException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Songs: " + playlist.size() + ", seconds: " + playlist.totalSeconds());
        System.out.println("By The Owls: " + playlist.titlesBy("the owls"));
        System.out.println("Longest: " + playlist.longest().map(Song::title).orElse("none"));
        System.out.println("Per artist: " + playlist.songsPerArtist());

        PartyMixer shortMix = new PartyMixer(new ShortSongs(250));
        System.out.println("Short mix: " + titles(shortMix.mix(playlist)) + ", " + shortMix.mixSeconds(playlist) + " seconds");
        PartyMixer milaMix = new PartyMixer(new ByArtist("MILA STONE"));
        System.out.println("Mila mix: " + titles(milaMix.mix(playlist)));
        PartyMixer sMix = new PartyMixer(song -> song.title().startsWith("S"));
        System.out.println("S mix: " + titles(sMix.mix(playlist)));
    }

    private static List<String> titles(List<Song> songs) {
        return songs.stream().map(Song::title).toList();
    }
}
