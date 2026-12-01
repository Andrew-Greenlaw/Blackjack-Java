package blackJack;

public abstract class CustomCard extends Card {
	private String name;
	private String description;
	
	/**
	 * Initializes a CustomCard with the following fields and superclass of Card
	 * @param style
	 * @param name
	 * @param description
	 */
	public CustomCard(CardStyle style, String name, String description) {
		super(style);
		this.name = name;
		this.description = description;
	}
	
	/**
	 * 
	 * @param game gives us access to the player, dealer, bets
	 */
	@Override
    public void onDraw(Game game) {
        applyEffect(game);
    }
	
	public abstract void applyEffect(Game game);
}
