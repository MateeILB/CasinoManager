package hu.casino.service;

import hu.casino.model.Player;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

// jatekosok mentese es beoltese
public class PlayerRepository {
    private final Path file;

    public PlayerRepository(Path file) {
        this.file = Objects.requireNonNull(file, "A mentési fájl elérési útja nem lehet null.");
    }

    public void save(List<Player> players) throws IOException {
        Path parent = file.getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }

        try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(file))) {
            out.writeObject(new ArrayList<>(players));
        }
    }


    public List<Player> load() throws IOException {
        if (!Files.exists(file)) {
            return new ArrayList<>();
        }

        try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(file))) {
            return (List<Player>) in.readObject();
        } catch (ClassNotFoundException e) {
            throw new IOException("Sérült vagy inkompatibilis mentésfájl", e);
        }
    }
}