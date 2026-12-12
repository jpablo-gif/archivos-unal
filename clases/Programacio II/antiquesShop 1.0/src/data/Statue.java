package data;

public class Statue {
	private int value;
	private String creator;
	private int weight;
	private String color;
	
	public Statue(int value, String creator, int weight, String color) {
		this.value = value;
		this.creator = creator;
		this.weight = weight;
		this.color = color;
	}

	@Override
	public String toString() {
		return "Statue [value=" + value + ", creator=" + creator + ", weight=" + weight + ", color=" + color + "]";
	}
}


