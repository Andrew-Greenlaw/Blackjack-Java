package blackJack;

public class Wallet {
private int balance;

/**
 * Initializes a new Wallet with a starting balance
 * @param balance
 */
public Wallet(int balance) {
	super();
	this.balance = balance;
}

public int getBalance()
{
	return this.balance;
}

public void deposit(int amt) {
	this.balance += amt;
}

//calls a check to see weather you can withdraw then minus the balance with amount and return true if completed
public boolean withdraw(int amt) {
	if(canAfford(amt))
	{
		this.balance -= amt;
		return true;
	}
	else return false;
	
}

//implement check if you can afford the amount given return true when done
public boolean canAfford(int amt)
{
	return amt >= 0 && this.balance >= amt;
}
}
