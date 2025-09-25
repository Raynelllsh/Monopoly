package org.example.view;

import org.example.model.GameBoard;
import org.example.model.GameBoard.PROPERTY_SQUARE;
import org.example.model.Player;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import static org.example.model.GameBoard.propertyList;
import static org.example.model.GameBoard.PROPERTY_SQUARE;

/**
 * <p>CLASS: Defines objects needed for making the game board</p>
 */
public class MonopolyCLI {
    // ALL COLOUR CODES USED
    /**
     * saving standard colour
     */
    public static final String RESET = "\u001B[0m";
    /**
     * colour code for RED
     */
    public static final String RED = "\u001B[41m";
    /**
     * colour code for BLUE
     */
    public static final String BLUE = "\u001B[44m";
    /**
     * colour code for YELLOW
     */
    public static final String YELLOW = "\u001B[43m";
    /**
     * colour code for GREEN
     */
    public static final String GREEN = "\u001B[42m";
    /**
     * colour code for ORANGE
     */
    public static final String ORANGE = "\u001B[48;5;208m";
    /**
     *
     */
    public static final int SQUARE_WIDTH = 18;
//---------------------------------------------------------------------------------------------------------------------
    // HELPER FUNCTIONS
    /**
     * <p>METHOD: addString() = simulates append function for String[]</p>
     * @param size the size of the string array
     * @param arr the string array
     * @param element the element to be added
     * @return extended string array with 'element' appended
     */
    public static char[] addString(int size, char arr[], char element){
        int i;
        char newarr[] = new char[size + 1];
        for (i = 0; i < size; i++)
            newarr[i] = arr[i];
        newarr[size] = element;
        return newarr;
    }
    /**
     * <p>METHOD: printPlayer() = prints content of string [] for player position</p>
     * @param arr the string array to be printed
     */
    private static void printPlayer(char[] arr, int length){
        for (int i = 0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        for (int j = length; j<SQUARE_WIDTH; j++){System.out.print(" ");}
    }
    /**
     * <p>METHOD: printedProperty() = prints property name</p>
     * @param squareNum the number of square on board
     * @return property name to be printed on board
     */
    private static String printedProperty (int squareNum){
        String name = propertyList.get(squareNum)[0];
        for (int j = name.length(); j<SQUARE_WIDTH; j++){name+=" ";}
        return name;
    }
    /**
     * <p>METHOD: printedRent() = prints property rent</p>
     * @param squareNum the number of square on board
     * @return property rent to be printed on board
     */
    private static String printedRent (int squareNum){
        String rent = "HKD "+propertyList.get(squareNum)[1];
        for (int j = rent.length(); j<SQUARE_WIDTH; j++){rent+=" ";}
        return rent;
    }
    //    private static void printFrontSpace (int squareNum, Map<Integer, String[]> positionMap){
//        for (int j = positionMap.get(squareNum).length+1; j<9; j++){System.out.print(" ");}
//    }
    private static void printEndSpace (int squareNum, Map<Integer, String[]> positionMap){
        for (int j = positionMap.get(squareNum).length+1; j<SQUARE_WIDTH; j++){System.out.print(" ");}
    }
// --------------------------------------------------------------------------------------------------------------------
    // MAIN PRINTING FUNCTION
    /**
     * <p>METHOD: printMonopolyBoard() = prints the board</p>
     * @param players ArrayList containing details of all players
     * @param playerCount no. of active players
     */
    public static void printMonopolyBoard(ArrayList<Player> players, int playerCount) {
        //getting position of all players and storing into map
        Map<Integer, char[]> positionMap = new HashMap<Integer, char[]>();
        for (int i = 0; i<playerCount ; i++) {
            if (positionMap.containsKey(players.get(i).getPosition())){
                int key = players.get(i).getPosition();
                char[] arr = positionMap.get(players.get(i).getPosition());
                int size = arr.length;
                char name = players.get(i).getId();
                char[] str = addString(size,arr,name);
                positionMap.replace(key, str);
            }
            else{positionMap.put(players.get(i).getPosition(), new char[]{players.get(i).getId(),});}
        }

        // Top row
        System.out.println();
        System.out.println("\t\t\t         11                  12                13                 14                 15                 16");
        System.out.println("\t\t\t+------------------+------------------+------------------+------------------+------------------+------------------+");
        System.out.println("\t\t\t|                  |                  |                  |                  |                  |                  |");
        System.out.println("\t\t\t|FREE              |" + BLUE + printedProperty(PROPERTY_SQUARE.SEVEN.getNumVal()) + RESET + "|                  |" + BLUE + printedProperty(PROPERTY_SQUARE.EIGHT.getNumVal()) + RESET + "|" + BLUE + printedProperty(PROPERTY_SQUARE.NINE.getNumVal()) + RESET + "|GO TO             |");
        System.out.println("\t\t\t|PARKING           |" + BLUE + printedRent(PROPERTY_SQUARE.SEVEN.getNumVal()) + RESET + "|CHANCE            |" + BLUE + printedRent(PROPERTY_SQUARE.EIGHT.getNumVal()) + RESET + "|" + BLUE + printedRent(PROPERTY_SQUARE.NINE.getNumVal()) + RESET + "|JAIL              |");

        // Printing player position in top row of board
        System.out.print("\t\t\t|");
        int start = PROPERTY_SQUARE.SEVEN.getNumVal()-1; // 10
        int end = PROPERTY_SQUARE.NINE.getNumVal()+1; // 15

        for (int x=start; x<=end; x++){
            if (positionMap.containsKey(x)){
                printPlayer(positionMap.get(x), positionMap.get(x).length*2);
//                for (int j = positionMap.get(x).length+1; j<9; j++){System.out.print(" ");}
                System.out.print("|");
            }
            else{System.out.print("                  |");}
        }
        System.out.println();
        System.out.println("\t\t\t+------------------+------------------+------------------+------------------+------------------+------------------+");

        // Middle rows
        for (int i = 0; i < 4; i++) {
            System.out.println("\t\t\t|                  |                                                                           |                  |");
            if (i == 0) {
                System.out.print("\t\t\t|" + RED + printedProperty(PROPERTY_SQUARE.SIX.getNumVal()) + RESET + "|                                                                           |" + YELLOW + printedProperty(PROPERTY_SQUARE.TEN.getNumVal()) + RESET + "|\n");
                System.out.print("\t\t\t|" + RED + printedRent(PROPERTY_SQUARE.SIX.getNumVal()) + RESET + "|                                                                           |" + YELLOW + printedRent(PROPERTY_SQUARE.TEN.getNumVal()) + RESET + "|\n");
                if (positionMap.containsKey(PROPERTY_SQUARE.SIX.getNumVal())){
                    System.out.print("\t\t\t|");
                    printPlayer(positionMap.get(PROPERTY_SQUARE.SIX.getNumVal()), positionMap.get(PROPERTY_SQUARE.SIX.getNumVal()).length*2); // square 9
//                    for (int j = positionMap.get(9).length+1; j<9; j++){System.out.print(" ");}
                    System.out.print("|                                                                           ");
                }
                else {System.out.print("\t\t\t|                  |                                                                           ");}
                if (positionMap.containsKey(PROPERTY_SQUARE.TEN.getNumVal())){
                    System.out.print("|");
                    printPlayer(positionMap.get(PROPERTY_SQUARE.TEN.getNumVal()), positionMap.get(PROPERTY_SQUARE.TEN.getNumVal()).length*2); // square 16
//                    for (int j = positionMap.get(9+7).length+1; j<9; j++){System.out.print(" ");}
                    System.out.print("|");
                } else{System.out.print("|                  |");}
                System.out.print("\n");

            } else if (i == 1) {
                System.out.print("\t\t\t|                  |                                                                           |" + YELLOW + printedProperty(PROPERTY_SQUARE.ELEVEN.getNumVal()) + RESET + "|\n");
                System.out.print("\t\t\t|CHANCE            |                                                                           |" + YELLOW + printedRent(PROPERTY_SQUARE.ELEVEN.getNumVal()) + RESET + "|\n");
                if (positionMap.containsKey(8)){
                    System.out.print("\t\t\t|");
                    printPlayer(positionMap.get(8), positionMap.get(8).length*2);
//                    for (int j = positionMap.get(8).length+1; j<9; j++){System.out.print(" ");}
                    System.out.print("|                                                                           ");
                }
                else {System.out.print("\t\t\t|                  |                                                                           ");}
                if (positionMap.containsKey(PROPERTY_SQUARE.ELEVEN.getNumVal())){
                    System.out.print("|");
                    printPlayer(positionMap.get(PROPERTY_SQUARE.ELEVEN.getNumVal()), positionMap.get(PROPERTY_SQUARE.ELEVEN.getNumVal()).length*2); // SQUARE 17
//                    for (int j = positionMap.get(PROPERTY_SQUARE.ELEVEN.getNumVal()).length+1; j<9; j++){System.out.print(" ");}
                    System.out.print("|");
                } else{System.out.print("|                  |");}
                System.out.print("\n");

            } else if (i == 2) {
                // SQUARE 7
                System.out.print("\t\t\t|" + RED + printedProperty(PROPERTY_SQUARE.FIVE.getNumVal()) + RESET + "|                                                                           |                  |\n");
                System.out.print("\t\t\t|" + RED + printedRent(PROPERTY_SQUARE.FIVE.getNumVal()) + RESET + "|                             M O N O P O L Y                               |CHANCE            |\n");
                if (positionMap.containsKey(PROPERTY_SQUARE.FIVE.getNumVal())){
                    System.out.print("\t\t\t|");
                    printPlayer(positionMap.get(PROPERTY_SQUARE.FIVE.getNumVal()), positionMap.get(PROPERTY_SQUARE.FIVE.getNumVal()).length*2);
//                    for (int j = positionMap.get(7).length+1; j<9; j++){System.out.print(" ");}
                    System.out.print("|                                                                           ");
                }
                else {System.out.print("\t\t\t|                  |                                                                           ");}
                if (positionMap.containsKey(PROPERTY_SQUARE.ELEVEN.getNumVal()+1)){
                    int square_num = PROPERTY_SQUARE.ELEVEN.getNumVal()+1; // square = 18
                    System.out.print("|");
                    printPlayer(positionMap.get(square_num), positionMap.get(square_num).length*2);
//                    for (int j = positionMap.get(square_num).length+1; j<9; j++){System.out.print(" ");}
                    System.out.print("|");
                } else{System.out.print("|                  |");}
                System.out.print("\n");
            } else {
                System.out.print("\t\t\t|" + RED + printedProperty(PROPERTY_SQUARE.FOUR.getNumVal()) + RESET + "|                                                                           |" + YELLOW + printedProperty(PROPERTY_SQUARE.TWELVE.getNumVal()) + RESET + "|\n");
                System.out.print("\t\t\t|" + RED + printedRent(PROPERTY_SQUARE.FOUR.getNumVal()) + RESET + "|                                                                           |" + YELLOW + printedRent(PROPERTY_SQUARE.TWELVE.getNumVal()) + RESET + "|\n");
                if (positionMap.containsKey(PROPERTY_SQUARE.FOUR.getNumVal())){
                    int square_num = PROPERTY_SQUARE.FOUR.getNumVal();
                    System.out.print("\t\t\t|");
                    printPlayer(positionMap.get(square_num), positionMap.get(square_num).length*2);
//                    for (int j = positionMap.get(6).length+1; j<9; j++){System.out.print(" ");}
                    System.out.print("|                                                                           ");
                }
                else {System.out.print("\t\t\t|                  |                                                                           ");}
                if (positionMap.containsKey(PROPERTY_SQUARE.TWELVE.getNumVal())){
                    int square_num = PROPERTY_SQUARE.TWELVE.getNumVal();
                    System.out.print("|");
                    printPlayer(positionMap.get(square_num), positionMap.get(square_num).length*2);
//                    for (int j = positionMap.get(square_num).length+1; j<9; j++){System.out.print(" ");}
                    System.out.print("|");
                } else{System.out.print("|                  |");}
                System.out.print("\n");
                continue;
            }
            System.out.println("\t\t\t+------------------+                                                                           +------------------+");
        }

        // Bottom row
        System.out.println("\t\t\t+------------------+------------------+------------------+------------------+------------------+------------------+");
        System.out.println("\t\t\t|                  |                  |                  |                  |                  |                  |");
        System.out.println("\t\t\t|JAIL              |" + BLUE + printedProperty(PROPERTY_SQUARE.THREE.getNumVal()) + RESET + "|INCOME            |" + BLUE + printedProperty(PROPERTY_SQUARE.TWO.getNumVal()) + RESET + "|" + BLUE + printedProperty(PROPERTY_SQUARE.ONE.getNumVal()) + RESET + "|" + GREEN + "GO                " + RESET + "|");
        System.out.println("\t\t\t|" + ORANGE + "VISITING          " + RESET + "|" + BLUE + printedRent(PROPERTY_SQUARE.THREE.getNumVal()) + RESET + "|TAX               |" + BLUE + printedRent(PROPERTY_SQUARE.TWO.getNumVal()) + RESET + "|" + BLUE + printedRent(PROPERTY_SQUARE.ONE.getNumVal()) + RESET + "|" + GREEN + "players           " + RESET + "|");

        System.out.print("\t\t\t|");
        for (int x=5; x>=0; x--){
            if (positionMap.containsKey(x)){
                printPlayer(positionMap.get(x), positionMap.get(x).length*2);
//                for (int j = positionMap.get(x).length+1; j<9; j++){System.out.print(" ");}
                System.out.print("|");
            }
            else{System.out.print("                  |");}
        }
        System.out.println();
        System.out.println("\t\t\t+------------------+------------------+------------------+------------------+------------------+------------------+");
        System.out.println("\t\t\t         6                  5                  4                  3                   2                  1");
    }
}
