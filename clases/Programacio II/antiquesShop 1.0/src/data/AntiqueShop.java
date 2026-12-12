/**
 * 
 */
package data;

import java.util.List;

import businessLogic.InventoryManager;

/**
 * @author Jairo Aponte
 * 
 * This class represents an Antique Shop
 *
 */
public class AntiqueShop {
	private InventoryManager stock;

	public AntiqueShop(InventoryManager im){
		this.stock = im;
	}
	
	public void showAllVases() {
		List<Vase> vases = this.stock.getVases();
		for (Vase v : vases)
			System.out.println(v);
	}
	
	public void showAllStatues() {
		List<Statue> statues = this.stock.getStatues();
		for (Statue s : statues)
			System.out.println(s);
	}
	
	public void showAllPaintings() {
		List<Painting> paintings = this.stock.getPaintings();
		for (Painting p : paintings)
			System.out.println(p);
	}

}