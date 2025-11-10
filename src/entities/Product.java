package entities;

public abstract class Product {
	private int id_Product;
	private String name;
	private int quantity;
	
	public Product(int id_Product, String name, int quantity) {
		super();
		this.id_Product = id_Product;
		this.name = name;
		this.quantity = quantity;
	}
	
	public int getId_Product() {
		return id_Product;
	}

	public void setId_Product(int id_Product) {
		this.id_Product = id_Product;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	
	
	
}
