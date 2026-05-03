package model;

public class Tile {
    public enum TileType {
        EMPTY, INSULATOR, CONDUCTOR, LOGIC_GATE, TARGET
    }
    
    private TileType type;
    private boolean conductive;
    private boolean passable;
    
    public Tile(TileType type) {
        this.type = type;
        updateProperties();
    }
    
    private void updateProperties() {
        switch (type) {
            case EMPTY:
            case TARGET:
                conductive = true;
                passable = true;
                break;
            case INSULATOR:
                conductive = false;
                passable = true;
                break;
            case CONDUCTOR:
                conductive = true;
                passable = true;
                break;
            case LOGIC_GATE:
                conductive = true;
                passable = true;
                break;
            default:
                conductive = false;
                passable = false;
        }
    }
    
    public TileType getType() {
        return type;
    }
    
    public void setType(TileType type) {
        this.type = type;
        updateProperties();
    }
    
    public boolean isConductive() {
        return conductive;
    }
    
    public boolean isPassable() {
        return passable;
    }
    
    public char getSymbol() {
        switch (type) {
            case EMPTY:
                return '.';
            case INSULATOR:
                return 'I';
            case CONDUCTOR:
                return 'C';
            case LOGIC_GATE:
                return 'G';
            case TARGET:
                return 'T';
            default:
                return '?';
        }
    }
}
