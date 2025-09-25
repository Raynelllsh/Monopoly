package org.example.model;

import org.example.view.Text;
import org.example.controller.Game;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * Represents the game board containing various squares where players can land.
 * The board consists of different types of squares including properties,
 * chance squares, and special squares like Free Parking and Income Tax.
 */
public class GameBoard {
    private ArrayList<Square> squares; // List of squares on the game board
    private Text text = new Text(); // Text object for displaying messages
    final private int BOARD_SIZE = 20; // Total number of squares on the board

    /**
     * Enum representing property square identifiers on the game board.
     */
    public static enum PROPERTY_SQUARE {
        /**
         * ONE: Enum for property square with square number 1
         */
        ONE(1),
        /**
         * TWO: Enum for property square with square number 2
         */
        TWO(2),
        /**
         * THREE: Enum for property square with square number 4
         */
        THREE(4),
        /**
         * FOUR: Enum for property square with square number 6
         */
        FOUR(6),
        /**
         * FIVE: Enum for property square with square number 7
         */
        FIVE(7),
        /**
         * SIX: Enum for property square with square number 9
         */
        SIX(9),
        /**
         * SEVEN: Enum for property square with square number 11
         */
        SEVEN(11),
        /**
         * EIGHT: Enum for property square with square number 13
         */
        EIGHT(13),
        /**
         * NINE: Enum for property square with square number 14
         */
        NINE(14),
        /**
         * TEN: Enum for property square with square number 16
         */
        TEN(16),
        /**
         * ELEVEN: Enum for property square with square number 17
         */
        ELEVEN(17),
        /**
         * TWELVE: Enum for property square with square number 19
         */
        TWELVE(19);

        private int numVal;

        PROPERTY_SQUARE(int numVal) {
            this.numVal = numVal;
        }

        /**
         * @return getNumVal()
         */
        public int getNumVal() {
            return numVal;
        }
    }

    /**
     * A hashmap to store the properties that must be on the board.
     */
    public static Map<Integer, String[]> propertyList = new HashMap<>();

    /**
     * Retrieves the property list.
     *
     * @return a map containing property information
     */
    public static Map<Integer, String[]> getPropertyList() {
        return propertyList;
    }

    /**
     * Sets the property list with new values.
     *
     * @param propertyList a map containing property information to set
     */
    public static void setPropertyList(Map<Integer, String[]> propertyList) {
        GameBoard.propertyList = propertyList;
    }

    /**
     * Constructs a GameBoard object and initializes the squares array.
     * The board is initialized with null values for each square.
     */
    public GameBoard() {
        squares = new ArrayList<Square>(BOARD_SIZE);
        for (int i = 0; i < BOARD_SIZE; i++) {
            squares.add(null); // Initialize the board with null values first
        }
    }

    /**
     * Sets default board values into the property list.
     * Must call the initialize() method after this to generate the game board.
     */
    public void default_() {
        // Format of map: {k,v} = {tile number, ["name", "price", "rent"]}
        propertyList.put(PROPERTY_SQUARE.ONE.getNumVal(), new String[]{"Central", "800", "90"});
        propertyList.put(PROPERTY_SQUARE.TWO.getNumVal(), new String[]{"Wan Chai", "700", "65"});
        propertyList.put(PROPERTY_SQUARE.THREE.getNumVal(), new String[]{"Stanley", "600", "60"});
        propertyList.put(PROPERTY_SQUARE.FOUR.getNumVal(), new String[]{"Shek O", "400", "10"});
        propertyList.put(PROPERTY_SQUARE.FIVE.getNumVal(), new String[]{"Mong Kok", "500", "40"});
        propertyList.put(PROPERTY_SQUARE.SIX.getNumVal(), new String[]{"Tsing Yi", "400", "15"});
        propertyList.put(PROPERTY_SQUARE.SEVEN.getNumVal(), new String[]{"Shatin", "700", "75"});
        propertyList.put(PROPERTY_SQUARE.EIGHT.getNumVal(), new String[]{"Tuen Mun", "400", "20"});
        propertyList.put(PROPERTY_SQUARE.NINE.getNumVal(), new String[]{"Tai Po", "500", "25"});
        propertyList.put(PROPERTY_SQUARE.TEN.getNumVal(), new String[]{"Sai Kung", "400", "10"});
        propertyList.put(PROPERTY_SQUARE.ELEVEN.getNumVal(), new String[]{"Yuen Long", "400", "25"});
        propertyList.put(PROPERTY_SQUARE.TWELVE.getNumVal(), new String[]{"Tai O", "600", "25"});
    }

