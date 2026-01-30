public class MainMenu {
    String playerName;
    public Horse myHorse;
    public HorseRacingSimulator myHorseRacingSimulator;

    String menuPrompt = "[ PLAYER MENU ]\n1. VIEW HORSE INFO\n2. ENTER A RACE\n3. VIEW RACE STATS\n4. EXIT PROGRAM\nENTER AN INT: ";

    public MainMenu() {
        playerName = Input.getUserString("ENTER YOUR NAME: ").toUpperCase();
        myHorseRacingSimulator = new HorseRacingSimulator(); // creates a new racingsimulator
        
        System.out.println("Welcome " + this.playerName + "! A new horse has arrived at your stable. Choose a name for your new friend!");
        String myHorseName = Input.getUserString("ENTER HORSE'S NAME: ").toUpperCase();
        System.out.println("");
        myHorse = new Horse(myHorseName, Mood.Normal, 3, 1, 1, 1); // creating new horse, default values
    }

    // menu system (pick the choices of what action you wanna take)
    public void run() {
        boolean programRunning = true;

        while(programRunning) {
            int userInt = Input.getUserInt(this.menuPrompt);
            if (userInt == 1)
            {
                myHorse.displayInfo(); //display horse info

            }
            else if (userInt == 2)
            {
                myHorseRacingSimulator.chooseRace(playerName, myHorse); //choose a race (sends playerName info and myHorse info)
            }

            else if (userInt == 3)
            {
                myHorse.displayRaceStats(); // displays wins and losses
            }

            else if (userInt == 4)
            {
                System.out.println("EXITING PROGRAM...");
                programRunning = false;
            }
            else
            {
                System.out.println("Invalid input. Try again.\n");
            }

        }

    }
}
