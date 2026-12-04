package blackJack;

public enum Rank {

	TWO(2,"two"), THREE(3,"three"), FOUR(4,"four"), FIVE(5,"five"), SIX(6,"six"), SEVEN(7,"seven"), EIGHT(8,"eight"), NINE(9,"nine"), TEN(10,"ten"), JACK(10,"jack"), QUEEN(10,"queen"), KING(10,"king"),
	ACE(11,"ace");

	private final int value;
	private String imageName;

	Rank(int value,String imageName) {
		this.value = value;
		this.imageName = imageName;
	}

	public int getValue() {
		return value;
	}
	
	public String getImageName() {
		return imageName;
	}
}
