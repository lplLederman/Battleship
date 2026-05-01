public class Cells {
    private boolean isShip; 
    private boolean hit;
    private String square; // The string displayed on the game board (e.g., water, hit, ship)
    private int type;
    
    // Default constructor: initializes to water
    public Cells(){
        square="🟦 ";
    }
    
    //setter methods
    public void setShip(int t){
        type=t;
        isShip = true;
        square= "⬜ " ;
    }
    
    public void setSq(String temp){
        square = temp;
    }
    
    public void setHit() {
        hit = true;
    }
    
    //getter methods
    public int getType() {
        return type;
    }
    
    public String getSq(){
        return square;
    }
    
    public boolean isShip() {
        return isShip;
    }
    
    public boolean isHit() {
        return hit;
    }
    
}