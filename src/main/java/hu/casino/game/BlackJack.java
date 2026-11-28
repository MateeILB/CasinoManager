package hu.casino.game;

import hu.casino.model.Bet;
import java.util.Objects;
import java.util.Random;

// nagyon low budget automatizaltnak lenni akaro bj ahol a player es az oszto is 17 ig huz
public class BlackJack implements Game {
    private final Random random;

    public BlackJack(Random random) {
        this.random = Objects.requireNonNull(random, "A Random példány nem lehet null.");
    }

    @Override
    public String getName() {
        return "Blackjack";
    }

    @Override
    public String getHelp() {
        return "Nincs választás (írj bármit). Nyerés 2x, természetes blackjack 2.5x";
    }

    @Override
    public GameResult play(Bet bet) {
        int firstCard = drawCard();
        int secondCard = drawCard();

        int playerSum = firstCard + secondCard;
        boolean playerHasAce = (firstCard == 1) || (secondCard == 1);
        boolean naturalBlackjack = calculateBestScore(playerSum, playerHasAce) == 21;
/**addig huzunk uj lapot a jatekosnak,
amig a legjobb pontszama kisebb, mint 17. Ha mar ekerte a 17et vagy tobbet, a ciklus megall.**/
        while (calculateBestScore(playerSum, playerHasAce) < 17) {
            //uj lap huzasa
            int nextCard = drawCard();
            //osszeghez adja az uj lap erteket
            playerSum += nextCard;
            /** ha a kihuzott lap pont 1 (asz) akkor igaz lesz es jegyzi hogy asz van a "kezben"
             , kovi huzasnal igy tud szamolni 11 el*/
            if (nextCard == 1) {
                playerHasAce = true;
            }
        }
        int playerScore = calculateBestScore(playerSum, playerHasAce);

        int dealerSum = 0;
        boolean dealerHasAce = false;
        do {
            int nextCard = drawCard();

            dealerSum += nextCard;
            if (nextCard == 1) {

                dealerHasAce = true;
            }
        } while (calculateBestScore(dealerSum, dealerHasAce) < 17);
        int dealerScore = calculateBestScore(dealerSum, dealerHasAce);

        String info = "Te: " + playerScore + ", Osztó: " + dealerScore;
        long stake = bet.getAmount();

        if (playerScore > 21) {
            return new GameResult(0, info + " (besokalltál)");
        }
        if (naturalBlackjack) {
            long payout = (stake * 5) / 2;
            return new GameResult(payout, info + " (blackjack!)");
        }
        if (dealerScore > 21 || playerScore > dealerScore) {
            return new GameResult(stake * 2, info);
        }
        if (playerScore == dealerScore) {
            return new GameResult(stake, info + " (döntetlen)");
        }
        return new GameResult(0, info);
    }

    private int drawCard() {
        // 1 = ász, 2..9 = számkártyák, 10 = 10-es és figurás lapok
        int value = random.nextInt(13) + 1;
        return Math.min(value, 10);
    }
/**megnezi mennyi most a jatekos legjobb pontja
  (figyelembe veve hogy az asz lehet 1 v 11 igy nem megy 21+).*/
    private int calculateBestScore(int sum, boolean hasAce) {
        if (hasAce && sum + 10 <= 21) {
            return sum + 10;
        }
        return sum;
    }
}