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

	@Override
	public String getImageName() {
		// TODO Auto-generated method stub
		return null;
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
