/**
 * INHERITED class from Item
 * ADDS warranty date
 */
import java.time.LocalDate;
public class EletronicItem extends Item {
	private LocalDate warranty;
	/*
	 * NO argument CONSTRUCTOR
	 */
	public EletronicItem() {
		super();
		this.warranty = LocalDate.now();
	}
	
	/*
	 * @param warranty adds warranty to EletronicItem
	 * Inherits Item class @param
	 */
	public EletronicItem(String name, String description, int stockQuantity, double price, LocalDate warranty) {
		super(name, description, stockQuantity,price);
		this.warranty = warranty;
	}
	
	/*
	 * @param warranty sets warranty date
	 */
	public void setWarranty(LocalDate warranty) {
		this.warranty = warranty;
	}
	
	/*
	 * @return warranty
	 */
	public LocalDate getWarranty() {
		return warranty;
	}
	
	/*
	 * @return Item class getDetails() and calls getDateStatus() using warranty as @param
	 */
	@Override
	public String getDetails() {
		return super.getDetails() + "Warranty valid until: " + getWarranty() + "\n" + 
	getDateStatus(warranty, "Product warranty expires ","Warranty expired " ) + "\n" + "-------------------------------" + "\n";
	}

}
