# Kaszinó szimulátor
Konzolos Java kaszinó alkalmazás, amelyben a játékosok regisztrálhatnak, befizethetnek, és több játék közül választhatnak: Pénzfeldobás, Rulett, Blackjack és Nyerőgép.
A program kezeli a játékos egyenlegét, tranzakciótörténetét, toplistát készít, és az adatokat fájlba menti.

## Szerző
>Név: **Sándor Máté**
>Neptun kód: **EJ23KN**
> 
## Előfeltételek
Java: JDK 21
Build eszköz: Apache Maven
Futtatás: konzol
Projekt felépítése

**A forráskód a következő rétegekre van bontva:**

hu.casinoManager.model – domain objektumok
hu.casinoManager.game – játékok és játéklogika
hu.casinoManager.service – alkalmazáslogika és perzisztencia
hu.casinoManager.exception – saját kivételek
hu.casinoManager – belépési pont

>Fordítás és futtatás
Maven használatával
> 
A projekt gyökérkönyvtárából:

bash
Letöltés
Másolás

mvn clean compile
java -cp target/classes hu.casino.Main


## Használat röviden

Indításkor a program megpróbálja betölteni a mentett játékosokat a data/players.ser fájlból.
Ha nincs még mentés, a program üres listával indul.
## A főmenüben lehet:
>regisztrálni,
belépni, 
befizetni
játékot indítani,
toplistát megnézni,
tranzakciókat listázni,
menteni és kilépni.

Játék indításakor a játékos kiválasztja a játékot, megadja a választását és a tétet.
A kör végén az egyenleg és a tranzakciótörténet frissül.

## Fő funkciók
>regisztráció,
belépés meglévő névvel,
befizetés,
játék indítása,
egyenleg kezelése,
tranzakciótörténet,
toplista egyenleg alapján,
mentés és visszatöltés fájlból.

**Követelmények Megvalósítása**

>Egységbezárás	Wallet privát balance és history mezőkkel,
Absztrakció	Game interfész
Öröklődés / polimorfizmus	Coinflipp, Roulette, BlackJack, SlotMachine a Game interfészt valósítják meg
Kapcsolatok	Player tartalmaz Wallet-et, 
Wallet tartalmaz Transaction listát
Kollekciók	List<Player>, List<Transaction>
Rendezéstopl ista egyenleg szerint csökkenően
Kivételek: InvalidBetAmountException, InsufficientFundsException, InvalidNameException
Perzisztencia Java serializáció ObjectOutputStream / ObjectInputStream használatával

## Tervezési minta
**Factory**

A projektben a Gamehub osztály a Factory mintát valósítja meg.

A createGame(String) metódus a választott játék alapján hozza létre a megfelelő Game megvalósítást:

Coinflipp
Roulette
BlackJack
SlotMachine
Megvalósítása:

>a vezérlőlogika nem függ közvetlenül a konkrét játékosztályoktól,
új játék könnyebben hozzáadható,
a játékpéldányosítás egy helyre van koncentrálva.
Részt vevő osztályok
Gamehub – játékot létrehozó osztály
Game – közös interfész
Coinflipp, Roulette, BlackJack, SlotMachine – konkrét játékok
Adatmentés
A játékosok mentése a következő fájlba történik:

text
Letöltés
Másolás
data/players.ser
Mentéskor a program automatikusan létrehozza a szükséges mappát, ha még nem létezik.

## Példa használat
Indítás
Regisztráció: 1
Név megadása
Befizetés: 4
Játék indítása: 3
Játék kiválasztása
Tét és választás megadása
Toplista vagy tranzakciók megtekintése
Mentés és kilépés: 0

Build / release
Végső tag: v1.0.0