    /**
     * Prints the details of a specified property's information.
     *
     * @param x the square number for which to print the property details
     */
    private String printPropertyArray(int x) {
        String[] arr = propertyList.get(x);
        return (" Name: " + arr[0] + " Price: " + arr[1] + " Rent: " + arr[2] + "\n");
    }

    /**
     * <p>METHOD: printGameBoardMaker</p>
     * Method is used to start the editing menu, AKA Game Board Maker
     */
    public void printGameBoardMaker(){
        Scanner scanner = new Scanner(System.in);
        text.printCentered("The following are all editable property information\n");

        // Display current properties
        for (PROPERTY_SQUARE square : PROPERTY_SQUARE.values()) {
            String temp = ("Square Number: " + square.getNumVal());
            temp += "     " + printPropertyArray(square.getNumVal());
            text.printCentered(temp);
        }

        text.printCentered("Enter square number to edit:\n");
        text.printCentered("");

        // Input handling for editing properties
        String sqNum = scanner.nextLine();
        int square_num = Integer.parseInt(sqNum);

        while (!isValidSquare(square_num)) {
            text.printCentered("Invalid input. Try again (Choose one Square Number from below to edit)\n");
            for (PROPERTY_SQUARE square : PROPERTY_SQUARE.values()) {
                text.printCentered("Square Number: " + square.getNumVal());
                printPropertyArray(square.getNumVal());
            }
            text.printCentered("");
            sqNum = scanner.nextLine();
            square_num = Integer.parseInt(sqNum);
        }
        // editing process
        handleEditing(scanner, square_num);


    }
    /**
     * Allows editing of board properties through user input. (This function is used to print the banner)
     */
    public void edit_board() {
        Scanner scanner = new Scanner(System.in);
        text.printCentered("-----------------------------------------------------\n");
        text.printCentered("Welcome to the gameboard edit menu:\n");
        text.printCentered("-----------------------------------------------------\n");
        printGameBoardMaker(); // brings up the editing menu

        // editing completed
        System.out.println("\n");
        text.printCentered("[EXITING GAME BOARD MAKER MENU]\n");
        text.printCentered("[UPDATING CHANGES TO GAMEBOARD]\n");

        // Ask if user wants to save changes
        text.printCentered("Save for board future use? (Y/N)\n");
        text.printCentered("");
        String choice = scanner.next();
        while(!choice.equalsIgnoreCase("y") && !choice.equalsIgnoreCase("n")){
            text.printCentered("Invalid input, please type y/Y for yes and n/N for no.\n");
            text.printCentered("");
            choice = scanner.next();
        }

        if (choice.toLowerCase().equals("y")) {
            Game.saveGameBoard(propertyList); // Call save function
            text.printCentered("[GAMEBOARD SAVED TO LOCAL DISK]\n");
        } else {
            text.printCentered("[SAVE CANCELLED. PROCEED WITH ONE-TIME BOARD]\n");
        }
    }

    /**
     * Checks if a given square number is valid for editing.
     *
     * @param square_num the square number to validate
     * @return true if valid, false otherwise
     */
    private boolean isValidSquare(int square_num) {
        return (square_num == PROPERTY_SQUARE.ONE.getNumVal() ||
                square_num == PROPERTY_SQUARE.TWO.getNumVal() ||
                square_num == PROPERTY_SQUARE.THREE.getNumVal() ||
                square_num == PROPERTY_SQUARE.FOUR.getNumVal() ||
                square_num == PROPERTY_SQUARE.FIVE.getNumVal() ||
                square_num == PROPERTY_SQUARE.SIX.getNumVal() ||
                square_num == PROPERTY_SQUARE.SEVEN.getNumVal() ||
                square_num == PROPERTY_SQUARE.EIGHT.getNumVal() ||
                square_num == PROPERTY_SQUARE.NINE.getNumVal() ||
                square_num == PROPERTY_SQUARE.TEN.getNumVal() ||
                square_num == PROPERTY_SQUARE.ELEVEN.getNumVal() ||
                square_num == PROPERTY_SQUARE.TWELVE.getNumVal());
    }

