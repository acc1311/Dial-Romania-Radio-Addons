# Dial integration notes (Radio Online)

This folder contains a small Kotlin drop-in for adding a "Radio Online (Romania)" section to Dial.

## 1) Model
- `OnlineRadio.kt` defines `OnlineRadioStation` and `OnlineRadioCatalog` (kotlinx.serialization).

## 2) Data source
- `RomaniaRadioProvider.kt` fetches `stations/romania.json` from this repo (raw GitHub URL).
- Alternative: bundle `stations/romania.json` as an app asset and load it offline.

## 3) UI wiring (suggested)
- Add a "Radio Online" entry in the Library/Home navigation (similar to Podcasts).
- Screen: list stations (logo, name, genres). Optional search/filter by genre.
- On click: start playback using the station `streamUrl` as a live stream item.

## 4) Playback mapping
Map a station to the app's existing playable model. Example (conceptual):

```kotlin
fun OnlineRadioStation.asPlayable() = Song(
    videoId = "radio:$id",          // synthetic stable id
    title = name,
    artist = "Live Radio",
    thumbnailUrl = logo,
    durationText = "LIVE",
    localUri = streamUrl,           // or a dedicated streamUrl field if the player supports it
)
```

Important: live radio has no duration/seek. The player UI should hide seek and show "LIVE".
For HLS (`.m3u8`) ensure Media3/ExoPlayer HLS module is enabled.

## 5) Where to hook in Dial source
Look for existing podcast/RSS handling (`RssFeed`, Podcasts UI) and mirror it:
- data: `shared/src/.../data/`
- ui: `sharedUi/src/.../ui/`

This keeps the feature consistent with Dial's existing "Podcasts & RSS" model.
