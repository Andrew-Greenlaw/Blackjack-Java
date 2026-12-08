package blackJack;

import java.util.ArrayList;
import java.util.List;

public class Player extends Participant {
	private Wallet wallet;
	private List<StoreItem> inventory;
	private CardStyle activeStyle;
	private boolean multiplierPurchased;

	/**
	 * Initializes a new Player with the following fields
	 * 
	 * @param wallet
	 * @param inventory
	 * @param activeStyle
	 */

	public Player() {
		super("Player");
		this.wallet = new Wallet(10000);
		this.inventory = new ArrayList<>();
		this.activeStyle = new CardStyle("White Deck", 0, "white");
	}

	/**
	 * places a bet with an amount within the bounds of your wallet
	 * 
	 * @param amt
	 */
	public boolean placeBet(int amt) {
		return this.wallet.withdraw(amt);
	}

	/**
	 * buys something from the store
	 * 
	 * @return true you can buy and false you can't buy
	 */
	public boolean buy(StoreItem item) {
		if (inventory.contains(item))
			return true;
		else if (!wallet.withdraw(item.getPrice()))
		{
			return false;
		}
		else
		{
			inventory.add(item);
			return true;
		}
	}

	public Wallet getWallet() {
		return wallet;
	}

	public List<StoreItem> getInventory() {
		return inventory;
	}

	public void setActiveStyle(CardStyle cardStyle) {
		activeStyle = cardStyle;
		
	}
	
	public CardStyle getActiveStyle()
	{
		return this.activeStyle;
	}
	
	
}
