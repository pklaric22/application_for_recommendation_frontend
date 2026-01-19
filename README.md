# Movie Tracking Application

Ovaj projekt razvijen je u sklopu kolegija **Teorija baza podataka**.  
Radi se o mobilnoj Android aplikaciji koja korisnicima omogućuje pregled filmova, označavanje filmova kao pogledanih, lajkanje filmova te praćenje i upravljanje prijateljima.

Aplikacija koristi **klijent–server arhitekturu**:
- **Frontend**: Android aplikacija (Kotlin, Android Studio)
- **Backend**: REST API (Python, Flask)

---

## Arhitektura sustava

- Android aplikacija komunicira s backendom putem REST API-ja
- Backend obrađuje zahtjeve, upravlja poslovnom logikom i pristupa bazama podataka
- Podaci se razmjenjuju u **JSON** formatu

---

## Frontend – Android aplikacija

### Tehnologije
- Kotlin
- Android Studio
- Android SDK
- REST (HTTP)

---

### Preduvjeti
- Instaliran **Android Studio** (preporučena verzija: Arctic Fox ili novija)
- Instaliran **Android SDK**
- Android emulator ili fizički uređaj (Android 8.0 ili noviji)

---

### Pokretanje aplikacije

1. **Klonirati repozitorij**
   ```bash
   git clone https://github.com/USERNAME/REPO_NAME.git
```
```

#### 2. Otvoriti projekt u Android Studiu

- Pokrenuti Android Studio

- Odabrati Open

- Otvoriti mapu frontend/ (ili root projekta ako je Android aplikacija u rootu)

- Gradle sinkronizacija

- Android Studio će automatski pokrenuti Gradle Sync

#### Ako se ne pokrene ručno:
   ```bash
File → Sync Project with Gradle Files
```

- Postavljanje URL-a backend servera

- U datoteci koja definira API konfiguraciju (npr. Constants.kt ili ApiService.kt) postaviti:
```bash
c- onst val BASE_URL = "http://10.0.2.2:5000/"

10.0.2.2 je posebna adresa za pristup localhostu s Android emulatora
```
- Pokretanje aplikacije

- Odabrati emulator ili fizički uređaj

#### Kliknuti Run
