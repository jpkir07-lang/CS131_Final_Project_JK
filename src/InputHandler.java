/*
 * This class is responsible to CONTROL all user INPUT and how the program reacts to it.
 */
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
public class InputHandler {
	
	/*
	 * @param scnr holds user inputs
	 * Handles EMPTY INPUTS
	 */
	public static String getNameInput(Scanner scnr) {
		String nameInput = "";
		
		while(nameInput.isBlank()) {
		System.out.println("Inser ITEM NAME:");
		
		nameInput = scnr.nextLine();
		
		if(nameInput.isBlank()) {
			System.out.println("---------------------");
			System.out.println("Name cannot be empty.");
			System.out.println("---------------------");
			}
		}
		return nameInput;
	}
	
	/*
	 * @param scnr holds user inputs
	 * Handles EMPTY INPUTS
	 */
	public static String getDescriptionInput(Scanner scnr) {
		String descriptionInput = "";
		while(descriptionInput.isBlank()) {
			System.out.println("Insert ITEM DESCRIPTION:");
			descriptionInput = scnr.nextLine();
			
			if(descriptionInput.isBlank()) {
				System.out.println("----------------------------");
				System.out.println("Description cannot be empty.");
				System.out.println("----------------------------");
				}	
			}
		return descriptionInput;
	}
	
	/*
	 * @param scnr holds user inputs
	 * Handles EMPTY and INVALID INPUTS
	 */
	public static int getQuantityInput(Scanner scnr) {
		int quantity = 0;
		
		while (quantity <=0) {
			System.out.println("Insert ITEM QUANTITY:");
			
			try {
				quantity = Integer.parseInt(scnr.nextLine());
				
				if(quantity <= 0) {
					System.out.println("-----------------");
					System.out.println("Invalid quantity.");
					System.out.println("-----------------");
				}
			}
			catch (NumberFormatException ex) {
				System.out.println("-----------------");
				System.out.println("Invalid quantity.");
				System.out.println("-----------------");
			}
		}
		
		
		return quantity; 
	}
	
	/*
	 * @param scnr holds user inputs
	 * Handles EMPTY and INVALID INPUTS
	 */
	public static double getPriceInput(Scanner scnr) {
		double price = 0.0;
		
		while(price <= 0) {
			System.out.println("Insert PRICE:");
			
			try {
				price = Double.parseDouble(scnr.nextLine());
				
				if(price <= 0) {
					System.out.println("-------------");
					System.out.println("Invalid price");
					System.out.println("-------------");
				}
			}
			catch(NumberFormatException ex) {
				System.out.println("-------------");
				System.out.println("Invalid price");
				System.out.println("-------------");
			}
		}
		
		return price;
	}
	
	//FORMATTER establishes a pattern of how date should be INPUTED
	private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("MM/dd/yyyy");
	/*
	 * @param scnr holds user inputs
	 * @param message holds message exhibited before input
	 * Handles EMPTY and INVALID INPUTS
	 */
	public static LocalDate getDateInput(Scanner scnr, String message) {
		LocalDate date = null;
		
		while(date == null) {
			System.out.println(message);
			
			try {
				date = LocalDate.parse(scnr.nextLine(), FORMATTER);
			}
			catch(DateTimeParseException ex) {
				System.out.println("-------------");
				System.out.println("Invalid date.");
				System.out.println("-------------");
			}
		}
		
		return date;
	}
}
