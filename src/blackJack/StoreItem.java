package blackJack;

public interface StoreItem {
	String getName();
	int getPrice();
	/**
	 * Equips this style for the player, and re styles the deck so every
	 * card uses it.
	 *
	 * @param p the player equipping the style
	 * @param g the current game
	 */
	void apply(Player p, Game g);

}
