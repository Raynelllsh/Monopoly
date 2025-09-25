package org.example.controller;

import org.example.model.GameBoard;
import org.example.model.Player;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;
import org.example.view.Text;
import java.lang.reflect.Type;
import java.io.FileWriter;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Map;
import java.util.ArrayList;
import java.util.Scanner;
import static org.example.model.GameBoard.propertyList;
import static org.example.view.MonopolyCLI.printMonopolyBoard;

/**
 * The Game class manages the main gameplay loop, including player turns, saving and loading games,
 * and interactions with the game board.
 */
public class Game {
    /**
     * List of players participating in the game.
     */
    private ArrayList<Player> players;

    /**
     * The game board containing all the squares and properties.
     */
    private GameBoard gameBoard;

    /**
     * Scanner for reading user input from the console.
     */
    private static Scanner scanner;

    /**
     * Number of players in the game.
     */
    private int playerCount;

    /**
     * Index of the current player's turn.
     */
    private int playerTurn;

    /**
     * Count of rounds completed in the game.
     */
    private int roundCount;

    /**
     * The fee a player must pay to get out of jail.
     */
    final private int JAIL_FEE = 150;

    /**
     * Text object for displaying messages and screens.
     */
    private static Text text = new Text();

    /**
     * Inner class representing saved game data.
     */
    public class SavedData {
        private ArrayList<Player> players;
        private Map<Integer, String[]> propertyList;

        /**
         * @return getplayers()
         */
        public ArrayList<Player> getPlayers() {
            return players;
        }

        /**
         * @param players list
         */
        public void setPlayers(ArrayList<Player> players) {
            this.players = players;
        }

        /**
         * @return hashmap
         */
        public Map<Integer, String[]> getPropertyList() {
            return propertyList;
        }

        /**
         * @param propertyList set
         */
        public void setPropertyList(Map<Integer, String[]> propertyList) {
            this.propertyList = propertyList;
        }
    }

    /**
     * Constructs a new Game instance, initializing the players, game board, and other variables.
     */
    public Game() {
        players = new ArrayList<Player>();
        scanner = new Scanner(System.in);
        gameBoard = new GameBoard();
        playerTurn = 0;
        roundCount = 0;
    }

