import java.util.Scanner;
public class BingoCheck {
    public static void main(String[] args) {

        //Create Scanner
        Scanner scanner = new Scanner(System.in);

        //Go through the input until there is none left
        while (scanner.hasNextLine()) {

            //Prepare storing for input values
            //Bingo Pattern storage
            int[][] patternCard = new int[5][5];

            //Pattern Input Handling
            boolean isCrazy = false;
            boolean isStraight = false;

            //Called Numbers
            String numsLine = "";
            String[] stringNums;

            //Line that's being read
            String line = "";

            //Free spot counter
            int freeCount = 0;

            //Bingo Card
            int[][] bingoCard = new int[5][5];

            //Error Handling
            boolean inputError = false;

            //Make sure there aren't any blank lines before the next test
            while (scanner.hasNextLine() && line.isEmpty()) {
                line = scanner.nextLine();
            }

            //Take pattern input
            for (int row = 0; row < 5; row++) {

                //The first row was already read above
                if (row != 0) {
                    if (scanner.hasNextLine()) {
                        line = scanner.nextLine();
                    } else {
                        inputError = true;
                        break;
                    }
                }

                //Separate each number on the row
                stringNums = line.split(" ");

                //Check to make sure there are exactly 5 values
                if (stringNums.length != 5) {
                    inputError = true;
                    continue;
                }

                for (int col = 0; col < 5; col++) {

                    //Make sure the value can actually be turned into an integer
                    try {
                        patternCard[row][col] = Integer.parseInt(stringNums[col]);

                        //Check to make sure it's either a 4, 1, or 0
                        if (patternCard[row][col] == 4) {
                            isCrazy = true;
                        } else if (patternCard[row][col] == 1) {
                            isStraight = true;
                        } else if (patternCard[row][col] != 0) {
                            inputError = true;
                        }

                    } catch (NumberFormatException e) {
                        inputError = true;
                    }
                }
            }

            //Verify that the pattern wasn't both crazy and straight
            if (isCrazy && isStraight) {
                inputError = true;
            }

            //Take in called numbers
            while (scanner.hasNextLine() && numsLine.isEmpty()) {
                numsLine = scanner.nextLine();
            }

            stringNums = numsLine.split(" ");

            //verify that less than or equal to 75 numbers were given
            if (stringNums.length > 75) {
                inputError = true;
            }

            int[] calledNums = new int[stringNums.length];

            //convert from string[] to int[]
            for (int j = 0; j < stringNums.length; j++) {

                //First check to see if input was in "XX" format
                if (stringNums[j].length() != 2) {
                    inputError = true;
                    continue;
                }
                //Now check to see if given input is a number and not a random string
                try {
                    calledNums[j] = Integer.parseInt(stringNums[j]);

                    //check to see that the number given is within the 1-75 range
                    if (!(calledNums[j] >= 1 && calledNums[j] <= 75)) {
                        inputError = true;
                    }
                } catch (NumberFormatException e) {
                    inputError = true;
                }
            }


            //Prepare to take the card input
            line = "";

            //Make sure there aren't any blank lines before the next test
            while (scanner.hasNextLine() && line.isEmpty()) {
                line = scanner.nextLine();
            }

            //Take card input
            for (int row = 0; row < 5; row++) {

                //First row was already read above
                if (row != 0) {
                    if (scanner.hasNextLine()) {
                        line = scanner.nextLine();
                    } else {
                        inputError = true;
                        break;
                    }
                }

                //Separate each value on the row
                stringNums = line.split(" ");

                //Check to make sure there are exactly 5 values
                if (stringNums.length != 5) {
                    inputError = true;
                    continue;
                }

                for (int col = 0; col < 5; col++) {

                    //Make sure card numbers are in XX format
                    if (stringNums[col].length() != 2) {
                        inputError = true;
                        continue;
                    }

                    //Make sure the value is actually a number
                    try {
                        bingoCard[row][col] = Integer.parseInt(stringNums[col]);

                        //check for free spot
                        if (bingoCard[row][col] == 0) {
                            freeCount++;
                        }

                        //Verify column range is in check
                        if (col == 0) {
                            if (!(bingoCard[row][col] <= 15 && bingoCard[row][col] >= 1)) {
                                inputError = true;
                            }
                        }

                        if (col == 1) {
                            if (!(bingoCard[row][col] <= 30 && bingoCard[row][col] >= 16)) {
                                inputError = true;
                            }
                        }

                        if (col == 2) {
                            if (!((bingoCard[row][col] <= 45 && bingoCard[row][col] >= 31)
                                    || bingoCard[row][col] == 0)) {
                                inputError = true;
                            }
                        }

                        if (col == 3) {
                            if (!(bingoCard[row][col] <= 60 && bingoCard[row][col] >= 46)) {
                                inputError = true;
                            }
                        }

                        if (col == 4) {
                            if (!(bingoCard[row][col] <= 75 && bingoCard[row][col] >= 61)) {
                                inputError = true;
                            }
                        }
                    } catch (NumberFormatException e) {
                        inputError = true;
                    }
                }
            }

            //Lastly check to see if there's more or less than one free spot
            if (freeCount == 0 || freeCount > 1) {
                inputError = true;
            }

            //Check to see if there was an input error at all, and if so then print it and move on
            if (inputError) {
                System.out.println("INPUT ERROR");
                continue;
            }

            //Make marked card
            boolean[][] markedCard = new boolean[5][5];

            for (int row = 0; row < 5; row++) {
                for (int col = 0; col < 5; col++) {

                    if (bingoCard[row][col] == 0) {
                        markedCard[row][col] = true;
                    } else {
                        for (int k = 0; k < calledNums.length; k++) {
                            if (bingoCard[row][col] == calledNums[k]) {
                                markedCard[row][col] = true;
                                break;
                            }
                        }
                    }

                }
            }

            //Check to see which type of pattern to check for
            if (isCrazy) {
                crazyCheck(bingoCard, calledNums, patternCard, markedCard);
            }
            else if(isStraight) {
                normalCheck(bingoCard, calledNums, patternCard, markedCard);
            }
            else{
                System.out.println("INPUT ERROR");
            }


//Input testing

            //Basic Input Checking
//        for(int row = 0; row < 5; row++){
//            for(int col = 0; col < 5; col++){
//                System.out.print(patternCard[row][col] + " ");
//            }
//            System.out.println();
//        }
//
//        for(int n : calledNums){
//            System.out.print(n+" ");
//        }

//        System.out.println();
//
//        for(int row = 0; row < 5; row++){
//            for(int col = 0; col < 5; col++){
//                System.out.print(bingoCard[row][col] + " ");
//            }
//            System.out.println();
//        }

//        for(int row = 0; row < 5; row++){
//            for(int col = 0; col < 5; col++){
//                System.out.print(patternCard[row][col] + " ");
//            }
//            System.out.println();
//        }

            //Rotate Check
//        patternCard = rotatePattern(patternCard);
//        System.out.println();
//
//        for(int row = 0; row < 5; row++){
//            for(int col = 0; col < 5; col++){
//                System.out.print(patternCard[row][col] + " ");
//            }
//            System.out.println();
//        }
//        patternCard = rotatePattern(patternCard);
//        System.out.println();
//
//        for(int row = 0; row < 5; row++){
//            for(int col = 0; col < 5; col++){
//                System.out.print(patternCard[row][col] + " ");
//            }
//            System.out.println();
//        }
//        patternCard = rotatePattern(patternCard);
//        System.out.println();
//
//        for(int row = 0; row < 5; row++){
//            for(int col = 0; col < 5; col++){
//                System.out.print(patternCard[row][col] + " ");
//            }
//            System.out.println();
//        }
//        patternCard = rotatePattern(patternCard);
//        System.out.println();
//
//        for(int row = 0; row < 5; row++){
//            for(int col = 0; col < 5; col++){
//                System.out.print(patternCard[row][col] + " ");
//            }
//            System.out.println();
//        }

        }
    }

