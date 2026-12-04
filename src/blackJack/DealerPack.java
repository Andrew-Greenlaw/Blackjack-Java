package blackJack;

public class DealerPack implements StoreItem {
	private final String dealerName;
	private final int price;
	/**
	 * @param dealerName
	 * @param price
	 */
	public DealerPack(String dealerName, int price) {
		super();
		this.dealerName = dealerName;
		this.price = price;
	}
	/**
	 * @return dealers name
	 */
	@Override
	public String getName() {
		return dealerName;
	}
	
	/**
	 * @return the price
	 */
	@Override
	public int getPrice() {
		return price;
	}
	
	/**
	 * Renames the game's dealer to this pack's dealer name.
	 *
	 * @param p the player who bought the pack
	 * @param g the current game
	 */
	@Override
	public void apply(Player p, Game g) {
	    g.getDealer().setName(dealerName);
	}
	
	
}