    /**
     * Starts the main gameplay loop, handling player turns and game progression.
     */
    private void play() {
        boolean gameLoop = true;
        for (int i = playerTurn; i < playerCount; i = ++i % playerCount) {
            if (roundCount == 100){
                text.printCentered ("CONGRATULATIONS! YOU HAVE COMPLETED 100 ROUNDS\n");
                text.printCentered ("This marks the end of the game\n");
                System.out.println();
                System.out.println();
                text.printCentered ("WINNERS:\n");
                int tempmax = players.get(i).getMoney();
                for (Player pp : players){
                    if(pp.getMoney() > tempmax){
                        tempmax = pp.getMoney();
                    }
                }
                String[] winners;
                for(Player pp : players){
                    if(pp.getMoney() == tempmax){

                    }
                }
            }
            printMonopolyBoard(players, playerCount);
            Player activePlayer = players.get(i);
            String balanceString = "Money of players (in order are): |";
            String positionString = "Position of players (in order are): |";
            for (int j = 0; j < playerCount; j++) {
                balanceString += (players.get(j).getName() + " : " + players.get(j).getMoney() + " | ");
            }
            for (int j = 0; j < playerCount; j++) {
                positionString += (players.get(j).getName() + " : " + (players.get(j).getPosition() + 1) + " | ");
            }

            text.printCentered(balanceString + "\n");
            text.printCentered(positionString + "\n");

            if (activePlayer.getMoney() <= 0) {
                // Skip turn if player has no money
                continue;
            }

            text.printCentered(activePlayer.getName() + " turn\n");
            String command = text.commandOption();
            boolean commandLoop = true;

            while (commandLoop) {
                switch (command) {
                    case "1": // Roll dice
                        if (activePlayer.isInJail()) {
                            // Pay or roll to get out of jail
                            // TODO: Add user decision for paying or rolling/
                            text.printCentered("[SYS MESSAGE] Current jail Time: "+ activePlayer.getJailTime()+ "\n");
                            text.printCentered("Player"+activePlayer.getId()+" is in Jail!\n");
                            if (activePlayer.getMoney()-JAIL_FEE > 0) {
                                text.printCentered("The Jail Fee is " + JAIL_FEE + "\n");
                                text.printCentered("You currently have enough money to get out of Jail\n");
                                text.printCentered("Pay and get out of jail (y/n)?\n");
                                text.printCentered("");
                                String option = scanner.nextLine();
                                while (!option.equalsIgnoreCase("y") && !option.equalsIgnoreCase("n")) {
                                    text.printCentered("Invalid Input! Please enter Y/y or N/n.\n");
                                    text.printCentered("");
                                    option = scanner.nextLine();
                                }
                                if (option.equalsIgnoreCase("y")) {
                                    text.printCentered("Removing the Jail Fee of " + JAIL_FEE + " from your balance\n");
                                    activePlayer.setMoney(activePlayer.getMoney() - JAIL_FEE);
                                    activePlayer.getOutJail();
                                    text.printCentered("Player " + activePlayer.getId() + " has gotten out of jail!\n");
                                } else {
                                    text.printCentered("You have opted not to pay the Jail Fee\n");
                                }
                            }
                        }
                        // Roll dice
                        text.printCentered("Rolling dice\n");
                        int dice1 = (int) (Math.random() * 3) + 1;
                        int dice2 = (int) (Math.random() * 3) + 1;
                        text.printCentered("Rolled " + dice1 + " & " + dice2 + "\n");
                        // Skip turn if in jail and didn't roll doubles
                        if (activePlayer.isInJail() && dice1 == dice2) {
                            text.printCentered("CONGRATULATIONS: You have rolled doubles\n");
                            activePlayer.getOutJail();
                            commandLoop = false;
                            break;

                            //continue; // you don't need this line
                        }else if (activePlayer.isInJail() && activePlayer.getJailTime() == 1){
                            text.printCentered("CONGRATULATIONS: You have waited 3 turns and can leave jail\n");
                            activePlayer.getOutJail();
                            commandLoop = false;
                            break;
                        }else if (activePlayer.isInJail()){
                            text.printCentered("UNFORTUNATELY: You did not roll doubles\n");
                            activePlayer.setJailTime(activePlayer.getJailTime() - 1);
                            text.printCentered("You now have "+ activePlayer.getJailTime()+ " time left in Jail\n");
                            System.out.println();
                            commandLoop = false;
                            break;
                        }
                        // Move player by rolled value
                        activePlayer.move(dice1 + dice2, gameBoard.getBoardSize());
                        text.printCentered("Player "+activePlayer.getName() +": "+ activePlayer.getId() + " moves forward "+ dice1+dice2+" spaces\n");
                        // Perform action on the square landed
                        gameBoard.getSquare(activePlayer.getPosition()).land(activePlayer);
                        commandLoop = false;
                        break;
                    case "2": // View properties owned
                        text.printCentered("Properties owned:\n");
                        for (int k = 0; k < playerCount; k++) {
                            String temp = players.get(k).getName() + ": [";
                            for (int l = 0; l < players.get(k).getPropertiesOwned().size(); l++) {
                                temp += players.get(k).getPropertiesOwned().get(l).getName() + ", ";
                            }
                            if (temp.substring(temp.length() - 2).equals(", ")) {
                                text.printCentered(temp.substring(0, temp.length() - 2) + "]\n");
                            } else {
                                text.printCentered(temp + " ]\n");
                            }
                        }
                        System.out.println();
                        command = text.commandOption();
                        break;
                    case "3": // Save game
                        saveGame(players, propertyList);
                        command = text.commandOption();
                        break;
                    case "4": // Help
                        text.helpScreen();
                        command = text.commandOption();
                        break;
                    case "5": // Exit game
                        gameLoop = false;
                        commandLoop = false;
                        System.out.println();
                        text.printCentered("Exiting the game.\n");
                        break;
                }
                // clearScreen(); // Uncomment if method is implemented
            }

            if (!gameLoop) {
                break;
            }
            text.printCentered("Press enter to end turn\n");
            text.printCentered("");
            scanner.nextLine();
            roundCount++;
        }
    }

