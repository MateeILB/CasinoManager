package hu.casino;

import hu.casino.game.Game;
import hu.casino.game.GameResult;
import hu.casino.model.Bet;
import hu.casino.model.Player;
import hu.casino.model.Transaction;
import hu.casino.service.Casino;
import hu.casino.game.Gamehub;
import hu.casino.service.PlayerRepository;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Main {
    private static final String[] GAME_KEYS = {"COINFLIP", "ROULETTE", "BLACKJACK", "SLOT"};

    public static void main(String[] args) {
        Path savePath = Path.of("data", "players.ser");
        PlayerRepository repository = new PlayerRepository(savePath);
        Casino casino = new Casino(repository);

        try {
            casino.load();
        } catch (IOException e) {
            System.out.println("Betöltési hiba: " + e.getMessage());
        }

        Gamehub hub = new Gamehub(new Random());
        Player currentPlayer = null;

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                printMenu(currentPlayer);
                if (!scanner.hasNextLine()) {
                    break;
                }

                String command = scanner.nextLine().trim();

                try {
                    switch (command) {
                        case "1":
                            System.out.print("Név: ");
                            String regName = scanner.nextLine().trim();
                            currentPlayer = casino.register(regName);
                            System.out.println("Üdv, " + currentPlayer.getName() + "!");
                            break;

                        case "2":
                            System.out.print("Név: ");
                            String loginName = scanner.nextLine().trim();
                            currentPlayer = casino.find(loginName)
                                    .orElseThrow(() -> new IllegalArgumentException("Nincs ilyen játékos."));
                            System.out.println("Sikeres belépés: " + currentPlayer.getName());
                            break;

                        case "3":
                            Player activeForPlay = requireLogin(currentPlayer);
                            playRound(scanner, casino, hub, activeForPlay);
                            break;

                        case "4":
                            Player activeForDeposit = requireLogin(currentPlayer);
                            System.out.print("Összeg: ");
                            long depositAmount = Long.parseLong(scanner.nextLine().trim());
                            activeForDeposit.getWallet().deposit(depositAmount, "Befizetés");
                            System.out.println("Sikeres befizetés. Új egyenleg: " + activeForDeposit.getBalance());
                            break;

                        case "5":
                            List<Player> topList = casino.leaderboard();
                            for (int i = 0; i < topList.size(); i++) {
                                System.out.println((i + 1) + ". " + topList.get(i));
                            }
                            break;

                        case "6":
                            Player activeForHistory = requireLogin(currentPlayer);
                            for (Transaction entry : activeForHistory.getWallet().getHistory()) {
                                System.out.println(entry);
                            }
                            break;

                        case "0":
                            casino.save();
                            System.out.println("Mentve. Viszlát!");
                            return;

                        default:
                            System.out.println("Ismeretlen menüpont.");
                            break;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Hiba: számot kell megadni.");
                } catch (RuntimeException | IOException e) {
                    System.out.println("Hiba: " + e.getMessage());
                }
            }
        }
    }

    private static void printMenu(Player currentPlayer) {
        String status = (currentPlayer == null) ? "(nincs belépve)" : currentPlayer.toString();
        System.out.println("\n=== KASZINÓ === " + status);
        System.out.println("1) Regisztráció  2) Belépés  3) Játék  4) Befizetés");
        System.out.println("5) Toplista      6) Tranzakciók  0) Mentés és kilépés");
        System.out.print("> ");
    }

    private static Player requireLogin(Player player) {
        if (player == null) {
            throw new IllegalStateException("Előbb regisztrálj / lépj be!");
        }
        return player;
    }

    private static void playRound(Scanner scanner, Casino casino, Gamehub factory, Player player) {
        System.out.println("1) Pénzfeldobás  2) Rulett  3) Blackjack  4) Nyerőgép");
        System.out.print("Játék: ");
        int index = Integer.parseInt(scanner.nextLine().trim());

        if (index < 1 || index > GAME_KEYS.length) {
            throw new IllegalArgumentException("Érvénytelen sorszám.");
        }

        Game game = factory.createGame(GAME_KEYS[index - 1]);
        System.out.println(game.getName() + " – " + game.getHelp());

        System.out.print("Választás: ");
        String choice = scanner.nextLine();

        System.out.print("Tét (egyenleg: " + player.getBalance() + "): ");
        long amount = Long.parseLong(scanner.nextLine().trim());

        GameResult result = casino.play(player, game, new Bet(amount, choice));
        long payout = result.getPayout();

        String outcomeLabel;
        if (result.won(amount)) {
            outcomeLabel = "NYERTÉL!";
        } else if (payout == amount) {
            outcomeLabel = "Döntetlen";
        } else {
            outcomeLabel = "Vesztettél";
        }

        System.out.println(result.getDescription() + " → kifizetés: " + payout + "  " + outcomeLabel);
    }
}