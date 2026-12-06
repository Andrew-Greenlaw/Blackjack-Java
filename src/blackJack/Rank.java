package blackJack;

public enum Rank {

	TWO(2,"2"), THREE(3,"3"), FOUR(4,"4"), FIVE(5,"5"), SIX(6,"6"), SEVEN(7,"7"), EIGHT(8,"8"), NINE(9,"9"), TEN(10,"10"), JACK(10,"jack"), QUEEN(10,"queen"), KING(10,"king"),
	ACE(11,"ace");

	private final int value;
	private final String imageName;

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
