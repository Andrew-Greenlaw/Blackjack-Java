package blackJack;

import java.util.Collections;
import java.util.List;

import javax.swing.event.ListSelectionEvent;

public class Hand {
private List<Card> cards;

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
	int aceCount = 0;

	for(Card card: this.cards)
	{
		value += card.getValue();
		
		if (card instanceof StandardCard && 
				((StandardCard) card).getRank() == Rank.ACE)
		{
			aceCount++;
		}
	}
	
	while (value > 21 && aceCount > 0)
	{
		aceCount--;
		value -= 10;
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
