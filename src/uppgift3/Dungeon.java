	package uppgift3;
	import java.util.ArrayList;
	import java.util.Arrays;
	import java.util.List;
	import java.util.Scanner;
	
	import uppgift3.Item.Potion;
	import uppgift3.Item.Weapons;
	
	public class Dungeon{
		Scanner scan = new Scanner(System.in);
		//relationer
	private Player player;
	private Room currentRoom;
	
	// Konstruktor för att skapa en Dungeon-instans
	public Dungeon(Player player){
		// sätt spelare
	this.player = player;
	
	// Skapa monster
	Monster odjur = new Monster("odjur", 5, 5, "En farligt odjur");
	// Skapa monster 
	Monster dragon = new Monster("Dragon", 10, 10, "A fearsome dragon!");
	
	//skapa rum skatt
	Room slut = new Room("Grattis du klarade spelet!", Arrays.asList( new Door(' ', false, null)),Arrays.asList(
	new Item.Key("","","key")));
	
	//skapa rum skatt
	Room skatt = new Room("Du är i ett litet rum.\nDu ser en utgång österut [ö]", Arrays.asList( new Door('ö', false, slut)),Arrays.asList(
	new Item.Treasure("","",5)));
	
	//skapa rum nyckel
	Room nyckels = new Room("Du är i ett stort rum, det luktar som mögel.\nDu kan gå norrut [n]", Arrays.asList( new Door('n', false, skatt)),Arrays.asList(
	new Item.Key("","","key")));
	
	//skapa rum nyckel
	Room nyckel = new Room("Du känner dig illamående, rummet är rött.\nDu kan gå norrut [n]", Arrays.asList( new Door('n', false, skatt)),Arrays.asList(
	new Item.Key("","", "key")));
	
	//skapa rum
	Room potion = new Room("Du är i ett fuktigt rum med vatten sipprandes längs den västra väggen.\nDu kan gå söderut [s]\nDu kan gå österut [ö]", Arrays.asList(new Door('s', false, nyckel), new Door('ö', false, nyckels) ),Arrays.asList(
	new Item.Potion("healthpotion","potion", 6)));
	
	// Skapa rummet med monstret
	Room roomWithMonster = new Room("Du kommer in i ett varmt rum med fullt av ånga.\nDu kan gå söderut [s]:", Arrays.asList(new Door('s', false, potion)), Arrays.asList(
	new Item.Potion("Health Potion", "potion", 20)), Arrays.asList(dragon));
	
	// skapa rummet med monster
	Room roomWithodjur= new Room("Du kommer in i ett varmt rum med vatten längst golvet.\nDu kan gå söderut [s]:", Arrays.asList(new Door('s', false, potion)), Arrays.asList(
	new Item.Potion("Health Potion", "potion", 20)), Arrays.asList(odjur));
	
	//skapa rum
	Room hej = new Room("låst", Arrays.asList(new Door('n', false, roomWithodjur),new Door('ö', false, roomWithMonster)),Arrays.asList(
	new Item.Weapons(null,null, 6)));
	
	//skapa rum
	Room korrekt = new Room("Du ser en död kropp på golvet.\n" + "Du kan gå norrut [n]\n" + "Du kan gå österut [ö]", Arrays.asList(new Door('n', false, roomWithodjur),new Door('ö', false, roomWithMonster),new Door('v', true, roomWithMonster)),Arrays.asList(
	new Item.Weapons(null,null, 6)));
	
	
	//skapa startrum.
	this.currentRoom = new Room("Du står utanför en grotta. Det luktar svavel från öppningen.\n" + "När du går in i grottan kollapsar ingången bakom dig.\ndu kan gå: " + "\nNorrut [n]", Arrays.asList( new Door('n', false, korrekt)),Arrays.asList(
				new Item.Potion(null,null, 6)));
	
		List<Room> rooms = new ArrayList<>();  
		rooms.add(roomWithMonster);
	
	}
	// Metod för att starta spelet
	public void playGame(){
		String selection = "x";
	while (selection != "q"){
	// printa rum info
	System.out.println(this.currentRoom.getRoomDesc());
	
	//lyssna på nästa key
	selection = scan.next();
	
	//kolla vilket rum vi väljer!
	for (Door door : this.currentRoom.getDoors()){
		if(selection.toCharArray()[0] == door.getPosition()){
			//sätt nuvarande rum till det rummet som dörren hör till!
			this.currentRoom = door.select();
		}
	}
	List<Door> doorsInRoom = this.currentRoom.getDoors();
	for (Door door : doorsInRoom) {
	    if (door.isLocked()) {
	        System.out.println("Dörren åt " + door.getPosition() + " är låst.");
	    } else {
	        System.out.println("Dörren åt " + door.getPosition() + " är inte låst.");
	    }
	}

	
	// Kolla vilket rum vi är i och agera därefter
	if (this.currentRoom.getRoomDesc().equals("Du ser en död kropp på golvet.\n"
	+ "Du kan gå norrut [n]\n"
	+ "Du kan gå österut [ö]")) {
		handleIsrummet();
	}
	if (this.currentRoom.getRoomDesc().equals("Du är i ett fuktigt rum med vatten sipprandes längs den västra väggen.\nDu kan gå söderut [s]\nDu kan gå österut [ö]")) {
		potion();
	}
	if (this.currentRoom.getRoomDesc().equals("Du kommer in i ett varmt rum med vatten längst golvet.\nDu kan gå söderut [s]:")) {
		odjur();
	}
	
	if (this.currentRoom.getRoomDesc().equals("Du kommer in i ett varmt rum med fullt av ånga.\nDu kan gå söderut [s]:")) {
		drake();
	}
	if (this.currentRoom.getRoomDesc().equals("Du är i ett stort rum, det luktar som mögel.\nDu kan gå norrut [n]")) {
		key();
	}
	if (this.currentRoom.getRoomDesc().equals("Du känner dig illamående, rummet är rött.\nDu kan gå norrut [n]")) {
		key();
	}
	if (this.currentRoom.getRoomDesc().equals("Du är i ett litet rum.\nDu ser en utgång österut [ö]")) {
		Treasure();
	}
	if (this.currentRoom.getRoomDesc().equals("Grattis du klarade spelet!")) {
	System.out.println("Grattis du klarade spelet!");
		return;
	}
	// REPEAT!
		}
	}
	
	
	
	private void handleIsrummet() {
		System.out.println("Du ser en död kropp på golvet.\n"
	+ "Du kan gå norrut [n]\n"
	+ "Du kan gå österut [ö]");
	
	// Kolla om det finns potions i rummet
	List<Item> itemsInRoom = this.currentRoom.getItems();
	for (Item item : itemsInRoom) {
	
		if (item instanceof Item.Weapons) {
			System.out.println("Du hittade ett svärd! Vill du ta upp det? (y/n)");
	// Spelarens val
	String choice = scan.next();
	if (choice.equalsIgnoreCase("y")) {
	// Låt spelaren ta upp vapnet
					player.pickupWeapon((Item.Weapons) item);
				} else { System.out.println("Du plockade inte upp svärdet");
				
				}
			} 
		}
	}
	// Hantera scenariot när spelaren stöter på en drake i ett ångrum
	private void drake() {
		System.out.println("Du kommer in i ett varmt rum med fullt av ånga.");
	
	// Kolla om det finns potions, vapen eller monster i rummet
	List<Item> itemsInRoom = this.currentRoom.getItems();
	List<Monster> monstersInRoom = this.currentRoom.getMonsters();
	// Loopa igenom föremålen i rummet
	for (Item item : itemsInRoom) {
	
	}
	
	// Kontrollera om det finns monster i rummet
	if (monstersInRoom != null) {
		for (Monster monster : monstersInRoom) {
			System.out.println("Du stöter på en drake! tryck (y)");
	
	
	String choice = scan.next();
	if (choice.equalsIgnoreCase("y")) {
	// Låt spelaren slåss med monstret
					handleFightWithMonster(monster);
				} 
			}
		}
	}
	// Hantera scenariot när spelaren stöter på ett odjur
	private void odjur() {
		System.out.println("Du kommer in i ett varmt rum med vatten längst golvet.");
	
	// Kolla om det finns potions, vapen eller monster i rummet
	List<Item> itemsInRoom = this.currentRoom.getItems();
	List<Monster> monstersInRoom = this.currentRoom.getMonsters();
	
	for (Item item : itemsInRoom) {
	
	}
	
	// Kontrollera om monstersInRoom är null
	if (monstersInRoom != null) {
		for (Monster monster : monstersInRoom) {
			System.out.println("Du stöter på ett odjur! tryck (y)");
	
	
	String choice = scan.next();
	if (choice.equalsIgnoreCase("y")) {
	// Låt spelaren slåss med monstret
					handleFightWithMonster(monster);
				}
			}
		}
	}
	
	//hantera om det finns ett rum med potion
	private void potion() {
		System.out.println("Du är i ett fuktigt rum med vatten sipprandes längs den västra väggen.\nDu kan gå söderut [s]\nDu kan gå österut [ö]");
	
	// Kolla om det finns potions i rummet
	List<Item> itemsInRoom = this.currentRoom.getItems();
	for (Item item : itemsInRoom) {
	
		if (item instanceof Item.Potion) {
			System.out.println("Du har " + player.getHealthPoints() + " HP kvar.Du hittade en potion! Vill du dricka den? (y/n)");
	String choices = scan.next();
	if (choices.equalsIgnoreCase("y")) {
	// Låt spelaren dricka potion
					player.drinkPotion((Item.Potion) item);
	
				} else {
					System.out.println("Du drack inte potion! du har " + player.getHealthPoints() + "HP kvar" );
				}
			}
		}
	}
	
	private void key() {
		System.out.println("Du är i ett stort rum, det luktar som mögel.\nDu kan gå norrut [n]");
	
	// Kolla om det finns potions i rummet
	List<Item> itemsInRoom = this.currentRoom.getItems();
	for (Item item : itemsInRoom) {
	
		if (item instanceof Item.Key) {
			System.out.println("Du hittade en Nyckel. Vill du ta upp den? (y/n)");
	String choices = scan.next();
	if (choices.equalsIgnoreCase("y")) {
	// Låt spelaren ta upp nyckel
					player.takekey((Item.Key) item);
	
				} else {
					System.out.println("Du tog inte upp nyckeln!" );
				}
			}
		}
	}
	private void Treasure() {
		System.out.println("Du är i ett litet rum.\nDu ser en utgång österut [ö]");
	
	// Kolla om det finns saker i rummet
	List<Item> itemsInRoom = this.currentRoom.getItems();
	for (Item item : itemsInRoom) {
	
		if (item instanceof Item.Treasure) {
			System.out.println("Du ser en skatt. Vill du öppna den? (y)");
	String choices = scan.next();
	if (choices.equalsIgnoreCase("y")) {
	// Låt spelaren låsa upp den med nyckel
					player.taketreasure((Item.Treasure) item);
	
				}
			}
		}
	}
	//För att slåss med monster
	private void handleFightWithMonster(Monster monster) {
		System.out.println("En strid börjar med " + monster.getName() + "!");
	
	while (player.getHealthPoints() > 0 && monster.getHealtPoints() > 0) {
		// Spelaren attackerar monstret
	System.out.println("Du attackerar " + monster.getName() + " och gör 2 i skada!");
	//monster.setHealtPoints(player.getDamage());
	monster.setHealtPoints(2);
	
	
	// Kontrollera om monstret är fortfarande i livet
	if (monster.getHealtPoints() > 0) {
		System.out.println(monster.getName() + " attackerar dig och gör 1 i skada!");
		player.setHealtPoints(1);
	
	}
	
	// Skriv ut aktuell status
	System.out.println("Din hälsa: " + player.getHealthPoints());
	System.out.println(monster.getName() + "'s hälsa: " + monster.getHealtPoints());
	} 
	
	// Avgör vinnaren
	if (player.getHealthPoints() <= 0) {
		System.out.println("Du förlorade striden. Spelet är över!");
	} else {
		System.out.println("Du besegrade " + monster.getName() + " och vann striden!");
		}
	}
	
}