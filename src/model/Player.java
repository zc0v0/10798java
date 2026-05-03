package model;

public class Player {
    public enum PlayerType {
        N_TYPE_ELECTRON, P_TYPE_HOLE
    }
    
    private PlayerType type;
    private Position position;
    private boolean active;
    
    public Player(PlayerType type, Position position) {
        this.type = type;
        this.position = position;
        this.active = true;
    }
    
    public PlayerType getType() {
        return type;
    }
    
    public Position getPosition() {
        return position;
    }
    
    public void setPosition(Position position) {
        this.position = position;
    }
    
    public boolean isActive() {
        return active;
    }
    
    public void setActive(boolean active) {
        this.active = active;
    }
    
    public String getName() {
        return type == PlayerType.N_TYPE_ELECTRON ? "N型电子" : "P型空穴";
    }
    
    public char getSymbol() {
        return type == PlayerType.N_TYPE_ELECTRON ? 'N' : 'P';
    }
}
