# Dial Romania Radio Add-ons

Catalog comunitar de posturi radio din România, organizat pe categorii și pregătit
pentru extindere cu posturi noi.

## Conținut
- `radio/catalog/stations.json` – catalogul central al posturilor.
- `radio/catalog/categories.json` – categoriile disponibile.
- `radio/manifest.json` – metadatele catalogului.
- `radio/addons/station-template.json` – șablon pentru adăugarea unui post.
- `schemas/stations.schema.json` – schemă de referință.
- `tools/validate_catalog.py` – verifică ID-urile, categoriile și URL-urile.
- `.github/workflows/validate.yml` – verificare automată la fiecare push/PR.

## Starea catalogului
Pachetul inițial include 45 de nume de posturi identificate în liste publice,
dar URL-urile stream nu sunt completate automat. Câmpurile `stream_url` și
`website_url` sunt `null` până la verificarea unei surse oficiale. Nu sunt
inventate adrese de streaming.

`verification: pending` înseamnă că datele tehnice ale postului trebuie verificate.
Un post poate fi marcat `verified` numai după confirmarea stream-ului.

## Cum adaugi un post nou
1. Deschide `radio/catalog/stations.json`.
2. Adaugă un obiect nou în lista `stations`, folosind `radio/addons/station-template.json`.
3. Folosește un ID unic, cu litere mici și cratime.
4. Alege una sau mai multe categorii existente din `radio/catalog/categories.json`.
5. Completează stream-ul numai cu URL-ul oficial verificat.
6. Salvează și verifică fila **Actions** după încărcare.

## Categorii
Pop & Hituri, Rock, Dance & Electronic, Manele & Petrecere, Populară & Etno,
Știri & Talk, Religioase, Regionale & Locale, Jazz & Clasică și Altele.

## Compatibilitate cu Dial
Acesta este un catalog separat. Repository-ul Dial nu documentează în prezent
un mecanism oficial de încărcare a add-on-urilor externe. Prin urmare, acest pachet
pregătește datele și structura; integrarea efectivă în aplicația Dial necesită
un adaptor sau o modificare compatibilă în aplicația principală.

## Surse și drepturi
Numele posturilor sunt folosite pentru identificarea serviciilor radio. Acest proiect
nu găzduiește și nu retransmite conținut audio și nu include logo-uri sau artwork
preluate de la terți. Respectă condițiile fiecărui post și folosește doar stream-uri
publicate oficial ori autorizate.
Surse de documentare: https://myradioonline.ro/ și paginile oficiale ale posturilor.
