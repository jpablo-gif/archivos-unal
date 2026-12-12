package data;

public class Painting {
	private int value;
	private String creator;
	private int height;
	private int width;
	private boolean isWatercolour;
	private boolean isFramed;
	
	public Painting(int value, String creator, int height, int width, boolean isWatercolour, boolean isFramed) {
		this.value = value;
		this.creator = creator;
		this.height = height;
		this.width = width;
		this.isWatercolour = isWatercolour;
		this.isFramed = isFramed;
	}

	@Override
	public String toString() {
		return "Painting [value=" + value + ", creator=" + creator + ", height=" + height + ", width=" + width
				+ ", isWatercolour=" + isWatercolour + ", isFramed=" + isFramed + "]";
	}
}

