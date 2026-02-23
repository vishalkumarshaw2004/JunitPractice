import lombok.Data;

@Data
public class OrderItem {

	
	private Product product;
	private int quantity;
	
	public double getTotalPrice() {
		return product.getPrice() * quantity;
	}
	public OrderItem(Product product, int quantity) {
		super();
		this.product = product;
		this.quantity = quantity;
	}
	public void processItem() {
		product.reduceStock(quantity);
	}
}
