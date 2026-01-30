

public class Horse {
    public String name;
    public Mood mood;
    public int energy;
    public int speed;
    public int stamina;
    public int power;

    public int numberOfRacesWon;
    public int numberOfRacesLost;

    public Horse(String name, Mood mood, int energy, int speed, int stamina, int power) {
        this.name = name;
        this.mood = mood;
        this.energy = energy;
        this.speed = speed;
        this.stamina = stamina;
        this.power = power;

        numberOfRacesWon = 0;
        numberOfRacesLost = 0;

    }

    public void displayInfo() {
        System.out.println("\n[ HORSE INFO ]");
        System.out.println("NAME: " + name);
        System.out.println("MOOD: " + String.valueOf(mood));
        System.out.println("ENERGY: " + energy);
        System.out.println("SPEED: " + speed);
        System.out.println("STAMINA: " + stamina);
        System.out.println("POWER: " + power);
        System.out.println();
    }

    public void displayRaceStats()
    {
        System.out.println("\n[ RACE STATS ]");
        System.out.println("NUMBER OF RACES WON: " + numberOfRacesWon);
        System.out.println("NUMBER OF RACES LOST: " + numberOfRacesLost);
        System.out.println();

    }
}
