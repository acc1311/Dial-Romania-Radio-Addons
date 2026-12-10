# Dial Radio Romania Addon

Addon / station pack pentru [Dial](https://github.com/shteeeb/Dial) care adauga optiunea **Radio Online (Romania)** cu posturi preluate din catalogul [myradioonline.ro](https://myradioonline.ro/).

> Proiect neoficial. Nu este afiliat cu Dial, MyRadioOnline, sau posturile de radio listate.

## Ce contine

- `stations/romania.json` - catalogul de posturi (nume, stream URL, logo, site, genuri, sursa).
- `stations/romania.m3u` - playlist M3U (import rapid in playere compatibile).
- `scripts/validate_streams.ps1` - verificare rapida a stream-urilor.
- `dial-integration/` - cod Kotlin (drop-in) pentru integrare directa in Dial (sursa).
- `README.md` - acest fisier.

## Posturi incluse (v2)

Include **Digi 24 FM** (obligatoriu) + alte posturi nationale/regionale, printre care:

Radio ZU, Kiss FM, Europa FM, Digi FM, **Digi 24 FM**, ProFM, Virgin Radio Romania, Rock FM, Magic FM, Radio Romania Actualitati, Radio Romania Cultural, Radio Romania Muzical, Radio Romania International 1, Bucuresti FM, Radio Cluj, Radio Iasi, Radio Resita, Radio Timisoara, Radio Oltenia Craiova, Antena Satelor, Radio Vacanta, Radio Guerrilla, Dance FM, One FM, Vibe FM, Radio Impuls, Radio Trinitas, Radio Popular, Radio Taraf, Smart Radio, National FM, Radio Manele.

Sursele paginilor sunt din `https://myradioonline.ro/<slug>`.

## Cum il folosesti ca addon (station pack)

Acest repo poate fi publicat pe GitHub si folosit ca sursa de date:

- Raw JSON: `https://raw.githubusercontent.com/acc1311/dial-radio-romania-addon/main/stations/romania.json`
- Raw M3U: `https://raw.githubusercontent.com/acc1311/dial-radio-romania-addon/main/stations/romania.m3u`

Dial (sau orice client) poate descarca JSON-ul si afisa lista de posturi.

## Integrare in Dial (optiune Radio Online)

Dial este un client Kotlin Multiplatform (Android/Desktop). Integrarea recomandata:

1. Adauga un model `OnlineRadioStation`.
2. Adauga un provider `RomaniaRadioProvider` care citeste `stations/romania.json` (din assets sau remote).
3. Adauga o sectiune UI "Radio Online" (tab/sectiune in Library/Home) care listeaza posturile.
4. La click, reda `streamUrl` prin playerul existent (ExoPlayer/Media3 pe Android, VLC/engine pe desktop) ca stream live (fara durata).

Vezi `dial-integration/` pentru un schelet Kotlin.

### Nota tehnica

- Stream-urile sunt endpoint-uri publice ale posturilor (AAC/MP3/HLS). Unele necesita GET (nu raspund la HEAD) sau au token/query dinamic; catalogul foloseste endpoint-uri stabile unde a fost posibil.
- Pentru HLS (`.m3u8`) playerul trebuie sa suporte HLS.
- Metadatele "now playing" depind de stream/server (ICY metadata / HLS timed metadata) si pot fi adaugate ulterior.
- Unele stream-uri pot fi geo/blocate pe anumite retele; verificarea se face cu `scripts/validate_streams.ps1`.

## Actualizare / validare

```powershell
powershell -ExecutionPolicy Bypass -File .\scripts\validate_streams.ps1
```

## Publicare pe GitHub

```bash
git init
git add .
git commit -m "Add Dial Romania online radio station pack"
git branch -M main
git remote add origin https://github.com/acc1311/dial-radio-romania-addon.git
git push -u origin main
```

## Licenta

MIT (pentru codul si catalogul din acest repo). Logo-urile/brandurile posturilor apartin proprietarilor lor.
