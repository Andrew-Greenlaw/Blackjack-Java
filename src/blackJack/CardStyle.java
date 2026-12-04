package blackJack;
/**
 * implements a cardStyle for a card with a name price fontColor and backImage
 */
public class CardStyle implements StoreItem{
	private final String name;
	private final int price;
	private final String folder;
	
	/**
	 * Creates a card style
	 * 
	 * @param name
	 * @param price
	 * @param backImage
	 */
	public CardStyle(String name, int price, String folder) {
		super();
		this.name = name;
		this.price = price;
		this.folder = folder;
	}
	
	/**
	 * @return the name
	 */
	@Override
	public String getName() {
		return name;
	}

	/**
	 * @return the price
	 */
	@Override
	public int getPrice() {
		return price;
	}

	/**
	 * @return the backImage
	 */
	public String getFolder() {
		return folder;
	}
	
	public String getImagePath(Card card) {
		return "" + folder + "/" + card.getImageName() + ".png";
		
	}
	
	/**
     * Equips this style for the player, and re styles the deck so every
     * card uses it.
     *
     * @param p the player equipping the style
     * @param g the current game
     */
	@Override
    public void apply(Player p, Game g) {
        p.setActiveStyle(this);
        g.getDeck().applyStyle(this);
    }
	
	

}
