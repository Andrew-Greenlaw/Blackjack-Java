package blackJack;

public abstract class Card {
private CardStyle style;

/**
 * Initializes a new Card with the following fields
 * @param style
 */
public Card(CardStyle style) {
	super();
	this.style = style;
}

public abstract int getValue();

/**
 * it defaults as nothing with standard cards but implements effects with custom cards
 * @param game gives us access to the player, dealer, bets
 */
public void onDraw(Game game) {
	//does nothing
}

/**
 * returns the style of card
 * @return the style
 */
public CardStyle getStyle() {
	return style;
}

/**
 * changes the style
 * @param style the style to set
 */
public void setStyle(CardStyle style) {
	this.style = style;
}

/**
 * Returns the base file name of this card's image, without the extension.
 *
 * @return a name such as "ACE_HEARTS" or "WILD"
 */
public abstract String getImageName();

}
