
public class HorseRacingSimulator {

    String raceType;
    String player;
    Horse myHorse;
    int daysUntilTheRace = 7;
    boolean horseRacingSimulatorRunning;

    public void chooseRace(String player, Horse myHorse)
    {
        horseRacingSimulatorRunning = true;
        daysUntilTheRace = 7;
        this.player = player;
        this.myHorse = myHorse;
        System.out.println("\n[ CHOOSE RACE ]\nChoose a race to prepare for.");
        System.out.println("1. Sprint Race\n2. Mile Race\n3. Long-Distance Race\n");
        boolean raceNotChosen = true;
        while (raceNotChosen && horseRacingSimulatorRunning) // menu to choose a race to enter
        {
            int userInt = Input.getUserInt("ENTER AN INTEGER: ");
            if (userInt == 1)
            {
                raceType = "SPRINT";
                raceNotChosen = false;
                racePrep();

            }

            else if (userInt == 2)
            {
                raceType = "MILE";
                raceNotChosen = false;
                racePrep();
            }
            else if (userInt == 3)
            {
                raceType = "LONG-DISTANCE";
                raceNotChosen = false;
                racePrep();
            }
            else
            {
                System.out.println("Invalid input. Try again.");
            }
        }

    }

    public int moodScore = 9;

    // preparing to race (u can train or rest)
    public void racePrep()
    {
        if (daysUntilTheRace > 0)
        {
            System.out.println("\n[ RACE PREP ]\nIt's time to prepare for the " + raceType + " RACE!" );
            System.out.println("Days Until Race: " + daysUntilTheRace);
            myHorse.displayInfo();
            System.out.println("[ PREP OPTIONS ]\n1. TRAINING\n2. REST");
            while (daysUntilTheRace > 0 && horseRacingSimulatorRunning) // menu options to choose (train or rest)
            {
                int userInt = Input.getUserInt("ENTER AN INTEGER: ");
                if (userInt == 1)
                {
                    training();
                }

                else if (userInt == 2)
                {
                    System.out.println(myHorse.name + " rested in the stable today.");
                    int randomNumber = Rand.randomInt(1, 4);
                    myHorse.energy += randomNumber;    // u rest by a random amount (1-3)
                    System.out.println("ENERGY went up by " + randomNumber + "!");
                    moodScore += Rand.randomInt(2, 4);
                    daysUntilTheRace -= 1; // this is one action (so it takes one day), so the days until race goes down
                    racePrep();

                }

                else
                {
                    System.out.println("Invalid input. Try again.");
                }
            }
        }
        else
        {
            System.out.println("Time is up! It's race day!");
            System.out.println("This is " + myHorse.name + "'s final stats before the race...");
            myHorse.displayInfo();
            horseRace();
        }
    }
    
    public void training()
    {
        String skill = "NONE"; // placeholder to initialize, meaningless
        System.out.println("\n[ TRAINING ]\n1. TRAIN SPEED\n2. TRAIN STAMINA\n3. TRAIN POWER\n4. BACK");
        boolean trainingNotChosen = true;
        while ((trainingNotChosen) && daysUntilTheRace > 0 && horseRacingSimulatorRunning) //keeps looping cus type of training NEEDS to be chosen and will keep looping as long as daysuntilrace is more than 0
        {
            int randomNumber = 0; // meaningless 0
            int userInt = Input.getUserInt("ENTER AN INTEGER: ");
            System.out.println();
            if (userInt == 1)
            {
                skill = "SPEED";
                randomNumber = Rand.randomInt(1, 4);
                myHorse.speed += randomNumber;
            }
            else if (userInt == 2)
            {
                skill = "STAMINA";
                randomNumber = Rand.randomInt(1, 4);
                myHorse.stamina += randomNumber;
            }
            else if (userInt == 3)
            {
                skill = "POWER";
                randomNumber = Rand.randomInt(1, 4);
                myHorse.power += randomNumber;

            }
            else if (userInt == 4)
            {
                trainingNotChosen = false;
                racePrep(); // sends back to other menu (rest or train)

            }
            else
            {
                trainingNotChosen = false;  // any invalid input detected
                System.out.println("Invalid input. Try again.");
            }

            System.out.println(skill + " increased by " + randomNumber + "!"); // after the loop, tells the player how much the skill increased by

            myHorse.energy -= 1;
            System.out.println("ENERGY went down by 1!"); // energy went down cus training is tiring
            daysUntilTheRace -= 1;  // days went down cus training takes one day

            if (myHorse.energy < 0)        // if energy is less than 0, u overwork ur horse
            {
                System.out.println(myHorse.name + " got injured from being overworked.");
                moodScore = 0;
            }
            else
            {   // after training, horse's mood can change
                int randomMoodNumber = Rand.randomInt(1,3); // if 1, then it means the horse is gnna be happier
                if (randomMoodNumber == 1)
                {
                    moodScore += Rand.randomInt(1,4); // random number the mood goes up by
                }
                else
                {
                    moodScore -= Rand.randomInt(1,3); // if 2, the horse is gnna be more unhappy, random number the mood goes down by
                }
            }

            // if statements to assign the mood of the horse based on the moodScore
            if (moodScore > 15)
            {
                moodScore = 15; // moodscore cannot be more than 15
            }
            if (moodScore <= 3)
            {
                myHorse.mood = Mood.Awful;
            }
            else if (moodScore <= 6)
            {
                myHorse.mood = Mood.Bad;
            }
            else if (moodScore <= 9)
            {
                myHorse.mood = Mood.Normal;
            }
            else if (moodScore <= 12)
            {
                myHorse.mood = Mood.Good;
            }
            else if (moodScore <= 15)
            {
                myHorse.mood = Mood.Great;
            }

            if (myHorse.energy < 0)    // horse energy cannot be less than 0, so it'll js be set to 0 again
            {
               myHorse.energy = 0;
            }

            racePrep();


        }
    }

