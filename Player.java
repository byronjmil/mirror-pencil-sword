import java.util.Random;

public class Player {
    int chips;

    public Player (){
        Random rand = new Random();
        this.chips = (rand.nextInt(40) + 1) * 5;
    }
    public void hi() {
        System.out.println("Hello, Java on macOS!");
        System.out.println(this.chips);
    }
}
