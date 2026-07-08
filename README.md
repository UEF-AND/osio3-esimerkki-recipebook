# RecipeBook – esimerkkiprojekti (Osa 3: Resepti)

Tämä on kurssin **Resepti**-osion esimerkkisovellus. Se on tarkoitettu luettavaksi
rinnakkain diojen kanssa: diojen koodinäytöt ovat suoria otteita tämän projektin
tiedostoista. Voit siis lukea saman koodin kokonaisuudessaan täältä ja tutkia
korostettujen kohtien ympäristöä itse.

## Teknologiat
- Kotlin + Jetpack Compose (Material 3)
- Room-tietokanta (Entity / DAO / Database)
- Navigation Compose (lista → reseptin tiedot)

## Rakenne ja vastaavuus dioihin

| Tiedosto | Diat |
|----------|------|
| `data/Recipe.kt` | Tietokanta – Room (entiteetti) |
| `data/RecipeDao.kt` | Tietokanta – Room · Listat & LazyColumn (`Flow`) |
| `data/RecipeDatabase.kt` | Tietokanta – Room (tietokantaluokka + esimerkkidata) |
| `ui/RecipeListScreen.kt` | Listat & LazyColumn (`collectAsState`, `LazyColumn`, `RecipeListItem`, klikkaus) |
| `ui/RecipeDetailScreen.kt` | Navigointi (reseptin tiedot) |
| `MainActivity.kt` | Navigointi (`NavHost`, reitit) |

## Kääntäminen ja ajaminen
1. Avaa kansio Android Studiossa (**Open**), tai aja komentoriviltä:
   ```
   ./gradlew assembleDebug      # kääntää sovelluksen
   ./gradlew installDebug       # asentaa emulaattoriin/laitteeseen
   ```
2. Ensimmäisellä käynnistyksellä tietokanta täytetään kahdella esimerkkireseptillä
   (`data/SampleData.kt`).

> Huom: `local.properties` osoittaa Android SDK:n sijaintiin, eikä sitä versioida.
> Android Studio luo sen tarvittaessa automaattisesti.
