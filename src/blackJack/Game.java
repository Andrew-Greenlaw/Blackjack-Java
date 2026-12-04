package blackJack;

import java.util.ArrayList;

public class Game {
	private Player player;
	private Deck deck;
	private Dealer dealer;
	private int currentBet;
	private boolean roundActive;
	private int activeMultiplier;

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
	 * initial game setup and check for natural blackjack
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
		
		if(isNaturalBlackjack())
		{
			playerStand();
		}
		roundActive = true;
		if (isNaturalBlackjack()) {
			playerStand();
		}
		return true;
	}
	
	/**
	 * deals to the player and ends the round if they bust
	 */
	public void playerHit() {
		if (!roundActive)
			return;
		dealTo(player);
		if (isBust(player)) {
			endRound();
		}

	}
	
	/**
	 * passes the turn to the dealer
	 */
	public void playerStand() {
		if(!roundActive)return;
			dealerTurn();	
	}
	
	/**
	 * deals cards to the dealer while it isn't over 17
	 */
	public void dealerTurn() {
		
		while(dealer.getHand().getValue() <= 17)
		{
			dealTo(dealer);
			if (isBust(dealer)) {
				endRound();
			}
		}
		endRound();

	}
	
	/**
	 * ends the round
	 */
	public void endRound() {
		settleBets();
		roundActive = false;
	}
	
	/**
	 * deals a card to the participants hand and triggers card effects
	 * @param p
	 */
	public void dealTo(Participant p) {
		Card card = deck.draw();
		p.hit(card);
		card.onDraw(this);

	}

	/**
	 * checks if the player has won or not and calls payout if they have
	 */
	public void settleBets() {
		if(isBust(player) || (player.getHand().getValue() < dealer.getHand().getValue() && !isBust(dealer)))
		{
			return;
		}
		else payout();

	}
	
	/**
	 * checks how the player has won and deposits into their wallet a multiple of the current bet
	 */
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
	
	/**
	 * checks if the player has a blackjack
	 * @return true or false
	 */
	public boolean isBlackjack() {
		if ((player.getHand().getValue() == 21)) {
			return true;
		} else
			return false;
	}

	/**
	 * checks if a participant had busted
	 * @param p
	 * @return true or false
	 */
	public boolean isBust(Participant p)
	{
		if(p.getHand().getValue() > 21)
		{
			return true;
		} else
			return false;
	}
	/**
	 * checks if the player and dealer tie
	 * @return true or false
	 */
	public boolean isTie()
	{
		if(player.getHand().getValue() == dealer.getHand().getValue())
		{
			return true;
		} else
			return false;
	}
	
	/**
	 * checks if the player has a natural blackjack
	 * @return true if yes false if no
	 */
	public boolean isNaturalBlackjack()
	{
		ArrayList<Card> length = new ArrayList<>(player.getHand().getCards());
		if ((length.size() == 2) && isBlackjack()) {
			return true;
		} else
			return false;
	}
}
