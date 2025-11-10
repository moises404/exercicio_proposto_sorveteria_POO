package entities;

public class IceCream extends Product {
	private String flavor;

	public IceCream(int id_Product, String name, int quantity, String flavor) {
		super(id_Product, name, quantity);
		this.flavor = flavor;
	}

	public String getFlavor() {
		return flavor;
	}

	public void setFlavor(String flavor) {
		this.flavor = flavor;
	}

}
