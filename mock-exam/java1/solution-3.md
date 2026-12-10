# Aufgabe 3 (32 Punkte)

## Klasse _TrackDetails_

```java
public class TrackDetails { // 0,5

    private final int bpm; // 0,5
    private final int durationInSeconds; // 0,5

    public TrackDetails(int bpm, int durationInSeconds) { // 0,5
        this.bpm = bpm; // 0,5
        this.durationInSeconds = durationInSeconds; // 0,5
    } // 1,5

    public int getBpm() { // 0,5
        return bpm; // 0,5
    } // 1

    public int getDurationInSeconds() { // 0,5
        return durationInSeconds; // 0,5
    } // 1

} // 5
```

## Klasse _DjSet_

```java
public class DjSet { // 0,5

    private final String name; // 0,5
    private final List<Track> tracks; // 0,5

    public DjSet(String name) { // 0,5
        this.name = name; // 0,5
        this.tracks = new ArrayList<>(); // 0,5
    } // 1,5

    public String getName() { // 0,5
        return name; // 0,5
    } // 1

    public List<Track> getTracks() { // 0,5
        return tracks; // 0,5
    } // 1

    public void addTrack(Track track) { // 0,5
        tracks.add(track); // 0,5
    } // 1

    public List<Track> getTracksByStyle(TrackStyle style) { // 0,5
        List<Track> result = new ArrayList<>(); // 0,5
        for (Track track : tracks) { // 1
            if (track.getStyle() == style) { // 1
                result.add(track); // 0,5
            }
        }
        return result; // 0,5
    } // 4

    public double getAverageBpm() { // 0,5
        if (tracks.size() == 0) { // 1
            return 0; // 0,5
        }
        int sum = 0; // 0,5
        for (Track track : tracks) { // 1
            TrackDetails details = track.getDetails(); // 0,5
            sum += details.getBpm(); // 1
        }
        return (double) sum / tracks.size(); // 1,5
    } // 6,5

    @Override
    public String toString() { // 0,5
        return name + " (" + tracks.size() + " Tracks): " + tracks; // 1
    } // 1,5

} // 18
```

## Klasse _MainClass_

```java
public class MainClass { // 0,5

    public static void main(String[] args) { // 0,5
        DjSet djSet = new DjSet("Trance Classics"); // 0,5

        Track track1 = new Track("Sandstorm", "Darude",
                TrackStyle.UPLIFTING_TRANCE); // 0,5
        TrackDetails details1 = new TrackDetails(136, 225); // 0,5
        track1.setDetails(details1); // 0,5

        Track track2 = new Track("Adagio for Strings", "Tiësto",
                TrackStyle.UPLIFTING_TRANCE); // 0,5
        TrackDetails details2 = new TrackDetails(138, 420); // 0,5
        track2.setDetails(details2); // 0,5

        Track track3 = new Track("Children", "Robert Miles",
                TrackStyle.DREAM_TRANCE); // 0,5
        TrackDetails details3 = new TrackDetails(136, 237); // 0,5
        track3.setDetails(details3); // 0,5

        djSet.addTrack(track1); // 0,5
        djSet.addTrack(track2); // 0,5
        djSet.addTrack(track3); // 0,5

        System.out.println(djSet.getTracksByStyle(TrackStyle.UPLIFTING_TRANCE)); // 1
        System.out.println(djSet.getAverageBpm()); // 0,5
    } // 8,5

} // 9
```
