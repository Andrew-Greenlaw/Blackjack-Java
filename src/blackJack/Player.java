package blackJack;

import java.util.ArrayList;
import java.util.List;

public class Player extends Participant {
private Wallet wallet;
private List<StoreItem> inventory;
private CardStyle activeStyle;

/**
 * Initializes a new Player with the following fields
 * @param wallet
 * @param inventory
 * @param activeStyle
 */

public Player() {
	super();
	this.wallet = new Wallet(10000);
	List<StoreItem> emptyInventory = new ArrayList<>();
	this.inventory = emptyInventory;
	CardStyle DEFAULT = new CardStyle("default",0,"Color.BLUE","default.img");
	this.activeStyle = DEFAULT;
}

/**
 * places a bet with an amount within the bounds of your wallet
 * @param amt
 */
public void placeBet(int amt) {
	this.wallet.withdraw(amt);
}
/**
 * buys something from the store
 * @return true you can buy and false you can't buy
 */
public boolean buy() {
	return false; //TODO implement buy method from store using store item interface
}
}
