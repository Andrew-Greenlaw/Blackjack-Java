package blackJack;

import java.util.ArrayList;

public class Game {
	private Player player;
	private Deck deck;
	private Dealer dealer;
	private int currentBet;
	private boolean roundActive;

//handle a bet
//handle when we hit 21 or bust, a tie
//add the store last

	/**
	 * @param player
	 * @param deck
	 */
	public Game(Player player) {
		this.player = player;
		this.dealer = new Dealer();
		this.deck = new Deck();
	}

	/**
	 * @return the player
	 */
	public Player getPlayer() {
		return player;
	}

	/**
	 * @return the deck
	 */
	public Deck getDeck() {
		return deck;
	}

	/**
	 * @return the dealer
	 */
	public Dealer getDealer() {
		return dealer;
	}

	/**
	 * @return the currentBet
	 */
	public int getCurrentBet() {
		return currentBet;
	}

	/**
	 * 
	 * @param bet
	 * @return boolean
	 */
	public boolean playRound(int bet) {

		if (roundActive || !player.placeBet(bet)) {
			return false;
		}
		currentBet = bet;
		player.getHand().clear();
		dealer.getHand().clear();

		dealTo(player);
		dealTo(dealer);
		dealTo(player);
		dealTo(dealer);
		
		roundActive = true;
		if (isNaturalBlackjack()) {
			playerStand();
		}
		return true;
	}

	public void playerHit() {
		if (!roundActive)
			return;
		dealTo(player);
		if (isBust(player)) {
			endRound();
		}

	}

	public void playerStand() {
		if (!roundActive)
			return;
		dealerTurn();
		endRound();

	}

	private void dealerTurn() {

		while (dealer.getHand().getValue() < 17) {
			dealTo(dealer);
			if (isBust(dealer)) {
				endRound();
			}
		}
		endRound();

	}

	private void endRound() {
		settleBets();
		roundActive = false;
	}

	private void dealTo(Participant p) {
		Card card = deck.draw();
		p.hit(card);
		card.onDraw(this);

	}

	private void settleBets() {

		if(isBust(player) || (player.getHand().getValue() < dealer.getHand().getValue() && !isBust(dealer)))
		{
			return;
		}
		else payout();

	}

	private void payout() {
		if(isNaturalBlackjack())
		{
			player.getWallet().deposit(currentBet * 4);
		}
		else if(isBlackjack())
		{
			player.getWallet().deposit(currentBet * 3);
		}
		else if((player.getHand().getValue() > dealer.getHand().getValue()) || isBust(dealer))
		{
			player.getWallet().deposit(currentBet * 2);
		}
		else if(isTie())
		{
			player.getWallet().deposit(currentBet);
		}
	}

	public boolean isBlackjack() {
		if ((player.getHand().getValue() == 21)) {
			return true;
		} else
			return false;
	}

	public boolean isBust(Participant p) {
		if (p.getHand().getValue() > 21)

		{
			return true;
		} else
			return false;
	}

	public boolean isTie() {
		if (player.getHand().getValue() == dealer.getHand().getValue()) {
			return true;
		} else
			return false;
	}

	public boolean isNaturalBlackjack() {
		ArrayList<Card> length = new ArrayList<>(player.getHand().getCards());
		if ((length.size() == 2) && isBlackjack()) {
			return true;
		} else
			return false;
	}
}
