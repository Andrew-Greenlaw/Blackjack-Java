package blackJack;

public class Game {
	private Player player;
	private Deck deck;
	private Dealer dealer;
	private int currentBet;
	private boolean roundActive;
	private int activeMultiplier;
	private String roundResult = "";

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
	
	public boolean isRoundActive()
	{
		return roundActive;
	}
	
	public String getRoundResult()
	{
		return roundResult;
	}
	
	/**
	 * initial game setup and check for natural blackjack
	 * @param bet
	 * @return boolean
	 */
	public boolean playRound(int bet) {

		if (roundActive || bet <= 0 || !player.placeBet(bet)) {
			return false;
		}
		
		currentBet = bet;
		roundResult = "";
		player.getHand().clear();
		dealer.getHand().clear();
		
		deck = new Deck();
		deck.applyStyle(player.getActiveStyle());
		
		dealTo(player);
		dealTo(dealer);
		dealTo(player);
		dealTo(dealer);
		
		roundActive = true;
		
		if (isNaturalBlackjack(player) || isNaturalBlackjack(dealer)) 
		{
			endRound();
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
	public void playerStand() 
	{
		if(!roundActive)
			return;
		
		dealerTurn();	
	}
	
	/**
	 * deals cards to the dealer while it isn't over 17
	 */
	public void dealerTurn() {
		
		while(dealer.getHand().getValue() < 17)
		{
			dealTo(dealer);
		}
		endRound();

	}
	
	/**
	 * ends the round
	 */
	public void endRound() {
		if (!roundActive)
			return;
		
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
		if (isBust(player))
		{
			roundResult = "Round Lost! You Busted.";
			return;
		}
		else if (isNaturalBlackjack(player) && isNaturalBlackjack(dealer))
		{
			roundResult = "Push! You both have natural Blackkjack.";
			player.getWallet().deposit(currentBet);
		}
		else if (isNaturalBlackjack(dealer))
		{
			roundResult = "Round Lost! Dealer has natural Blackjack.";
			return;
		}
		else if (isNaturalBlackjack(player) || isBust(dealer))
		{
			payout();
		}
		else if(isTie())
		{
			roundResult = "Push! Your bet was returned.";
			player.getWallet().deposit(currentBet);
		}
		else if (player.getHand().getValue() > dealer.getHand().getValue())
		{
			payout();
		}
		else
			roundResult = "Round Lost! Dealer outscored you.";
	}
	
	/**
	 * checks how the player has won and deposits into their wallet a multiple of the current bet
	 */
	private void payout() {
		if(isNaturalBlackjack(player))
		{
			roundResult = "Round Won! Natural Blackjack. Winnings 4x bet.";
			player.getWallet().deposit(currentBet * 4);
		}
		else if(isBlackjack(player))
		{
			roundResult = "Round Won! Blackjack. Winnings 3x bet.";
			player.getWallet().deposit(currentBet * 3);
		}
		else
		{
			roundResult = "Round Won! Winnings 2x bet.";
			player.getWallet().deposit(currentBet * 2);
		}
	}
	
	/**
	 * checks if the player has a blackjack
	 * @return true or false
	 */
	public boolean isBlackjack(Participant p) {
		if ((p.getHand().getValue() == 21)) {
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
		}
		else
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
	public boolean isNaturalBlackjack(Participant p)
	{
		if ((p.getHand().getCards().size() == 2) && isBlackjack(p)) 
		{
			return true;
		}
		else
			return false;
	}
}
