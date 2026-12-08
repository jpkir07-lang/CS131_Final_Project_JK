/*
 * Main class where input is collected and related to InventoryManager
 */
import java.util.Scanner;
import java.time.LocalDate;
public class InventoryDriver {

	
	/*
	 * Main method with control area of the Inventory
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		Scanner scnr = new Scanner(System.in);
		
		
		InventoryManager myInventory = new InventoryManager();
		
		int alternatives= 0;
		
		do {
			System.out.println("=======INVENTORY MANAGER=======");
			System.out.println("");
			System.out.println("WELCOME! Please choose one of the options below to continue:");
			System.out.println("1) Add new Item");
			System.out.println("2) Remove existing Item");
			System.out.println("3) Show MY INVENTORY");
			System.out.println("4) Exit Program");
			
			
			try {
				System.out.println("Please select an option:");
				alternatives= Integer.parseInt(scnr.nextLine());
				switch(alternatives) {
				case 1:

					newItem(scnr, myInventory);
					break;
				case 2:

					if(myInventory.isEmpty()) {
						clear();
						System.out.println("-------------------");
						System.out.println("Inventory is Empty.");
						System.out.println("-------------------");
					}
					deleteItem(scnr, myInventory);
					break;
				case 3:
					clear();
					myInventory.displayInventory();
					break;
				case 4:
					clear();					System.out.println("-----------------------------------");
					System.out.println("It was fun! Hope to see you soon :)");
					System.out.println("-----------------------------------");
					break;
				default:
						clear();
						System.out.println("---------------------------------");
						System.out.println("Ops! That option doesn't exist :(");
						System.out.println("---------------------------------");				
				}
			}
			catch(Exception ex) {
				clear();
				System.out.println("----------------------------");
				System.out.println("Please enter a valid option!");
				System.out.println("----------------------------");
			}
			
		}while(alternatives != 4);
	
		
		

	}

	/*
	 * The following method was built specifically to get the data from
	 *  provided by the user and store into a new Item.
	 *  @param myScnr takes user Input
	 *  @param myInventory creates an Item list
	 */
	public static void newItem(Scanner myScnr, InventoryManager myInventory) {
		int options;
		Item newItem;
		clear();
		System.out.println("======ADD NEW ITEM======");
		System.out.println("Select ITEM TYPE:");
		System.out.println("1) PERISHABLE ITEM");
		System.out.println("2) ELETRONIC ITEM");
		
		try {
			options= Integer.parseInt(myScnr.nextLine());
		}
		catch(NumberFormatException ex) {
			clear();
			System.out.println("--------------");
			System.out.println("Invalid Input.");
			System.out.println("--------------");
			return;
		}
		if(options != 1 && options!= 2) {
			clear();
			System.out.println("-------------");
			System.out.println("Invalid Input");
			System.out.println("-------------");
		}
		
		String name = InputHandler.getNameInput(myScnr);
		String description = InputHandler.getDescriptionInput(myScnr);
		int quantity = InputHandler.getQuantityInput(myScnr);
		double price = InputHandler.getPriceInput(myScnr);
		
		switch(options) {
		case 1: 
			clear();
			LocalDate expiration = InputHandler.getDateInput(myScnr, "Insert EXPIRATION DATE: ");
			newItem = new PerishableItem(name, description, quantity, price, expiration); 
			break;
		
		case 2:
			clear();
			LocalDate warranty = InputHandler.getDateInput(myScnr, "Insert WARRANTY: ");
			newItem = new EletronicItem(name, description, quantity, price, warranty);
			break;
			
		default: 
			return;
		}
		myInventory.addItem(newItem);
		clear();
		System.out.println("-----------");
		System.out.println("Item added!");
		System.out.println("-----------");
	}
	
	/*
	 * @param scnr takes user input
	 * @param inventory declares Item list
	 * The method is used to display outputs indicating Items removed from Inventory
	 */
	public static void deleteItem(Scanner scnr, InventoryManager inventory) {
		if(inventory.isEmpty()) {
			clear();
			System.out.println("-----------------------");
			System.out.println("Your inventory is empty");
			System.out.println("-----------------------");
			return;
		}
		int index = -1;
		while(index == -1) {
			clear();
			System.out.print("Enter an ITEM INDEX to remove: ");
			String enterIndex = scnr.nextLine();
			try {
				if(enterIndex.isBlank()) {
					clear();
					System.out.println("----------------------");
					System.out.println("Input cannot be Empty!");
					System.out.println("----------------------");
					return;
				}
				
				index = Integer.parseInt(enterIndex);
			}
			catch(NumberFormatException ex) {
				clear();
				System.out.println("----------------------------");
				System.out.println("Please enter a valid number!");
				System.out.println("----------------------------");
			}
	
			}
		inventory.removeItem(index);
		clear();
		System.out.println("--------------------------");
		System.out.println("Item successfully removed!");
		System.out.println("--------------------------");
		
	}
	
	/*
	 * CLEARS CONSOLE
	 */
	public static void clear()
    {
        System.out.print("\033[H\033[2J\033[3J");
        System.out.flush();
    }
}
