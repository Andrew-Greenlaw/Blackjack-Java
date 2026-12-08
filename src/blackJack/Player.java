package blackJack;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Player extends Participant {
	private Wallet wallet;
	private List<StoreItem> inventory;
	private CardStyle activeStyle;
	private boolean multiplierPurchased;
	final static File NAME_FILE = new File("resources\\player name.txt");

	/**
	 * Initializes a new Player with the following fields
	 * 
	 * @param wallet
	 * @param inventory
	 * @param activeStyle
	 */

	public Player() {
		super(readFile());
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

	public boolean ownsItem(StoreItem item)
	{
		return inventory.contains(item);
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
	
	public static String readFile()
	{
		String name;
		try(Scanner file = new Scanner(NAME_FILE))
		{
			if(file.hasNextLine())
			{
				name = file.nextLine();
				return name;
			}
			else return "Player";
		} catch (FileNotFoundException e) {
			e.printStackTrace();
			return "Player";
		}
	}
	
	public static void writeName(String name)
	{
		try(PrintWriter writer = new PrintWriter(NAME_FILE))
		{
			if(name != null)
			{
				writer.write(name);
			}
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
	}
	
	
}
