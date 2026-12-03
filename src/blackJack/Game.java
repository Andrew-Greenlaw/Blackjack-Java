package blackJack;

public class Game {
	private Player player;
	private Hand hand;
	private Deck deck;
	private Player dealer;

//add a few getters
//plan out a round, this includes the onDraw method for cards
//handle a bet
//handle when we hit 21 or bust, a tie
//add the store last

	/**
	 * @param player
	 * @param hand
	 * @param deck
	 */
	public Game(Player player, Hand hand, Deck deck) {
		super();
		this.player = player;
		this.hand = hand;
		this.deck = deck;
	}

	public void playRound() {
		player.placeBet(0);// change with actual bet
		player.Hit(deck.draw());
		player.Hit(deck.draw());
		dealer.Hit(deck.draw());
		dealer.Hit(deck.draw());
	}

	public void settleBets() {

	}

}