    public void horseRace()
    {
        int raceDistance = 0;
        float myHorseWinningChances = 0;
        float competitorHorseWinningChance = 0;

        System.out.println("\n[ " + raceType + " RACE ]\nAre you ready to start? Press ENTER (or enter any character) to start.");
        Input.getUserString("");
        boolean horseRaceOngoing = true; // race started

        // sprint: d = 200m
        // mile: d = 1600m
        // long: d = 80 000 m

        if (moodScore == 0)
        {
            moodScore = 1;
        }

        // caluclates the debuff that will be applied in determining the myhorsewinningchances
        float moodDebuff = (float)moodScore / 10;  // https://stackoverflow.com/questions/787700/how-to-make-the-division-of-2-ints-produce-a-float-instead-of-another-int


        while (horseRaceOngoing)
        {
            
            System.out.println("3...");
            System.out.println("2...");
            System.out.println("1...");
            System.out.println(myHorse.name + " ran off!");

            if (raceType.equals("SPRINT"))
            {
                raceDistance = 200;
                myHorseWinningChances = (myHorse.speed + myHorse.power + myHorse.energy) * moodDebuff;
            }
            if (raceType.equals("MILE"))
            {
                raceDistance = 1600;
                myHorseWinningChances = (myHorse.speed + myHorse.power + myHorse.stamina + myHorse.energy) * moodDebuff;
            }
            if (raceType.equals("LONG-DISTANCE"))
            {
                raceDistance = 80000;
                myHorseWinningChances = (myHorse.speed + myHorse.stamina + myHorse.energy) * moodDebuff;
            }

            int loop = 0;
            int divisionNumber = 3; // horse race has 3 sections

            while (loop < 3)
            {
                float randomFloat = Rand.randomFloat(0, myHorseWinningChances + 5);
                competitorHorseWinningChance = randomFloat; // calulates the average competitor's horses winning chance (u js have to beat the number by the last loop)

                // msg prompt for each section of race
                if (myHorseWinningChances > competitorHorseWinningChance)
                {
                    System.out.println("At + " + raceDistance / divisionNumber + "m, " + myHorse.name + " is taking the lead!");
                }
                else
                {
                    System.out.println("At + " + raceDistance / divisionNumber + "m, " + myHorse.name + " is trailing behind!");
                }
                loop += 1;
                divisionNumber -= 1;
            }

            if (myHorseWinningChances > competitorHorseWinningChance) // if our winning chance is greater than the competitors, we won
            {
                System.out.println(myHorse.name + " won!\n");
                myHorse.numberOfRacesWon += 1;  // number of horse wins goes up
            }
            else
            {
                System.out.println(myHorse.name + " lost!\n"); // if not, we lost
                myHorse.numberOfRacesLost += 1; // number of horse losses go up
            }

            horseRaceOngoing = false; // race ended
            horseRacingSimulatorRunning = false;

        }
    }


}


