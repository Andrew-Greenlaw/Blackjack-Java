package blackJack;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Deck {
	private List<Card> cards = new ArrayList<>();
	private CardStyle DEFAULT = new CardStyle("default",0, "default.img");

	/**
	 * Initializes a Deck by creating a default deck of 52 cards for every suit and
	 * rank
	 */
	public Deck() {
		for (Suit s : Suit.values()) {
			for (Rank r : Rank.values()) {
				Card card = new StandardCard(DEFAULT, r, s);
				cards.add(card);
			}
		}
		shuffle();
	}

	public void shuffle() {
		Collections.shuffle(cards);
	}

	public int getValue() {
		int value = 0;
		for (Card card : cards) {
			value += card.getValue();
		}
		return value;
	}

	public Card draw() {
		return this.cards.remove(0);
	}
	
	
	public void applyStyle(CardStyle cardStyle) {
		for(Card c : cards) {
			c.setStyle(cardStyle);
		}
		
	}
	
	

}
