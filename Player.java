import java.util.Random;

public class Player{
	int chips;
	String name;

	public Player(String name){
		this.name = name;
		Random rand = new Random();
		this.chips = (rand.nextInt(40) + 1) * 5;
	}

	public void status(){
		System.out.println(this.name + " has " + this.chips + " chips.");
	}
}
