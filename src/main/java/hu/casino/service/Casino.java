package hu.casino.service;

import hu.casino.game.Game;
import hu.casino.game.GameResult;
import hu.casino.model.Bet;
import hu.casino.model.Player;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class Casino {
    public static final long START_BALANCE = 1000;

    private final List<Player> players = new ArrayList<>();
    private final PlayerRepository repository;

    public Casino(PlayerRepository repository) {
        this.repository = Objects.requireNonNull(repository, "A repository nem lehet null.");
    }

    public Player register(String name) {
        if (find(name).isPresent()) {
            throw new IllegalArgumentException("Már létezik ilyen játékos: " + name);
        }

        Player player = new Player(name, START_BALANCE);
        players.add(player);
        return player;
    }

    public Optional<Player> find(String name) {
        if (name == null) {
            return Optional.empty();
        }

        for (Player player : players) {
            if (player.getName().equalsIgnoreCase(name)) {
                return Optional.of(player);
            }
        }
        return Optional.empty();
    }

    // Toplista egyenleg szerint csökkenően.
    public List<Player> leaderboard() {
        List<Player> sorted = new ArrayList<>(players);
        sorted.sort(new Comparator<Player>() {
            @Override
            public int compare(Player first, Player second) {
                return Long.compare(second.getBalance(), first.getBalance());
            }
        });
        return sorted;
    }

    // Egy kör: tét levonása, játék, kifizetés. Hiba esetén a tét visszajár.
    public GameResult play(Player player, Game game, Bet bet) {
        long stake = bet.getAmount();
        player.getWallet().withdraw(stake, "Tét: " + game.getName());

        GameResult result;
        try {
            result = game.play(bet);
        } catch (RuntimeException e) {
            player.getWallet().deposit(stake, "Visszatérítés (hibás tét)");
            throw e;
        }

        long payout = result.getPayout();
        if (payout > 0) {
            player.getWallet().deposit(payout, "Nyeremény: " + game.getName());
        }
        return result;
    }

    public void save() throws IOException {
        repository.save(players);
    }

    public void load() throws IOException {
        players.clear();
        players.addAll(repository.load());
    }
}