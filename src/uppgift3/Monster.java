	package uppgift3;
	
public class Monster{
	private String name;
	private int healtPoints;
	private int damage;
	private String monsterDesc;
	
	//Konstruktor för att skapa ett monster med givet namn, hälsa, skada och beskrivning
	public Monster(String name,int healtPoints, int damage, String monsterDesc) {
		this.name = name;
		this.healtPoints = healtPoints;
		this.damage = damage;
		this.monsterDesc = monsterDesc;
	}
	// Getter-metod för att hämta namnet på monstret
	public String getName(){
		return name;
	}
	//Setter-metod för att sätta namnet på monstret
	public void setName(String name){
		this.name = name;
	}
	//Getter-metod för att hämta hälsopunkterna för monstret
	public int getHealtPoints() {
		return healtPoints;
	}
	// Setter-metod för att minska hälsopunkterna baserat på given skada
	public void setHealtPoints(int damage){
	    this.healtPoints -= damage;
	    if (this.healtPoints <= 0) {
	        this.healtPoints = 0; // Begränsa livet till 0 för att undvika negativa värden
	    }
	}
	//Getter-metod för att hämta skadan som monstret kan göra
	public int getDamage(){
		return damage;
	}
	//Setter-metod för att sätta skadan som monstret kan göra
	public void setDamage(int damage){
		this.damage = damage;
	}
	//Getter-metod för att hämta beskrivningen av monstret
	public String getMonsterDesc(){
		return monsterDesc;
	}
	//Setter-metod för att sätta beskrivningen av monstret
	public void setMonsterDesc(String monsterDesc){
		this.monsterDesc = monsterDesc;
		
		}
	}