    /**
     * Saves the current game state to a file.
     *
     * @param players      The list of players to save.
     * @param propertyList The list of properties to save.
     */
    public void saveGame(ArrayList<Player> players, Map<Integer, String[]> propertyList) {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();

        JsonObject jsonObject = new JsonObject();

        jsonObject.add("players", gson.toJsonTree(players));
        jsonObject.add("propertyList", gson.toJsonTree(propertyList));

        text.printCentered("Please name your save file: ");
        String temp = scanner.nextLine();

        String folderName = "savedgames";

        File folder = new File(folderName);
        if (!folder.exists()) {
            folder.mkdirs();
        }

        String filePath = folderName + File.separator + temp;

        try (FileWriter writer = new FileWriter(filePath)) {
            gson.toJson(jsonObject, writer);
            text.printCentered("Game was successfully saved\n");
        } catch (IOException e) {
            text.printCentered("An error occurred while saving\n");
            e.printStackTrace();
        }
    }

    /**
     * Loads a saved game state from a file.
     */
    public void loadGame() {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();

        String folderName = "savedgames";

        File folder = new File(folderName);
        if (folder.exists() && folder.isDirectory()) {
            File[] files = folder.listFiles();
            if (files != null) {
                text.printCentered("Files in the folder '" + folderName + "':\n");
                for (File file : files) {
                    if (file.isFile()) {
                        text.printCentered(file.getName());
                    }
                    System.out.println("\n");
                }
            } else {
                text.printCentered("The folder is empty.\n");
            }
        }
        scanner.nextLine();
        text.printCentered("Please type the save file you want to load:");
        String temp = scanner.nextLine();

        File fileToLoad = new File(folderName, temp);
        if (!fileToLoad.exists() || !fileToLoad.isFile()) {
            text.printCentered("File name is not found\n");
            loadGame();
        }

        String filePath = folderName + File.separator + temp;

        try (FileReader reader = new FileReader(filePath)) {
            JsonObject jsonObject = JsonParser.parseReader(reader).getAsJsonObject();

            Type playerListType = new TypeToken<ArrayList<Player>>() {}.getType();
            players = gson.fromJson(jsonObject.get("players"), playerListType);

            Type propertyListType = new TypeToken<Map<Integer, String[]>>() {}.getType();
            propertyList = gson.fromJson(jsonObject.get("propertyList"), propertyListType);

            playerCount = players.size();

            text.printCentered("Game has been successfully loaded!\n");
        } catch (IOException e) {
            e.printStackTrace();
            text.printCentered("An error has occurred when loading\n");
        }
        gameBoard.initialize();
    }

    /**
     * Saves the current game board configuration to a file.
     *
     * @param propertyList The list of properties to save.
     */
    public static void saveGameBoard(Map<Integer, String[]> propertyList) {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();

        JsonObject jsonObject = new JsonObject();

        jsonObject.add("propertyList", gson.toJsonTree(propertyList));

        text.printCentered("Please name your saved gameboard file: ");
        String temp = scanner.nextLine();

        String folderName = "savedboards";

        File folder = new File(folderName);
        if (!folder.exists()) {
            folder.mkdirs();
        }

        String filePath = folderName + File.separator + temp;

        try (FileWriter writer = new FileWriter(filePath)) {
            gson.toJson(jsonObject, writer);
            text.printCentered("GameBoard was successfully saved\n");
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("An error has occurred when saving");
        }
    }

    /**
     * Loads a saved game board configuration from a file.
     */
    public void loadGameBoard() {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();

        String folderName = "savedboards";

        File folder = new File(folderName);
        if (folder.exists() && folder.isDirectory()) {
            File[] files = folder.listFiles();
            if (files != null) {
                text.printCentered("Files in the folder '" + folderName + "':\n");
                for (File file : files) {
                    if (file.isFile()) {
                        text.printCentered(file.getName());
                    }
                    System.out.println("\n");
                }
            } else {
                text.printCentered("The folder is empty.\n");
            }
        }
        text.printCentered("Please type the save board you want to load:");
        String temp = scanner.nextLine();

        File fileToLoad = new File(folderName, temp);
        if (!fileToLoad.exists() || !fileToLoad.isFile()) {
            text.printCentered("File name is not found\n");
            loadGame();
        }

        String filePath = folderName + File.separator + temp;

        try (FileReader reader = new FileReader(filePath)) {
            JsonObject jsonObject = JsonParser.parseReader(reader).getAsJsonObject();

            Type propertyListType = new TypeToken<Map<Integer, String[]>>() {}.getType();
            propertyList = gson.fromJson(jsonObject.get("propertyList"), propertyListType);
        } catch (IOException e) {
            e.printStackTrace();
            text.printCentered("An error has occurred when loading gameboard\n");
        }
        gameBoard.initialize();
    }

