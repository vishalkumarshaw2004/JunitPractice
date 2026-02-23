import java.util.List;

public class OrderService {

	private PaymentService paymentService;
	
	public OrderService(PaymentService paymentService) {
		this.paymentService = paymentService;
	}
	
	public String placeOrder(Product product, int quantity) {
		if (quantity <= 0) {
			throw new IllegalArgumentException("Quantity must be greater than zero");
		}
		product.reduceStock(quantity);
		double totalPrice = product.getPrice() * quantity;
		boolean paymentSuccess = paymentService.processPayment(totalPrice);
		if (!paymentSuccess) {
			
			throw new RuntimeException("Payment failed. Order not placed.");
		} else {
			return "Order placed successfully. Total price: " + totalPrice;
		}
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
//	public double placeOrder(List<OrderItem> items) {
//		if (items == null || items.isEmpty()) {
//			throw new IllegalArgumentException("Order must contain at least one item");
//		}
//		double total = 0;
//		for (OrderItem item : items) {
//			item.processItem();
//			total += item.getTotalPrice();
//		}
//		return total;
//}
	}
