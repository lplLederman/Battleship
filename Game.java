import java.util.Scanner;
public class Game {
    
    public static void play() {
        Scanner scan = new Scanner(System.in);
        
        GameBoard gB1 = new GameBoard();
        GameBoard gB2 = new GameBoard();
        GameBoard gShip = new GameBoard(5); //temporary board for placing ships preview
        
        //lets player 1 place ships
        printStart(gB1,gShip, 1);
        System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n"); 
        
        //lets player 2 place ships
        printStart(gB2,gShip, 2);
        System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
        
        //resets both boards to all "🟦 " for playing
        gB1.clearBoard(); 
        gB2.clearBoard();
        
        int playerTurn = 1;
        
        //game loop until one player has no ships left
        while (gB1.getNumShipsLeft() > 0 && gB2.getNumShipsLeft() > 0) {
            if (playerTurn == 1) {
                int hit = printHit(gB2, 1);
                
                while (hit == 2 || hit == 3) {
                    System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
                    if (hit == 2) {
                        System.out.println("You've already hit here! Try a new coordinate!");
                        hit = printHit(gB2,1);
                    } else {
                        System.out.println("Square not available");
                        hit = printHit(gB2,1);
                    }
                }
                
                if(hit == 1){
                    System.out.println("Nice job! You've hit a ship!");
                } 
                else {
                playerTurn++;
                }
                System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
            }
            else if (playerTurn == 2) {
                int hit = printHit(gB1, 2);
                
                while (hit == 2 || hit == 3) {
                    System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
                    if (hit == 2) {
                        System.out.println("You've already hit here! Try a new coordinate!");
                        hit = printHit(gB1,2);
                    } else {
                        System.out.println("Square not available");
                        hit = printHit(gB1,2);
                    }
                }
                
                if(hit == 1){
                    System.out.println("Nice job! You've hit a ship!");
                }
                else {
                playerTurn--;
                }
                printBoard(gB1);
                System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
            }
        }
        
        //declare winner and prints to screen
        if (gB1.getNumShipsLeft() == 0) {
            System.out.println(" ____  _                         ____        __        __           _");
            System.out.println("|  _ \\| | __ _ _   _  ___ _ __  |___ \\      \\ \\      / (_)_ __  ___| |");
            System.out.println("| |_) | |/ _` | | | |/ _ \\ '__|   __) |      \\ \\ /\\ / /| | \'_ \\/ __| |");
            System.out.println("|  __/| | (_| | |_| |  __/ |     / __/        \\ V  V / | | | | \\__ \\_|");
            System.out.println("|_|   |_|\\__,_|\\__, |\\___|_|    |_____|        \\_/\\_/  |_|_| |_|___(_)");
            System.out.println("               |___/                   ");
            
            
        } else {
            System.out.println(" ____  _                         _        __        ___           _");
            System.out.println("|  _ \\| | __ _ _   _  ___ _ __  / |       \\ \\      / (_)_ __  ___| |");
            System.out.println("| |_) | |/ _` | | | |/ _ \\ |__| | |        \\ \\ /\\ / /| | \'_ \\/ __| |");
            System.out.println("|  __/| | (_| | |_| |  __/ |    | |         \\ V  V / | | | | \\__ \\_|");
            System.out.println("|_|   |_|\\__,_|\\__, |\\___|_|    |_|          \\_/\\_/  |_|_| |_|___(_)");
            System.out.println("               |___/               ");
        }
        
        //show final boards
        gB1.endBoard();
        gB2.endBoard();
        System.out.println("\nPlayer 1's board");
        printBoard(gB1);
        System.out.println("\nPlayer 2's board");
        printBoard(gB2);
    }
    
    //prints a board with a player label and heading
    public static void printBoard(GameBoard b, int player) { 
        if (player == 2) {
            System.out.println(" ____  _                         ____");
            System.out.println("|  _ \\| | __ _ _   _  ___ _ __  |___ \\");
            System.out.println("| |_) | |/ _` | | | |/ _ \\ '__|   __) |");
            System.out.println("|  __/| | (_| | |_| |  __/ |     / __/");
            System.out.println("|_|   |_|\\__,_|\\__, |\\___|_|    |_____|");
            System.out.println("               |___/                   ");
        }
            
        if (player == 1) {
            System.out.println(" ____  _                         _");
            System.out.println("|  _ \\| | __ _ _   _  ___ _ __  / |");
            System.out.println("| |_) | |/ _` | | | |/ _ \\ |__| | |");
            System.out.println("|  __/| | (_| | |_| |  __/ |    | |");
            System.out.println("|_|   |_|\\__,_|\\__, |\\___|_|    |_|");
            System.out.println("               |___/               ");
        }

        printBoard(b);
    }
    
    //prints gameBoard
    public static void printBoard(GameBoard b) {
        int len = b.getGameBoard().length;
        for(int r = 0; r < len; r++) {
            for(int c = 0; c < len; c++) {
                b.printCell(r,c);
            }
            System.out.println();
        }
    }
    
