/*
 * Inherited Item class,
 *  ADDS expiration
 */
import java.time.LocalDate;
public class PerishableItem extends Item {
	private LocalDate expiration;
	
	/*
	 * NO argument constructor
	 * Called automatically when PerishableItem is declared
	 */
	public PerishableItem() {
		super();
		this.expiration = LocalDate.now();
	}
	
	/*
	 * @param expiration declares when PerishableItem expires
	 * Inherits Item class @param
	 */
	public PerishableItem(String name, String description, int stockQuantity, double price, LocalDate expiration) {
		super(name, description, stockQuantity, price);
		this.expiration = expiration;
	}
	
	/*
	 * @param expiration sets expiration date
	 */
	public void setExpiration(LocalDate expiration) {
		this.expiration = expiration;
	}
	/*
	 * @return expiration
	 */
	public LocalDate getExpiration() {
		return expiration;
	}
	
	/*
	 * @return parent class method with the getDateStatus() using expiration data as @param
	 */
	@Override
	public String getDetails() {
		return super.getDetails() + "Experies on: " + getExpiration() + "\n" + getDateStatus(expiration, "Product expires ", "Product expired ") 
		+ "\n" + "-------------------------------" + "\n";
	}
	
	
	
	
}
