package blackJack;

public class StandardCard extends Card {
	
	private Rank rank;
	private Suit suit;
	
	/**
	 * Initializes the Card with the following fields and super class of Card
	 * @param style
	 * @param rank
	 * @param suit
	 */
	public StandardCard(CardStyle style,Rank rank, Suit suit) {
		super(style);
		this.rank = rank;
		this.suit = suit;
	}

	@Override
	public int getValue() {
		return this.rank.getValue();
	}

	/**
	 * Returns the base file name of this card's image.
	 *
	 * @return a name of card for file
	 */
	@Override
	public String getImageName() {
	    return suit.name().toLowerCase() + "_" + rank.getImageName();
	}

	/**
	 * @return the rank
	 */
	public Rank getRank()
	{
		return rank;
	}

	/**
	 * @return the suit
	 */
	public Suit getSuit()
	{
		return suit;
	}
	
}
