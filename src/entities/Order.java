package entities;

public class Order extends IceCream{
	private int id_Order;
	private IceCream[] completedOrder;
	private double valueOrder;
	
	public Order(int id_Product, String name, int quantity, String flavor, int id_Order, IceCream[] completedOrder,
			double valueOrder) {
		super(id_Product, name, quantity, flavor);
		this.id_Order = id_Order;
		this.completedOrder = completedOrder;
		this.valueOrder = valueOrder;
	}

	public int getId_Order() {
		return id_Order;
	}

	public void setId_Order(int id_Order) {
		this.id_Order = id_Order;
	}

	public IceCream[] getCompletedOrder() {
		return completedOrder;
	}

	public void setCompletedOrder(IceCream[] completedOrder) {
		this.completedOrder = completedOrder;
	}

	public double getValueOrder() {
		return valueOrder;
	}

	public void setValueOrder(double valueOrder) {
		this.valueOrder = valueOrder;
	}
	
	
	
}
