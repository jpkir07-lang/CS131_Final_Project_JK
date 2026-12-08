/**
 * Establishes the abstract Item, with common properties between inherited classes.
 */

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
public abstract class Item implements Displayable{
	private String name;
	private String description;
	private int stockQuantity;
	private double price;
	
	/**
	 * Constructor with no arguments
	 * CALLED AUTOMATICALLY when object Item is declared
	 */
	public Item() {
		this.name = null;
		this.description = null;
		this.stockQuantity= 0;
		this.price=0.0;
	}
	/*
	 * Constructor with arguments:
	 * @param name declares the name of Item
	 * @param description declares Item description
	 * @param stockQuantity points to Item quantity
	 * @param price points to Item price
	 * 
	 * ALL data is user inputed
	 */
	public Item(String name, String description, int stockQuantity, double price) {
		this.name = name;
		this.description = description;
		this.stockQuantity = stockQuantity;
		this.price = price;
	}
	

/*
 * @param name sets Item name	
 */
	public void setName (String name) {
		this.name = name;
	}
	/*
	 * @return Item name
	 */
	public String getName() {
		return name;
	}
	/*
	 * @param description sets Item description
	 */
	public void setDescription(String description) {
		this.description = description;
	}
	/*
	 * @return Item description
	 */
	public String getDescription() {
		return description;
	}
	/*
	 * @param stockQuantity sets Item quantity 
	 */
	public void setStockQuantity(int stockQuantity) {
		this.stockQuantity = stockQuantity;
	}
	
	/*
	 * @return Item stockQuantity
	 */
	public int getStockQuantity() {
		return stockQuantity;
	}
	
	/*
	 * @param price sets Item price
	 */
	public void setPrice(double price) {
		this.price = price;
	}
	
	/*
	 * @return Item price
	 */
	public double getPrice() {
		return price;
	}
	
	/* 
	 * @param amount adds the value of the integer stockQuantity
	 */
	public void updateStock(int amount) {
		this.stockQuantity += amount;
		if (this.stockQuantity <= 0) {
			this.stockQuantity = 0;
		}
	}
	
	/*
	 * @param targetDate regards the expiration/warranty date
	 * @param futureMessage regards message appearing when targetDate has NOT been reached
	 * @param pastMessage regards message appearing when targetDate HAS been reached
	 */
	protected String getDateStatus(LocalDate targetDate, String futureMessage, String pastMessage) {
		LocalDate currentDate = LocalDate.now();
		long remainingDays = ChronoUnit.DAYS.between(currentDate, targetDate);
		if(remainingDays > 0) {
			return futureMessage + " in " + remainingDays + " days";
		}
		else if(remainingDays < 0) {
			return pastMessage + remainingDays*-1 + " days ago.";
		}
		else {
			return futureMessage + "today!";
		}
	}
	/*
	 * @return all Item data with get() methods in a String format
	 */
	@Override
	public String getDetails() {
		return "Item Name: " + getName() + "\n" + "Description: " + getDescription() + "\n" + "Price: $" +
				String.format("%.2f" , getPrice()) + "\n" + "Quantity Available: " + getStockQuantity() + "\n";
	}
		
}