    /**
     * Starts a new game by initializing players and the game board.
     */
    private void newGame() {
        // Ask for player count
        scanner.nextLine();
        text.printCentered("How many players? (Number between 2-6)\n");
        text.printCentered("");
        String temp = scanner.nextLine();
        while (!(temp.equals("2") || temp.equals("3") || temp.equals("4") || temp.equals("5") || temp.equals("6"))) {
            text.printCentered("Invalid input. Try again (Number between 2-6)\n");
            text.printCentered("");
            temp = scanner.nextLine();
        }
        playerCount = Integer.parseInt(temp);
        // Input player details
        for (int i = 0; i < playerCount; i++) {
            text.printCentered("Input player " + (char) ('A' + i) + " name:");
            String newName = scanner.next();

            players.add(new Player(newName, (char) ('A' + i)));
        }
        scanner.nextLine();
        text.printCentered("Choose your game board (enter choice number):\n");
        text.printCentered("1. Default   2. Make Custom Board   3. Load Custom Board\n");
        text.printCentered("");
        String board = scanner.nextLine();
        while (!(board.equals("1") || board.equals("2") || board.equals("3"))) {
            text.printCentered("Invalid input. Try again (Choose between options 1,2, or 3)\n");
            text.printCentered("");
            board = scanner.nextLine();
        }
        gameBoard.default_(); // This line should be replaced later
        if (board.equals("1")) {
            System.out.println();
            text.printCentered("[LOADING DEFAULT GAME SETTINGS]\n");
            System.out.println();
            // gameBoard.default_(); // Uncomment if needed
        } else if (board.equals("2")) {
            // Call the save gameboard feature here (if user wants to save)
            text.printCentered("[BUILDING NEW GAME BOARD]\n");
            System.out.println();
            gameBoard.edit_board();
        } else {
            // Call the load gameboard feature here
            text.printCentered("Explore the collection of custom boards from our previous saved games!\n");
            loadGameBoard();
        }

        text.printCentered("[LOAD SUCCESSFUL] Game begins now!\n");
        text.printCentered("\n");
        gameBoard.initialize();

        // THE BELOW IS FOR TESTING PURPOSES ONLY (how to use edit gameboard)
        // printMonopolyBoard(players, playerCount);
        // System.out.println("[TESTING GAME] Edit Gameboard");
        // System.out.println("Changing Square 1: From Central to Dubai. Price = 900. Rent = 500");
        // gameBoard.change_tile(1, new String[] {"Dubai", "900", "500"});
        // gameBoard.initialize();
        // printMonopolyBoard(players, playerCount);
        // System.out.println("[TESTING GAME] DID IT WORK?");
    }

    // Uncomment if clearScreen method is implemented
    // /**
    //  * Clears the console screen.
    //  */
    // public static void clearScreen() {
    //     try {
    //         Runtime.getRuntime().exec("cls");
    //     } catch (Exception e) {
    //         e.printStackTrace();
    //     }
    // }


    /**
     * Starts the game, handling user input for new game, load game, help, or exit.
     */
    public void run() {
        // Ask for new or load
        String input;
        text.logoScreen();
        text.startScreen();
        input = scanner.next();
        while (!input.equals("1") && !input.equals("2")  && !input.equals("4")) {
            if(input.equals("3")){
                text.helpScreen();
                text.startScreen();
            }
            else {
                text.printCentered("Invalid input, please enter 1 for new game, 2 for load game, 3 for help and 4 for exit game.\n");
            }
            input = scanner.next();
        }
        if (input.equals("1")) {
            newGame();
            text.printCentered("New game created successfully!\n");
        } else if (input.equals("2")) {
            loadGame();
        } else if (input.equals("4")) {
            System.out.println();
            text.printCentered("Exiting the game.\n");
            return;
        }
        play();
    }
}

