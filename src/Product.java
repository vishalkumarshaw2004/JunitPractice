import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {

	private long id;
	private String name;
	private double price;
	private int stock;
	
	public void reduceStock(int quantity) {
		if (quantity > stock) {
			throw new IllegalArgumentException("Not enough stock available");
		}
		stock -= quantity;
	}
	
}