    //Method to check whether a crazy Bingo is satisfied
    public static void crazyCheck(int[][] bingoCard, int[] calledNums, int[][] patternCard, boolean[][] markedCard){
        int lastNumCalled = calledNums[calledNums.length-1];
        boolean patternBingo = true;


        for(int i = 0; i < 4; i++) {

            for (int row = 0; row < 5; row++) {
                for (int col = 0; col < 5; col++) {
                    if (patternCard[row][col] == 4) {
                        if (!markedCard[row][col]) {
                            patternBingo = false;
                        }
                    }
                    else if (patternCard[row][col] != 0) {
                        System.out.println("INPUT ERROR");
                        return;
                    }
                }
            }

            if(patternBingo){
                for(int row = 0; row < 5; row++){
                    for(int col = 0; col < 5; col++){
                        if(bingoCard[row][col] == lastNumCalled && patternCard[row][col] == 4){
                            System.out.println("VALID BINGO");
                            return;
                        }
                    }
                }
            }

            patternCard = rotatePattern(patternCard);
            patternBingo = true;

        }

        System.out.println("NO BINGO");

    }
    //Method to check whether a straight Bingo is satisfied
    public static void normalCheck(int[][] bingoCard, int[] calledNums, int[][] patternCard, boolean[][] markedCard){
        int lastNumCalled = calledNums[calledNums.length-1];
        boolean lastNumBingo = false;

        //Check to see whether the marked card matches the required bingo pattern
        for(int row = 0; row < 5; row++){
            for(int col = 0; col < 5; col++){
                if(patternCard[row][col] == 1){
                    if(!markedCard[row][col]){
                        System.out.println("NO BINGO");
                        return;
                    }
                }
                else if(patternCard[row][col] != 0){
                    System.out.println("INPUT ERROR");
                    return;
                }
            }
        }

        //Once the marked card is verified to successfully satisfy the pattern, verify the last number
        for(int row = 0; row < 5; row++){
            for(int col = 0; col < 5; col++){
                if(bingoCard[row][col] == lastNumCalled && patternCard[row][col] == 1){
                    lastNumBingo = true;
                }
            }
        }

        if(lastNumBingo){
            System.out.println("VALID BINGO");
        }
        else{
            System.out.println("NO BINGO");
        }
    }
    public static int[][] rotatePattern(int[][] patternCard){

        //newly rotated card
        int [][] newCard = new int[5][5];

        //Variables that traverse through patternCard and plug in numbers into new card in rotating order
        int row1 = 4;
        int col1 = 0;
        for(int row2 = 0; row2 < 5; row2++){
            for(int col2 = 0; col2 < 5; col2++){
                newCard[row2][col2] = patternCard[row1][col1];
                row1--;
            }
            col1++;
            row1=4;
        }

        return newCard;
    }
}

