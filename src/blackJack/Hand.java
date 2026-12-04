package blackJack;

import java.util.List;

public class Hand {
private List<Card> cards;
private int value;

/**
 * @param cards
 */
public Hand(List<Card> cards) {
	super();
	this.cards = cards;
}

public void addCard(Card c) {
	this.cards.add(c);
}

public int getValue() {
	int value = 0;
	for(Card card: this.cards)
	{
		value += card.getValue();
	}
	return value;
}

public List<Card> getCards() {
	return cards;
}
}
