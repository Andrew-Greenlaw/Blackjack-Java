package blackJack;

public interface StoreItem {
	
	String getName();
	
	int getPrice();
	
	/**
	 * applys this item to the
	 * @param p the player equipping the style
	 * @param g the current game
	 */
	void apply(Player p, Game g);

}
