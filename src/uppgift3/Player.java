package uppgift3;

import java.util.ArrayList;

import uppgift3.Item.Key;
import uppgift3.Item.Potion;
import uppgift3.Item.Treasure;
import uppgift3.Item.Weapons;

public class Player{
    private String name;
    private int healthPoints;
    private int damage;
    private ArrayList<Item> items;

    // Konstruktor för att skapa en spelare med givet namn, hälsa och skada
    public Player(String name, int healthPoints, int damage){
        this.name = name;
        this.healthPoints = healthPoints;
        this.damage = damage;
        this.items = new ArrayList<>();
    }
    // Metod för att lägga till ett föremål till spelarens inventering
    public void addItem(Item item){
        this.items.add(item);
    }
    // Getter-metod för att hämta alla föremål som spelaren bär
    public ArrayList<Item> getItems(){
        return this.items;
    }
    // Getter-metod för att hämta spelarens namn
    public String getName(){
        return this.name;
    }
    // Getter-metod för att hämta spelarens hälsopunkter
	public int getHealthPoints(){
		return healthPoints;
	}
	// Metod för att minska spelarens hälsopunkter baserat på given skada
	public void setHealtPoints(int damage){
    this.healthPoints -= damage;
    if (this.healthPoints <= 0) {
        this.healthPoints = 0; // Begränsa livet till 0 för att undvika negativa värden
    }
}
	// Getter-metod för att hämta skadan som spelaren kan göra
	public int getDamage(){
		return damage;
	}
	// Metod för att sätta skadan som spelaren kan göra
	public void setDamage(int damage){
		this.damage = damage;
		damage = 1;
	}
	// Metod för att sätta alla föremål som spelaren bär
	public void setItems(ArrayList<Item> items){
		this.items = items;
	}
	// Metod för att låta spelaren plocka upp ett vapen och öka skadan
	public void pickupWeapon(Weapons weapon){
		 System.out.println("Du plockade upp svärdet och gör 2 i skada. ");
	        this.items.add(weapon);
		
	}
	// Metod för att låta spelaren dricka en potion och öka hälsopunkterna
	public void drinkPotion(Potion potion){
		 System.out.println("Du drack en potion" + " Du har nuvarande 10 HP");
	        this.items.add(potion);
		
	}
	// Metod för att låta spelaren ta upp en nyckel
	public void takekey(Key key){
		System.out.println("Du tog upp nyckeln");
		this.items.add(key);
		
	}
	// Metod för att låta spelaren ta upp en skatt
	public void taketreasure(Treasure treasure){
		System.out.println("Du tog upp skatten");
		this.items.add(treasure);
		
	}
}
