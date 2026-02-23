import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class OrderTest {
	private OrderService orderService;
	private Product product;
	private PaymentService paymentService;
	
	@BeforeEach
	void setUp() {
		
	// create mock
		paymentService = mock(PaymentService.class);
		orderService = new OrderService(paymentService);
		product = new Product(1L, "Laptop", 10000.0, 10);
		
	}
	@Test
	void testPlaceOrder() {
		when(paymentService.processPayment(20000.0)).thenReturn(true);
		
		String result = orderService.placeOrder(product, 2);
		assertEquals("Order placed successfully. Total price: 20000.0", result);
		assertEquals(8, product.getStock());
		verify(paymentService).processPayment(20000.0);
	}
	
	

//	@Test
//	void test() {
//		OrderItem item1 = new OrderItem(laptop, 2);
//		OrderItem item2 = new OrderItem(mouse, 5);
//		double total = orderService.placeOrder(List.of(item1, item2));
//		assertEquals(2000.0, item1.getTotalPrice());
//		assertEquals(250.0, item2.getTotalPrice());
//		
//		item1.processItem();
//		item2.processItem();
//		
//	}
//	@Test
//	void testEmptyOrder() {
//		OrderItem item1 = new OrderItem(laptop, 2);
//		
//		Exception exception = assertThrows(IllegalArgumentException.class, () -> orderService.placeOrder(List.of()));
//		assertEquals("Order must contain at least one item", exception.getMessage());
//	}

}
