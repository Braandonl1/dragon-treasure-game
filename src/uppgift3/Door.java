package uppgift3;

public class Door{
    private char position;
    private boolean locked;
    private Room nextRoom;

 // Konstruktor för att skapa Door-objekt med position, låsstatus och nästa rum
    public Door(char position, boolean locked, Room nextRoom){
        this.position = position;
        this.locked = locked;
        this.nextRoom = nextRoom;
    }
    // Getter-metod för att hämta låsstatus
    public boolean isLocked(){
        return this.locked;
    }
    // Getter-metod för att hämta positionen
    public char getPosition(){
        return this.position;
    }
    // Getter-metod för att hämta nästa rum
    public Room select(){
        return this.nextRoom;
    }
}
