package blackJack;
/**
 * implements a cardStyle for a card with a name price fontColor and backImage
 */
public class CardStyle implements StoreItem{
	private final String name;
	private final int price;
	private final String backImage;
	
	/**
	 * Creates a card style
	 * 
	 * @param name
	 * @param price
	 * @param frontColor
	 * @param backImage
	 */
	public CardStyle(String name, int price, String backImage) {
		super();
		this.name = name;
		this.price = price;
		this.backImage = backImage;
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
	public String getBackImage() {
		return backImage;
	}
	
	

}