    //prepares a preview board with the next ship to be placed
    public static void nextShip(GameBoard s, int ship) {
        for (int i = 0; i < 5; i++) {
            s.getGameBoard()[i][2].setSq("🟦 ");
            s.getGameBoard()[2][i].setSq("🟦 ");
        }
        if (ship % 2 == 0) {
            for (int i = 2-ship/4; i <= 2+ship/2; i++) {
                if(!s.isVertical())
                s.getGameBoard()[2][i].setSq("⬜ ");
                else
                s.getGameBoard()[i][2].setSq("⬜ ");
            }
        }
        else {
            for (int i = 2-ship/2; i <= 2+ship/2; i++) {
                if(!s.isVertical())
                s.getGameBoard()[2][i].setSq("⬜ ");
                else
                s.getGameBoard()[i][2].setSq("⬜ ");
            }
        }
        s.getGameBoard()[2][2].setSq("🟥 "); //origin square in red
    }
    
    //takes input and places ships at the start of the game
    public static void printStart(GameBoard g, GameBoard s, int player) {
        Scanner scan = new Scanner(System.in);
        System.out.println("PLAYER "+player+": Welcome to BATTLESHIP! \n The objective of this game is to sink your opponents hidden ships. \n First, enter coordinates to place your ships. Your coordinates must be based on where you want the red square on the given ship.");
        System.out.println();
            for(int i=1;i<=5;i++){
                printBoard(g,player);
                System.out.println();
                nextShip(s,i);
                printBoard(s);
                System.out.println("Place ship "+i+", or press r to rotate (place in the format LetterNumber Ex: a1) Type \"Exit\" to exit the game. ");
                String input=scan.next();
                if (input.equals("Exit")) {
                    System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
                    System.exit(0);
                }
                if(input.equals("r")){
                    s.setIsVertical(!s.isVertical());
                i--;
                }else{
                    boolean validInput=false;
                    if(((input.length()==2 || input.length()==3)) && Character.isLetter(input.charAt(0)) && Character.isDigit(input.charAt(1))){
                        if(input.length()==2 || (input.length()==3 && Character.isDigit(input.charAt(2)))){
                            validInput=true;
                        }
                    }
                    if(validInput){
                        String letter=input.substring(0,1);
                        String number=input.substring(1,2);
                        if(input.length()==3)
                                number+=input.substring(2);
                        int num=Integer.parseInt(number);
                        char let = letter.charAt(0);
                        int rowNum = Character.getNumericValue(let)-9; //sets letter to an integer for use as a row number
                        if(g.validIndex(rowNum,num) && g.canFit(rowNum, num, i, s.isVertical()) && g.canPlace(rowNum,num,i,s.isVertical())){
                            g.placeShips(rowNum,num,i,s.isVertical());
                        }else{
                            System.out.println("Square(s) not available");
                            i--;
                        }
                    }else {
                        System.out.println("Please enter in the correct format!!");
                        i--;
                    }
                }
                
            }
        printBoard(g);
    }
    
    //for when a player makes a move to hit the opponent, returns 0 if it is a miss, 1 if it is a hit, 2 for a square that has already been hit, 3 for our of bounds input
    public static int printHit(GameBoard g, int turn) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Player " + turn + ": Call your shot! Enter the coordinates to try and hit your opponent's ship. Type \"Exit\" to exit the game.");
        printBoard(g,turn);
        String input = scan.next();
        if (input.equals("Exit")) {
            System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
            System.exit(0);
        }
        boolean validInput=false;
            if(((input.length()==2 || input.length()==3)) && Character.isLetter(input.charAt(0)) && Character.isDigit(input.charAt(1))){
                if(input.length()==2 || (input.length()==3 && Character.isDigit(input.charAt(2)))){
                    validInput=true;
                }
            }
        if(validInput){
            String letter=input.substring(0,1);
            String number=input.substring(1);
            int num=Integer.parseInt(number);
            char let = letter.charAt(0);
            int rowNum = Character.getNumericValue(let)-9;
            if(g.validIndex(rowNum,num)) {
                if(g.getGameBoard()[rowNum][num].isHit()){
                    return 2; //already hit the cell
                }
                boolean temp = g.hit(rowNum,num);
                
                
                
                printBoard(g,turn);
                
                try{
                    Thread.sleep(2000);
                }
                catch(InterruptedException e) {
                    e.getMessage();
                }
                
                if (temp) {
                    int shipType = g.getGameBoard()[rowNum][num].getType();
                    g.minusType(shipType);
                    if (g.getShipType(shipType) == 0) {
                        for (int r = 1; r <= 10; r++) {
                            for (int c = 1; c <= 10; c++) {
                                if (g.getGameBoard()[r][c].getType() == shipType)
                                    g.getGameBoard()[r][c].setSq("⬛ ");
                            }
                        }
                    }
                    return 1; //hit a ship
                } 
                return 0;//miss the ship
            }
        }
    return 3; //Out of Bounds
    }
    
}