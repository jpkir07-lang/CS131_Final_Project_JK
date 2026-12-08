/*
 * GENERIC CLASS
 * InventoryManager holds objects Item, no matter if PerishableItem or EletronicItem
 */
public class InventoryManager {
	private Item[] list;
	private int currentItem= -1;
	private int DEFAULT_SIZE = 10;
	
	/*
	 * NO argument constructor
	 */
	public InventoryManager() {
		list = new Item [DEFAULT_SIZE];
	}

	/*
	 * @param length declares Array size 
	 */
	 public InventoryManager(int length) {
		list = new Item[length];
	}
	
	
	/*
	 * tempList is declared to establish new list size. Doubles length
	 */
	public void doubleListSize() {
		Item tempList[] = (Item[]) new Item[list.length*2];
		
		for(int i =0; i < list.length; i++) {
			tempList[i]= list[i]; 
		}
		
		list = tempList;
	}
	
	/*
	 * @return true when currentItem == -1, that is, list has not been modified yet, being EMPTY
	 */
	public boolean isEmpty() {
		return currentItem == -1;
	}
	
	/*
	 * @param item declares list object
	 * Adds Item to the list when called
	 */
	public void addItem(Item item) {
		if(currentItem == list.length - 1) {
			doubleListSize();
		}
		currentItem++;
		list[currentItem] = item;
	}
	
	/*
	 * @param index declares Item index at the list
	 * Removes Item to the list when called
	 * Shows an Invalidation message when index does not exists or index < 0
	 */
	public void removeItem(int index) {
		if(index < 0 || index > currentItem) {
			System.out.println("----------------------");
			System.out.println("Invalid index for Item");
			System.out.println("----------------------");
			return;
		}
		for(int i= index; i < currentItem; i++) {
			list[i]=list[i+1];
				}
		list[currentItem]= null;
		currentItem--;
			}
	
	/*
	 * Prints Item list with the current INVENTORY Items
	 */
	public void displayInventory() {
		if (currentItem == -1) {
			System.out.println("-------------------");
			System.out.println("Inventory is Empty.");
			System.out.println("-------------------");
		}
		else {
			System.out.println("=======INVENTORY=======");
			for(int i=0; i <= currentItem; i++) {
				System.out.println(list[i].getDetails());
			}
		}
	}
	
}

