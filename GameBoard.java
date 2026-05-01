public class GameBoard {
    private int numShipCellsLeft=15;
    private Cells[][] gameBoard;
    private boolean isVertical; //orientation of ship for placement
    private Ships[] allShips; //stores ships of length 1-5
    private int[] allTypes;
    
    //default constructor: initializes a playable 10x10 board with labels
    public GameBoard() {
        allTypes = new int [5];
        for (int i = 0; i < 5; i++) {
            allTypes[i] = i+1;
        }
        allShips = new Ships [5];
        for (int i = 0; i < 5; i++) {
            allShips[i] = new Ships(i + 1);
        }
        gameBoard = new Cells[11][11];
        for (int t = 0; t < 11; t++) {
            for (int y = 0; y < 11; y++) {
                gameBoard[t][y] = new Cells();
            }
        }
        //set row and column headers
        gameBoard[0][0].setSq("");
        String[] letters = {"a","b","c","d","e","f","g","h","i","j"};
        for(int r = 1; r < 11; r++) {
            gameBoard[r][0].setSq(letters[r-1]);
        }
        for(int c = 2; c <11;c++) {
            gameBoard[0][c].setSq(" "+ c);
        }
        gameBoard[0][1].setSq(" "+ 1);
        
        
    }
    //overloaded constructor for demonstration board
    public GameBoard(int size) {
        gameBoard = new Cells[size][size];
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                gameBoard[r][c] = new Cells();
            }
        }
    }
    
    //resets the entire board to water or "🟦 " cells
    public void clearBoard() {
        for (int r = 1; r <= 10; r++) {
            for (int c = 1; c <= 10; c++) {
                gameBoard[r][c].setSq("🟦 ");
            }
        }
    }
    
    //reveals unhit ships with gray square
    public void endBoard() {
        for (int r = 1; r <= 10; r++) {
            for (int c = 1; c <= 10; c++) {
                if (gameBoard[r][c].isShip() && !gameBoard[r][c].isHit()) {
                    gameBoard[r][c].setSq("⬜ ");
                }
            }
        }
    }
    
    // Places a ship on the board at the specified location and orientation
    public void placeShips(int row, int col, int length, boolean vertical) {
        if (length % 2 == 0) {
            if(!vertical) {
                int j = 0;
                for (int i = col-length/4; i <= col+length/2; i++) {
                    gameBoard[row][i] = allShips[length-1].getCells()[j];
                    j++;
                }
            }
            else {
                int j = 0;
                for (int i = row-length/4; i <= row+length/2; i++) {
                    gameBoard[i][col] = allShips[length-1].getCells()[j];
                    j++;
                }
            }
        }
        else {
            if(!vertical) {
                int j = 0;
                for (int i = col-length/2; i <= col+length/2; i++) {
                    gameBoard[row][i] = allShips[length-1].getCells()[j];
                    j++;
                }
            }
            else {
                int j = 0;
                for (int i = row-length/2; i <= row+length/2; i++) {
                    gameBoard[i][col] = allShips[length-1].getCells()[j];
                    j++;
                }
            }
        }
    }
    
    //hits a cell and returns true if the cell housed a ship, changing the emoji to "💥 " or "▪️ " fo hit or miss respectively
    public boolean hit(int row, int col){
        if(gameBoard[row][col].isShip()) {
            gameBoard[row][col].setSq("💥 ");
            gameBoard[row][col].setHit();
            numShipCellsLeft--;
            return true;
        }
        else {
            gameBoard[row][col].setSq("▪️ ");
            return false;
        }
    }
    
    //validates if a board index is within bounds
    public boolean validIndex(int r, int c){
        return (r>0 && r<=10)&&(c>0 && c<=10);
    }
    
    //checks if ship fits on board at a location with orientation. returns true if all cells of the ship would be in bounds
    public boolean canFit(int row, int col, int ship, boolean vertical){
        if(vertical){
            if(ship%2==0){
                return (row-ship/4>0 && row+ship/2<=10);
            }else{
                return (row-ship/2>0 && row+ship/2<=10);
            }
        }else{
            if(ship%2==0){
                return (col-ship/4>0 && col+ship/2<=10);
            }else{
                return (col-ship/2>0 && col+ship/2<=10);
            }
        }
    }
    
    //checks if space is available to place the ship and returns true if it is legal to place at given coordinate, vertical orientation, and shiplength
    public boolean canPlace(int row, int col, int ship, boolean vertical){
        if(vertical){
            if(ship%2==0) {
                for(int i=row-ship/4;i<=row+ship/2;i++) {
                    if(gameBoard[i][col].isShip())
                        return false;
                }
            } else {
                for(int i=row-ship/2;i<=row+ship/2;i++) {
                    if(gameBoard[i][col].isShip())
                        return false;  
                }
            }
        }else{
            if(ship%2==0){
                for(int i=col-ship/4;i<=col+ship/2;i++){
                    if(gameBoard[row][i].isShip())
                        return false;
                }    
            }else{
                for(int i=col-ship/2;i<=col+ship/2;i++){
                    if(gameBoard[row][i].isShip())
                        return false;
                }
            }
        }
        return true;
    }
    
    //prints a single cell
    public void printCell(int row, int col) {
        System.out.print(gameBoard[row][col].getSq());
    }
    
    //getter methods
    public int getNumShipsLeft() {
        return numShipCellsLeft;
    }
    
    public int getShipType(int ship) {
        return allTypes[ship-1];
    }
    
    //returns the full board as a 2d array of cells
    public Cells[][] getGameBoard() {
        return gameBoard;
    }
    
    public boolean isVertical() {
        return isVertical;
    }
    
    //setter methods
    public void setIsVertical(boolean temp) {
        isVertical = temp;
    }
    
    //decreases the available count of a given ship type
    public void minusType(int ship) {
        allTypes[ship-1]--;
    }
    
    
}