    /**
     * Handles the editing process for a specified tile based on user input.
     *
     * @param scanner      Scanner object for reading user input
     * @param square_num   The tile number that should be changed
     */
    private void handleEditing(Scanner scanner, int square_num) {
        String edit = "";
        String[] newInfo = new String[3];
        text.printCentered("New Property Name: ");
        edit = scanner.nextLine();
        newInfo[0] = edit;

        text.printCentered("New Price: ");
        edit = scanner.nextLine();
        newInfo[1] = edit;

        text.printCentered("New Rent: ");
        edit = scanner.nextLine();
        newInfo[2] = edit;
        System.out.println();
        text.printCentered("All required information has been provided");
        change_tile(square_num, newInfo);
        text.printCentered(" ");
        System.out.println();
        text.printCentered("Edit another game tile? (Y/N)\n");
        text.printCentered("");
        edit = scanner.nextLine();
        while(!edit.equalsIgnoreCase("y") && !edit.equalsIgnoreCase("n")){
            text.printCentered("Invalid input, please type y/Y for yes and n/N for no.\n");
            text.printCentered("");
            edit = scanner.next();
        }
        if (edit.equalsIgnoreCase("y")){printGameBoardMaker();}
    }

    /**
     * Changes content of a given tile with new content.
     *
     * @param square_num the square number that should be changed
     * @param newInfo the new property information with the format {"Name", "Price", "Rent"}
     * <p>NOTE: Must call the initialize() method after this to ensure the board reflects the changes</p>
     */
    public void change_tile(int square_num, String[] newInfo) {
        Scanner scanner = new Scanner(System.in);
        System.out.println();
        text.printCentered("Please confirm if you would like to change the following: \n");
        String[] initial = propertyList.get(square_num);
        text.printCentered("Property Update Information:\n");
        text.printCentered("Name: " + initial[0] + " ---> " + newInfo[0] + "\n");
        text.printCentered("Price: " + initial[1] + " ---> " + newInfo[1] + "\n");
        text.printCentered("Rent: " + initial[2] + " ---> " + newInfo[2] + "\n");
        text.printCentered("Proceed with changes (Y/N): \n");
        text.printCentered("");

        String choice = scanner.nextLine();
        while(!choice.equalsIgnoreCase("y") && !choice.equalsIgnoreCase("n")){
            text.printCentered("Invalid input, please type y/Y for yes and n/N for no.\n");
            text.printCentered("");
            choice = scanner.next();
        }
        if (choice.toLowerCase().equals("y")) {
            propertyList.replace(square_num, newInfo);
            text.printCentered("[GAMEBOARD UPDATED]. Changes shall be reflected in the next initialization of game board\n");
        } else {
            text.printCentered("Change Aborted\n");
            text.printCentered("\n");
        }
    }

    /**
     * Initializes values for all squares based on the property list.
     * Must call the default_() method before this to ensure there is content in the property list.
     */
    public void initialize() {
        // Add properties to the board as per Table 1
        final int CHANCE = 12;
        final int GOJAIL = 15;
        final int CHANCE2 = 18;
        squares.set(0, new FreeParking(0));
        squares.set(3, new IncomeTax(3));
        squares.set(5, new JustVisiting_InJail(5));
        squares.set(8, new Chance(8));
        squares.set(10, new FreeParking(10));
        squares.set(CHANCE, new Chance(CHANCE));
        squares.set(GOJAIL, new GoToJail(GOJAIL));
        squares.set(CHANCE2, new Chance(CHANCE2));

        for (Map.Entry<Integer, String[]> entry : propertyList.entrySet()) {
            squares.set(entry.getKey(),
                    new Property(entry.getValue()[0],
                            Integer.parseInt(entry.getValue()[1]),
                            Integer.parseInt(entry.getValue()[2]),
                            entry.getKey()));
        }
    }

    /**
     * Returns the size of the game board.
     *
     * @return integer representing the size of the board
     */
    public int getBoardSize() {
        return BOARD_SIZE;
    }

    /**
     * Returns the Square object at a specified position on the board.
     *
     * @param position the position of player on the board
     * @return Square object at that position
     */
    public Square getSquare(int position) {
        return squares.get(position);
    }
}