package blackJack;

import java.util.Collections;
import java.util.List;

import javax.swing.event.ListSelectionEvent;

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

public void clear() {
	cards.clear();
}
}
