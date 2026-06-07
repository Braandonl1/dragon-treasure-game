package uppgift3;

import java.util.ArrayList;
import java.util.List;

import uppgift3.Item.Potion;

public class Room{

    private List<Door> doors;
    private String roomDesc;
    private List<Item> items;
    private List<Monster> monsters;
  
    
    // Blueprint för hur objektet ska skapas upp (instans)
    public Room(String roomDesc, List<Door> doors,List<Item> items){
        this.roomDesc = roomDesc;
        this.doors = doors;
        this.items = items;
       
    }
    // Konstruktor för att skapa ett rum med dörrar, föremål och monster
    public Room(String roomDesc, List<Door> doors, List<Item> items, List<Monster> monsters){
        this.roomDesc = roomDesc;
        this.doors = doors;
        this.items = items;
        this.monsters = monsters;
    }


    // Getter-metod för att hämta dörrarna i rummet
	public List<Door> getDoors(){
        return this.doors;
    }
	// Getter-metod för att hämta föremålen i rummet
    public  List<Item> getItems(){
    	return this.items;
    }
    // Getter-metod för att hämta beskrivningen av rummet
    public String getRoomDesc(){
        return this.roomDesc;
    }
    // Getter-metod för att hämta monstren i rummet
	public List<Monster> getMonsters() {
		return this.monsters;
	}


}
