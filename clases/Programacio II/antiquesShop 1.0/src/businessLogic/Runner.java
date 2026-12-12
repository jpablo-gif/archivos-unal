/**
 * 
 */
package businessLogic;

import data.AntiqueShop;

public class Runner {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		InventoryManager stock = new InventoryManager("items.txt");
		stock.readingRecords();
		AntiqueShop store = new AntiqueShop(stock);
		
		store.showAllStatues();
		store.showAllVases();
		store.showAllPaintings();
	}
}


