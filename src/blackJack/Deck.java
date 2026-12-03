package blackJack;

import java.util.ArrayList;
import java.util.List;

public class Deck {
private List<Card> cards = new ArrayList<>();
private CardStyle DEFAULT = new CardStyle("default",0,"Color.BLUE","default.img");


/**
 * Initializes a Deck by creating a default deck of 52 cards for every suit and rank
 */
public Deck() {
	for(Suit s : Suit.values()) {
		for(Rank r : Rank.values()) {
			Card card = new StandardCard(DEFAULT,r,s);
			cards.add(card);
		}
	}
	shuffle();
}

public void shuffle() {
	//TODO shuffle the cards in the deck
}

public int getValue() {
	return 0; //TODO get value of cards from deck
}


}
