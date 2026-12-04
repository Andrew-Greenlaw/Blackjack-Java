package blackJack;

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

		if (!player.placeBet(bet)) {
			return false;
		}
		currentBet = bet;

		dealTo(player);
		dealTo(dealer);
		dealTo(player);
		dealTo(dealer);
		
		roundActive = true;
		return true;
	}
	
	public void playerHit() {
		if(!roundActive) return;
		
	}
	
	public void playerStand() {
		if(!roundActive) return;
		
		
	}
	
	public void dealerTurn() {
		
	}
	
	public void endRound() {
		settleBets();
		roundActive = false;
	}
	
	
	public void dealTo(Participant p) {
		Card card = deck.draw();
		p.hit(card);
		card.onDraw(this);
		
	}

	public void settleBets() {

	}

}
