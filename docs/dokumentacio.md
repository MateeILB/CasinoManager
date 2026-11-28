# Tervezési dokumentáció

## 1. Problémafelvetés

* **Probléma**: Unalom. Emberek unatkoznak ezért játszani szeretnének valamit. Itt kockázatmentesen tudnak gamblingezni.

* **Felhasználás:** Regisztrálni egy játékosprofilt, kezelni a virtuális egyenleget (befizetés, tétrakás, nyeremény jóváírása), nyomon követni a korábbi tranzakciókat, valamint összemérni az eredményeket más játékosokkal egy toplistán — mindezt úgy, hogy az adatok a program bezárása után se vesszenek el.

* **Megoldott probléma:** A program egységes, átlátható felületen fogja össze a különböző szabályrendszerű kaszinójátékokat, automatizálja a tétek és kifizetések elszámolását (hibás tét esetén visszatérítéssel), valamint perzisztens módon tárolja a játékosok adatait futtatások között.

## 

## 2. Tervezési minta magyarázata (Factory)

* **Választott minta:** Factory (`GameHub`)

  * `Gamehub`(létrehozó osztály)

  * `Game` (közös interfész)

  * `Coinflipp`, `Roulette`, `BlackJack`, `SlotMachine` (konkrét jáékosztályok)

  * `Main` (kliens, amely a menüválasztás alapján kéri a játékpéldányt)

* **Működés és előnyök:** A `Main` osztály nem példányosítja közvetlenül a `new Roulette(...)` vagy `new BlackJack(...)` osztályokat, hanem a `GameFactory.createGame(String)` metódust hívja meg egy szöveges azonosítóval (`"COINFLIP"`, `"ROULETTE"`, `"BLACKJACK"`, `"SLOT"`), és `Game` interfész típusként kapja vissza az objektumot. Ez csökkenti a függőséget a menü és a konkrét játékok között, valamint új játék hozzáadásakor a `Casino` vezérlőlogikája változatlan marad.

## 3. Főbb tervezési döntések és ismert korlátok

### Tervezési döntések

* **Kompozíció és egységbezárás:** A `Player` birtokol egy `Wallet` objektumot, a `Wallet` pedig `Transaction` elemek listájában naplózza az összes pénzmozgást. Az egyenleg közvetlenül nem módosítható, csak a `deposit` és `withdraw` metódusokon keresztül.

* **Tranzakciós biztonság játék közben:** A `Casino.play(...)` metódus először levonja a tétet, majd egy `try-catch` blokkban futtatja a játékot. Ha a játékos érvénytelen opciót adott meg és kivétel keletkezik, a rendszer automatikusan visszatéríti a tétet a tárcába.

* **Java serializáció:** A játékosok teljes állapotának (név, egyenleg, tranzakciótörténet) egyszerű mentéséhez a `PlayerRepository` `ObjectOutputStream` és `ObjectInputStream` folyamokat használ `try-with-resources` szerkezettel.

### Ismert korlátok

* A játékok egyszerűsített logikával működnek, a valóságban máshogy működnek a játékok
* **Egyszerűsített Blackjack játékmenet:** A konzolos folyamat egységesítése érdekében a Blackjack kör nem kér interaktív „lapolás / megállás” döntéseket kör közben, hanem előre rögzített szabály (17-ig húz) alapján fut le.


* **Konzolos felület:** Az alkalmazás kizárólag konzolos felülettel rendelkezik, grafikus felület  nem készült hozzá.

* **Bináris mentési formátum:** A `.ser` fájl nem olvasható közvetlenül szövegszerkesztővel, és az osztályok szerkezetének módosításakor inkompatibilissé válhat a korábbi mentésekkel.
