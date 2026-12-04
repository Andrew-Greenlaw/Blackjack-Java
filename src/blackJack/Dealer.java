package blackJack;

public class Dealer extends Participant {
	private CardStyle activeStyle;

	/**
	 * @param name
	 */
	public Dealer() {
		super("Dealer");
		this.activeStyle = new CardStyle("default", 0, "default.img");
	}
	

}
