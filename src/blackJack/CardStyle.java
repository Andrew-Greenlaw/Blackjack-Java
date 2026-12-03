package blackJack;
/**
 * implements a cardStyle for a card with a name price fontColor and backImage
 */
public class CardStyle implements StoreItem{
	private final String name;
	private final int price;
	private final String frontColor;
	private final String backImage;
	
	/**
	 * Creates a card style
	 * 
	 * @param name
	 * @param price
	 * @param frontColor
	 * @param backImage
	 */
	public CardStyle(String name, int price, String frontColor, String backImage) {
		super();
		this.name = name;
		this.price = price;
		this.frontColor = frontColor;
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
	 * @return the frontColor
	 */
	public String getFrontColor() {
		return frontColor;
	}

	/**
	 * @return the backImage
	 */
	public String getBackImage() {
		return backImage;
	}
	
	

}
