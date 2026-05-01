public class Ships {
    private int length;
    private Cells[] ships;
    
    // Constructor: Initializes ship cells and marks them as part of a ship of length leng
    public Ships(int leng) {
        length = leng;
        ships = new Cells[length];
        for(int i=0;i<length;i++){
            ships[i] = new Cells();
            ships [i].setShip(leng);
        }
    }

    // Returns ship length
    public int getLength(){
        return length;
    }
    
    // Returns the array of ship cells
    public Cells[] getCells(){
        return ships;
    }
    
}