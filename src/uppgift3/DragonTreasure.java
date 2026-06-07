package uppgift3;

import java.util.Scanner;


public class DragonTreasure{
    Scanner scan = new Scanner(System.in);
    private Dungeon dungeon;
    
    // Konstruktor för att skapa DragonTreasure-objekt och starta spelet
    public DragonTreasure(){
        this.setupGame();
    }
    // Metod för att ställa in spelet och skapa spelare och dungeon
    private void setupGame(){
    	System.out.println("Välkommen Qwazi till din skattjakt.");
    	System.out.println("Du kommer navigera dig genom att använda: \n    N \n V     Ö \n    S\n");
    	System.out.println("Skriv in ditt namn och tryck [enter] för starta nytt spel...");
        //Skapa spelare.
        Player player = new Player(scan.nextLine(), 10, 1);
        System.out.println("Välkommen " + player.getName() + " till Qwazi");

        //Sätt spelaren i dungeon.
        this.dungeon = new Dungeon(player);
    }   
    
    public void endGame(){
        // exit
    }
    // Getter-metod för att hämta Dungeon-objektet
    public Dungeon getDungeon(){
        return this.dungeon;
    }
}
