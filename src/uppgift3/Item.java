	package uppgift3;

public class Item {
	private String name;
	private String itemDesc;

	// Konstruktor för Item-klassen
	public Item(String name, String itemDesc) {
	    this.name = name;
	    this.itemDesc = itemDesc;
	    }
	 // Getter-metod för att hämta namnet på föremålet
	public String getName() {
	    return this.name;
	    }
	 // Getter-metod för att hämta beskrivningen av föremålet
	public String getItemDesc() {
	    return this.itemDesc;
	}
	// Underklass för nycklar som ärver från Item
	public static class Key extends Item {
	private String key;
	// Konstruktor för Key-klassen som anropar överklassens konstruktor
	public Key(String name, String itemDesc,String key) {
	super(name, itemDesc);
	this.key=key;
		}
	}
	// Underklass för drycker/potion som ärver från Item
	public static class Potion extends Item {
	private int healing;

	// Konstruktor för Potion-klassen som anropar överklassens konstruktor
	public Potion(String name, String itemDesc,int healing) {
	super(name, itemDesc);
	this.healing = healing;
	}
	}
	 // Underklass för skatter/treasures som ärver från Item
	public static class Treasure extends Item {
	private int goldValue;
	// Konstruktor för Treasure-klassen som anropar överklassens konstruktor
	public Treasure(String name, String itemDesc, int goldValue) {
	super(name, itemDesc);
	this.goldValue = goldValue;
	}
	}
	 // Underklass för vapen/weapons som ärver från Item
	public static class Weapons extends Item {
	private int increaseDamage;
	// Konstruktor för Weapons-klassen som anropar överklassens konstruktor
	public Weapons(String name, String itemDesc,int increaseDamage) {
	super(name, itemDesc);
	this.increaseDamage = increaseDamage;
	}
	}
	 // Metod för att lägga till vapen i listan
	public static void add(Item.Weapons weapons2) {
	}
	// Metod för att lägga till potion i listan
	public static void add(Item.Potion potion) {
	}
	 // Metod för att lägga till nyckel i listan
	public static void add(Item.Key key) {
	}
	// Metod för att lägga till skatt i listan
	public static void add(Item.Treasure treasure) {
	}
	// Metod för att få föremålets typ
	public Object getType() {
	return null;
	}
	}

