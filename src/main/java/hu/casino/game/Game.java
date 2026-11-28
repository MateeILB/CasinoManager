package hu.casino.game;

import hu.casino.model.Bet;


public interface Game {
    String getName();
    String getHelp();

    GameResult play(Bet bet);
}
