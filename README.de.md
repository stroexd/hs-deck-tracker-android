# HS Deck Tracker für Android

[![Android CI](https://github.com/stroexd/hs-deck-tracker-android/actions/workflows/android.yml/badge.svg)](https://github.com/stroexd/hs-deck-tracker-android/actions/workflows/android.yml)
![Android 8.0+](https://img.shields.io/badge/Android-8.0%2B-3DDC84?logo=android&logoColor=white)
![Kotlin](https://img.shields.io/badge/Kotlin-2.1-7F52FF?logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-Material%203-4285F4?logo=jetpackcompose&logoColor=white)
[![License: GPL v3](https://img.shields.io/badge/License-GPLv3-blue.svg)](LICENSE)

[English](README.md) · **Deutsch**

Deck-Tracker, Deck-Datenbank und Sammlungsverwaltung für Hearthstone – **komplett auf dem Handy**,
inspiriert von HSReplay.net und HearthPwn.

Die App trackt deine Partien, während du Hearthstone auf demselben Gerät spielst. Sie liest den Bildschirm per
Texterkennung auf dem Gerät – **ohne Root, ohne Shizuku, ohne PC und ohne Hilfs-App**.

**[Installieren](#installation)** – als APK, aus dem eigenen F-Droid-Repository oder mit Obtainium.

<img src="docs/overlay.png" alt="Das Overlay: was noch im Deck ist, und die gespielten Karten des Gegners mit dem vorhergesagten Deck" width="440">

Das Overlay während der Partie: was noch im Deck ist, und was der Gegner gespielt hat samt vermutetem Deck.

| Eigene Decks | Fehlende Karten | Meta-Decks | Sammlung | Statistik |
|---|---|---|---|---|
| <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/2.png" alt="Deckliste mit Staubkosten und Siegrate" width="150"> | <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/3.png" alt="Deck mit fehlenden Karten" width="150"> | <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/4.png" alt="Meta-Decks von HSReplay" width="150"> | <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/5.png" alt="Sammlungsfortschritt" width="150"> | <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/6.png" alt="Siegrate und Matchups" width="150"> |

## Highlights

- **Automatisches Tracking** – Spielstart, beide Klassen, Mulligan und gezogene Karten, dein Deck, die gespielten
  Karten des Gegners, Züge und Ergebnis werden am Bildschirm erkannt. Ein Overlay zeigt, was noch im Deck ist und
  welches Deck der Gegner vermutlich spielt.
- **„Welche Decks kann ich bauen?“** – Sammlung direkt aus Hearthstone synchronisieren und für jedes Deck fehlende
  Karten und Arkanstaub-Kosten sehen: eigene Decks, Meta-Decks und beliebige Deck-Codes.
- **Meta-Decks** von HSReplay.net mit Siegquoten, filterbar nach Rangbereich und Zeitraum, sortierbar nach Staubkosten.
- **Match-History & Statistik** – jede Partie mit Zugverlauf, Matchups, Serien, am Zug vs. Münze.
- **Spricht die Sprache deines Spiels** – App und Kartendaten folgen der Sprache deines Hearthstone-Clients.

## Funktionen

### Automatischer Tracker & Overlay

- **Läuft im Hintergrund (Android 11+):** einmal einrichten, dann einfach Hearthstone öffnen – das Overlay erscheint,
  Partien werden getrackt und samt Ergebnis gespeichert, ohne Knopf und ohne Bildschirmfreigabe-Abfrage. Dafür nutzt
  die App ihre eigene Bedienungshilfe, die nur erkennt, welche App vorne ist, und nur Screenshots macht, solange
  Hearthstone vorne ist.
- Ohne sie: **Spielen & tracken** antippen und die Bildschirmfreigabe einmal pro Sitzung erlauben.
- Die Texterkennung läuft **auf dem Gerät** (ML Kit, für Russisch PaddleOCR) – kein Bildschirmfoto verlässt das Handy.
  - Spielstart am Versus-Bildschirm bzw. beim Mulligan – der Tracker startet von selbst.
  - **Beide Klassen** werden von den Namensschildern gelesen.
  - **Starthand** inkl. ausgetauschter Karten, danach jede gezogene Karte.
  - **Dein Deck** wird aus den ersten Karten erkannt (zuerst eigene Decks, sonst Meta-Decks der passenden Klasse).
  - **Gegner:** im gegnerischen Zug eingeblendete Karten (nur Karten, die seine Klasse spielen darf) plus Meta-Deck-Vorhersage.
  - Nur echte Kartennamen zählen – Namen im Kartentext, Sprechblasen und „Entdecken“-Auswahl werden ignoriert.
  - Züge, am Zug/Münze und Ergebnis – die Partie landet automatisch in der Match-History.
- **Akkuschonend:** Aufnahme nur im Takt (Partie ca. 2 Bilder/s, Menü alle 1,5 s), dazwischen ist die Aufnahme
  abgekoppelt; unveränderte Bilder sparen sich die Texterkennung; Pause bei ausgeschaltetem Bildschirm oder im
  Hochformat; im Stromsparmodus bzw. bei Überhitzung automatisch langsamer.
- **Das Overlay sitzt im leeren Rand neben dem Spielfeld** und verdeckt so auf breiten Handys keine Karten: Die Größe
  richtet sich nach dem Bildschirm, Kamera und abgerundete Ecken bleiben frei, und beim Ziehen rastet es am linken
  oder rechten Rand ein. Es lässt sich zur Blase minimieren, und jede Erkennung lässt sich per Antippen korrigieren.

### Sammlung & Herstellen
- **Aus Hearthstone synchronisieren:** Sammlung im Spiel öffnen und durchblättern – die App liest Kartennamen und
  Anzahl vom Bildschirm. Im Spiel nach Set filtern, um nur neue Karten zu synchronisieren; Karten, an denen du nicht
  vorbeiblätterst, behalten ihre Anzahl. Nachdrucke mit gleichem Namen werden zuerst der kostenlosen Kernset- bzw.
  Standard-Version zugeordnet.
- **Packungen und Herstellen aktualisieren sie automatisch**, solange die Erkennung läuft: Karten aus geöffneten
  Packungen (einzeln oder die Zusammenfassung nach vielen Packungen) kommen dazu und werden als neu, weiteres Exemplar
  oder Duplikat markiert; hergestellte Karten kommen dazu, entzauberte werden entfernt – inklusive Staub. Nach
  „Überzählige Karten entzaubern“ fragt das Overlay nach, bevor die Extras entfernt werden, und jede Änderung lässt sich
  im Overlay rückgängig machen.
- Oder die Sammlung als Datei hochladen bzw. einfügen:
  - HSReplay-Sammlungs-JSON: `{"collection": {"<dbfId>": [normal, golden, diamant, signatur]}, "dust": 1234}`
  - JSON-Listen/-Maps mit dbfId, Karten-ID (`CS2_029`) oder Kartenname und Anzahl
  - CSV/Tabellen mit oder ohne Kopfzeile (`Name;Anzahl;Golden`, `dbfId,count,golden` …)
  - Freitext, eine Karte pro Zeile (`2x Feuerball`, `CS2_029 2`, `Leeroy Jenkins`)
- Staubkosten jedes Decks, Filter „Sofort baubar“ und „Mit meinem Staub“, günstigste Meta-Decks für deine Sammlung
- Lohnende Herstellungen: Karten, die die meisten beliebten Meta-Decks vervollständigen
- Set-Fortschritt, Staub zum Vervollständigen, Staub durch Entzaubern überzähliger Karten
- Karten einzeln pflegen oder ganze Sets/Decks als besessen markieren; Export als JSON (HSReplay-Format) oder CSV

### Decks
- Deck-Codes importieren – mehrere auf einmal oder per „Teilen“ aus anderen Apps
- Deckbauer mit Suche, Mana-/Klassen-/Formatprüfung, Manakurve und Staubwert
- Deck-Code direkt in Hearthstone einfügen; Sideboards (E.T.C., Zilliax) werden unterstützt

### Kartendatenbank
- Alle sammelbaren Karten mit Bildern, Suche nach Name, Text, Stamm oder Schlüsselwort
- Filter nach Format, Klasse, Mana, Seltenheit, Typ, Set und Besitz
- **Neue Sets kommen von selbst:** Die App prüft beim Start und bei jedem Tracking-Start, ob es einen neuen
  Spiel-Build gibt, und lädt die neuen Karten sofort. Set-Namen stammen aus Hearthstones eigenen Texten in deiner
  Sprache, und Standard folgt jeder Rotation – erkannt an den Sets, die aktuelle Standard-Decks spielen; brandneue
  Sets zählen sofort als Standard. Einzelne Sets lassen sich in den Einstellungen weiterhin umschalten.

### Match-History & Statistik
- Partien nach Tagen gruppiert, Volltextsuche (Deck, Archetyp, Gegnerkarte, Notiz) und Filter
- Je Partie: Ergebnis, Decks, vermutetes Meta-Deck des Gegners, Reihenfolge, Züge, Dauer, Gegnerkarten,
  eigene gezogene Karten und **Zugverlauf**
- Partien bearbeiten, löschen, teilen oder als CSV exportieren
- Siegquote gesamt, pro Deck und pro Gegnerklasse, am Zug vs. Münze, Serien und Verlaufsdiagramm
- Backup und Wiederherstellung aller Daten als eine JSON-Datei

## Sprachen

Die App folgt der **Sprache deines Hearthstone-Clients**: Sie wird während einer Partie am Bildschirmtext erkannt
und für Kartendaten und App verwendet. Bis dahin gilt die Gerätesprache. In den Einstellungen lässt sich die Sprache
auch fest wählen.

| | Oberfläche | Kartendaten | Automatische Erkennung |
|---|:-:|:-:|:-:|
| Deutsch, Englisch | ✓ | ✓ | ✓ |
| Französisch, Spanisch, Italienisch, Polnisch, Portugiesisch, Russisch | Englisch | ✓ | ✓ |
| Koreanisch, Japanisch, Chinesisch, Thai | Englisch | ✓ | – |

Lateinische Schrift liest ML Kit, Russisch die Modelle von PaddleOCR. Einen russischen Client erkennt die Texterkennung
nicht von selbst: Ist das Handy nicht auf Russisch eingestellt, Russisch einmal in den Einstellungen wählen.
Übersetzungen der Oberfläche sind willkommen – alle Texte liegen in `app/src/main/res/values*/strings.xml`.

## Installation

<p>
  <a href="https://github.com/stroexd/hs-deck-tracker-android/releases/latest/download/hs-deck-tracker.apk"><img src="https://img.shields.io/github/v/release/stroexd/hs-deck-tracker-android?label=APK&logo=github&style=for-the-badge" alt="APK herunterladen" height="40"></a>
  <a href="https://github.com/stroexd/hs-deck-tracker-android/tree/fdroid"><img src="https://img.shields.io/badge/F--Droid-repository-1976D2?logo=fdroid&logoColor=white&style=for-the-badge" alt="F-Droid-Repository" height="40"></a>
  <a href="https://apps.obtainium.imranr.dev/redirect?r=obtainium://app/%7B%22id%22%3A%22com.stroexd.hsdecktracker%22%2C%22url%22%3A%22https%3A%2F%2Fgithub.com%2Fstroexd%2Fhs-deck-tracker-android%22%2C%22author%22%3A%22stroexd%22%2C%22name%22%3A%22HS%20Deck%20Tracker%22%7D"><img src="docs/badges/obtainium.png" alt="Bei Obtainium holen" height="40"></a>
</p>

Dieselbe signierte APK gibt es auf drei Wegen – einen aussuchen:

| | So geht's | Updates |
|---|---|---|
| **GitHub** | [APK herunterladen](https://github.com/stroexd/hs-deck-tracker-android/releases/latest/download/hs-deck-tracker.apk) auf dem Handy und öffnen (dem Browser das Installieren von Apps erlauben) | die App aktualisiert sich selbst (Einstellungen → Über) |
| **F-Droid-Repository** | In F-Droid, Droid-ify oder Neo Store: Einstellungen → Paketquellen → + und `https://raw.githubusercontent.com/stroexd/hs-deck-tracker-android/fdroid/repo` hinzufügen – oder den QR-Code unten scannen | über den App-Store |
| **Obtainium** | [Zu Obtainium hinzufügen](https://apps.obtainium.imranr.dev/redirect?r=obtainium://app/%7B%22id%22%3A%22com.stroexd.hsdecktracker%22%2C%22url%22%3A%22https%3A%2F%2Fgithub.com%2Fstroexd%2Fhs-deck-tracker-android%22%2C%22author%22%3A%22stroexd%22%2C%22name%22%3A%22HS%20Deck%20Tracker%22%7D) – installiert direkt aus den GitHub-Releases | über Obtainium |

<img src="https://raw.githubusercontent.com/stroexd/hs-deck-tracker-android/fdroid/repo/index.png" alt="QR-Code des F-Droid-Repositorys" width="160" align="right">

Fingerabdruck des F-Droid-Repositorys (SHA-256): `0213F88492126999BD836A7E112387F59921BB6FEF20F4B2038C7268809066A0`

Benötigt Android 8.0 oder neuer (Hintergrund-Tracking: Android 11). Fürs Hintergrund-Tracking in der App auf
**Einrichten** tippen und unter Bedienungshilfen „HS Deck Tracker“ einschalten. Ist der Eintrag ausgegraut
(„eingeschränkte Einstellung“, meist nach der Installation über den Browser): App-Info → ⋮ → **Eingeschränkte
Einstellungen zulassen**, dann erneut versuchen.

Updates: Die App schaut zweimal am Tag im WLAN nach neuen GitHub-Releases und installiert sie selbst, nie während einer
Partie. Ab Android 12 ohne Rückfrage, sobald sie Updates installieren darf (Einstellungen → Über); auf älteren
Versionen fragt eine Benachrichtigung. Über F-Droid oder Obtainium installiert? Dann lässt sich das abschalten.

## Feedback

Eine Karte wird nicht erkannt, etwas ist kaputt oder du hast eine Idee? [Problem melden](https://github.com/stroexd/hs-deck-tracker-android/issues/new?template=problem.yml) oder
[Idee teilen](https://github.com/stroexd/hs-deck-tracker-android/issues/new?template=idea.yml) – auch aus der App unter Einstellungen → Über. Deutsch oder Englisch, beides passt. Bei
Erkennungsproblemen helfen ein Screenshot oder eine Diagnose-Aufzeichnung am meisten (Einstellungen → Diagnose
aufzeichnen, danach Diagnose teilen).

## Datenschutz

Vollständige Richtlinie (Englisch): [PRIVACY.md](PRIVACY.md).

- Die Bedienungshilfe liest nur, welche App vorne ist, und macht nur Screenshots, solange Hearthstone vorne ist;
  Inhalte anderer Apps liest sie nie.
- Bildschirminhalte werden **nur auf dem Gerät** verarbeitet und nicht gespeichert – außer im Diagnose-Modus, der
  erkannte Texte und einige verkleinerte Bildschirmfotos lokal ablegt, bis du sie teilst oder löschst.
- Netzwerkzugriffe gibt es nur für Kartendaten und -bilder (HearthstoneJSON), Set-Namen (HearthSims Kopie der
  Spieltexte), Meta-Statistiken (HSReplay.net oder eine selbst eingetragene URL) und App-Updates (GitHub-Releases).
  Kein Konto, keine Analyse, kein Tracking.

## Entwicklung

```bash
./gradlew :core:test            # Unit-Tests der plattformunabhängigen Kernlogik
./gradlew :app:assembleGithubDebug    # Debug-APK
```

Das APK enthält nur ARM-Bibliotheken. Für einen x86_64-Emulator mit `-Pabis=x86_64` bauen; die Erkennung braucht
Hearthstone und damit ein echtes Gerät.

| Modul | Inhalt |
|---|---|
| `core/` | Reines Kotlin/JVM: Deck-Code-Codec, Kartendatenbank, Sammlungs-Import, Staubkosten, Meta-Parser, Gegner-Vorhersage, Statistik, Datenhaltung, die Zustandsmaschine der Bildschirmerkennung und die PaddleOCR-Pipeline (`vision/`) |
| `app/` | Android-App: Jetpack Compose + Material 3, Overlay, Bildschirmaufnahme (Bildschirmfreigabe oder Screenshots der Bedienungshilfe) und Texterkennung (ML Kit, ONNX Runtime) |

Die Erkennungslogik liegt in `core` und wird ohne Gerät getestet. Mit aktivierter Diagnose zeichnet die App eine
Sitzung auf (erkannter Text je Bild); diese lässt sich am Rechner erneut abspielen:

```bash
HS_DIAG_DIR=<Sitzungsordner> HS_CARDS_DIR=<Ordner mit cards.enUS.json / cards.deDE.json> ./gradlew :core:test --tests '*DiagnosticsReplay*'
```

## Lizenz

HS Deck Tracker ist freie Software unter der [GNU General Public License v3.0](LICENSE).

Releases baut GitHub Actions, siehe [docs/RELEASING.md](docs/RELEASING.md).

## Quellen & Hinweis

Kartendaten und -bilder: [HearthstoneJSON](https://hearthstonejson.com) von HearthSim; Set-Namen und Menütexte:
[HearthSim/hsdata](https://github.com/HearthSim/hsdata).
Meta-Statistiken: [HSReplay.net](https://hsreplay.net) (inoffizielle Nutzung der öffentlichen Website-Schnittstelle).
Russische Texterkennung: PP-OCRv5-Modelle von [PaddleOCR](https://github.com/PaddlePaddle/PaddleOCR) (Apache-2.0),
umgewandelt von `scripts/ocr-models.sh`, ausgeführt mit [ONNX Runtime](https://onnxruntime.ai) (MIT).

Inoffizielles Fan-Projekt, nicht mit Blizzard Entertainment, HSReplay.net, HearthSim oder HearthPwn verbunden oder
von ihnen unterstützt. Hearthstone® ist eine eingetragene Marke von Blizzard Entertainment, Inc.
