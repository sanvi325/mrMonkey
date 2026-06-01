public class Setup {
    private static double answer;
    private static int points = 0;
    private static int ppq = 2; //ppg = points per question
    private static int streakCount;
    private static int streakPpq;
    public static String questionGenerator(int choice){
        int num1 = 0 + (int)(Math.random()*10);
        int num2 = 1 + (int)(Math.random()*10);
        int operation;
        String retval = "";
        if (choice == 4)
            operation = (int)(Math.random()*4);
        else
            operation = choice;

        if(operation == 0){
            answer = (double)num1 + num2;
            retval = "What is " + num1 + " + " + num2+ "?";
        }
        if(operation == 1){
            answer = (double)num1 - num2;
            retval =  "What is " + num1 + " - " + num2+ "?";
        }
        if(operation == 2){
            answer = (double)num1 * num2;
            retval =  "What is " + num1 + " * " + num2+ "?";
        }
        if(operation == 3){
            answer = (double)num1/num2;
            answer = (double) Math.round(answer * 100) / 100;
            retval = "What is " + num1 + "/" + num2+ "?";
        }
        return retval;
    }
    public static boolean checkAnswer(double a){
        if(a == answer){
            streakCount++;
            return true;
        }
        streakCount = 0;
        return false;
    }
    public static void addPoints(){
        points += streaks();
    }
    public static int getPpq(){
        return ppq;
    }
    public static int getPoints(){
        return points;
    }
    public static int streaks(){
        if(streakCount == 0){
            streakPpq = ppq;
        }
        else{
            streakPpq = ppq + streakCount;
        }
        return streakPpq;
    }
    public static int spend(int itemPrice){
        points -= itemPrice;
        return points;
    }
    public static int monkeyGetPrice(int monkeyIndex){
        if(monkeyIndex == 0){
            //banana
            return 10;
        }
        if(monkeyIndex == 1){
            return 40;
        }
        if(monkeyIndex == 2){
            return 100;
        }
        if(monkeyIndex == 3){
            return 200;
        }
        if(monkeyIndex == 4){
            return 400;
        }
        if(monkeyIndex == 5){
            return 700;
        }
        if(monkeyIndex == 6){
            return 850;
        }
        if(monkeyIndex == 7){
            return 1000;
        }
        return 0;
    }
    public static void powerUp(int monkeyIndex){
        if (monkeyIndex==0){
            ppq*=2;
        }
        if (monkeyIndex == 1){
            ppq*=3;
        }
        if(monkeyIndex == 2)
            ppq*=4;
        if (monkeyIndex == 3)
            ppq*=5;
        if (monkeyIndex == 4)
            ppq*=6;
        if (monkeyIndex == 5)
            ppq*=7;
        if (monkeyIndex == 6)
            ppq*=8;
        if (monkeyIndex == 7)
            ppq*=9;
    }
}

