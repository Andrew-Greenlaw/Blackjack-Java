package blackJack;

import java.util.ArrayList;
import java.util.List;

public abstract class Participant {
private String name;
private Hand hand;

/**
 * Initializes a new Participant with the following fields
 * @param name
 * @param hand
 */
public Participant(String name) {
	this.name = name;
	this.hand = new Hand(new ArrayList<>());
}

/**
 * @return the name
 */
public String getName() {
	return name;
}

/**
 * sets a new name
 */
public void setName(String name) {
	this.name = name;
}

/**
 * @return the hand
 */
public Hand getHand() {
	return hand;
}

public void Hit(Card c) {
	this.hand.addCard(c);
}
public int handValue() {
	return this.hand.getValue();
}

/**
 * returns a String in the following format
 * {name}{hand}
 * @return String
 */
@Override
public String toString() {
	return String.format("%s %s",name,hand);
}
}
