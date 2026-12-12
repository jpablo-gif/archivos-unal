/**
 * 
 */
package businessLogic;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import data.Painting;
import data.Statue;
import data.Vase;

public class InventoryManager {
	private String fileName;
	private List<Vase> vases;
	private List<Statue> statues;
	private List<Painting> paintings;

	public InventoryManager(String fileName) {
		this.fileName = fileName;
		this.vases = new ArrayList<>();
		this.statues = new ArrayList<>();
		this.paintings = new ArrayList<>();
	}

	public List<Vase> getVases() {
		return vases;
	}

	public List<Statue> getStatues() {
		return statues;
	}

	public List<Painting> getPaintings() {
		return paintings;
	}

	public void readingRecords() {
		File inFile = new File(this.fileName);
		try {
			Scanner in = new Scanner(inFile);
			readItem(in);
			in.close();
		} catch (FileNotFoundException e) {
			System.out.println("Archivo inexistente -- " + this.fileName);
			System.exit(0);
		}
	}

	private void readItem(Scanner sc) {
		while(sc.hasNext()) {
			String line = sc.nextLine();
			processLine(line);
		}
	}

	private void processLine(String line) {
		Scanner sc = new Scanner(line);
		sc.useDelimiter(",");
		String category = sc.next().trim().toLowerCase();
		
		switch(category) {
		case "vase":
			this.createVase(sc);
			break;
		case "statue":
			this.createStatue(sc);
			break;
		case "painting":
			this.createPainting(sc);
			break;
		default:
			System.out.println("Unknown Category --" + category);
			System.exit(1);
		}
		sc.close();
	}

	private void createPainting(Scanner sc) {
		String creator = sc.next().trim();
		int value = Integer.parseInt(sc.next().trim());
		int height = Integer. parseInt(sc.next().trim());
		int width = Integer. parseInt(sc.next().trim());
		boolean isWatercolour = Boolean.parseBoolean(sc.next().trim());
		boolean isFramed = Boolean.parseBoolean(sc.next().trim());
		Painting newPainting = new Painting(value, creator, height, width, isWatercolour, isFramed);
		this.paintings.add(newPainting);
	}

	private void createStatue(Scanner sc) {
		String creator = sc.next().trim();
		int value = Integer.parseInt(sc.next().trim());
		int weight = Integer.parseInt(sc.next().trim());
		String color = sc.next().trim();
		Statue newStatue = new Statue(value, creator, weight, color);
		this.statues.add(newStatue);
	}

	private void createVase(Scanner sc) {
		String creator = sc.next().trim();
		int value = Integer.parseInt(sc.next().trim());
		int height = Integer. parseInt(sc.next().trim());
		String material = sc.next().trim();
		Vase newVase = new Vase(value, creator, height, material);
		this.vases.add(newVase);		
	}
}

