package model;

import java.util.ArrayList;
import java.util.List;

public class Level {
    private int id;
    private String name;
    private String description;
    private int width;
    private int height;
    private Tile[][] grid;
    private List<Player> players;
    private List<LogicGate> logicGates;
    private List<Position> targetPositions;
    private Difficulty difficulty;
    private int maxMoves;
    
    public enum Difficulty {
        EASY, MEDIUM, HARD
    }
    
    public Level(int id, String name, String description, int width, int height, Difficulty difficulty) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.width = width;
        this.height = height;
        this.difficulty = difficulty;
        this.grid = new Tile[height][width];
        this.players = new ArrayList<>();
        this.logicGates = new ArrayList<>();
        this.targetPositions = new ArrayList<>();
        this.maxMoves = -1;
        
        initializeGrid();
    }
    
    private void initializeGrid() {
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                grid[y][x] = new Tile(Tile.TileType.EMPTY);
            }
        }
    }
    
    public int getId() {
        return id;
    }
    
    public String getName() {
        return name;
    }
    
    public String getDescription() {
        return description;
    }
    
    public int getWidth() {
        return width;
    }
    
    public int getHeight() {
        return height;
    }
    
    public Tile getTile(int x, int y) {
        if (isValidPosition(x, y)) {
            return grid[y][x];
        }
        return null;
    }
    
    public Tile getTile(Position pos) {
        return getTile(pos.getX(), pos.getY());
    }
    
    public void setTile(int x, int y, Tile.TileType type) {
        if (isValidPosition(x, y)) {
            grid[y][x] = new Tile(type);
        }
    }
    
    public void setTile(Position pos, Tile.TileType type) {
        setTile(pos.getX(), pos.getY(), type);
    }
    
    public List<Player> getPlayers() {
        return players;
    }
    
    public Player getPlayer(Player.PlayerType type) {
        for (Player player : players) {
            if (player.getType() == type) {
                return player;
            }
        }
        return null;
    }
    
    public void addPlayer(Player player) {
        this.players.add(player);
    }
    
    public List<LogicGate> getLogicGates() {
        return logicGates;
    }
    
    public void addLogicGate(LogicGate gate) {
        this.logicGates.add(gate);
        setTile(gate.getPosition(), Tile.TileType.LOGIC_GATE);
    }
    
    public LogicGate getLogicGateAt(Position pos) {
        for (LogicGate gate : logicGates) {
            if (gate.getPosition().equals(pos)) {
                return gate;
            }
        }
        return null;
    }
    
    public List<Position> getTargetPositions() {
        return targetPositions;
    }
    
    public void addTargetPosition(Position pos) {
        this.targetPositions.add(pos);
        setTile(pos, Tile.TileType.TARGET);
    }
    
    public Difficulty getDifficulty() {
        return difficulty;
    }
    
    public int getMaxMoves() {
        return maxMoves;
    }
    
    public void setMaxMoves(int maxMoves) {
        this.maxMoves = maxMoves;
    }
    
    public boolean isValidPosition(int x, int y) {
        return x >= 0 && x < width && y >= 0 && y < height;
    }
    
    public boolean isValidPosition(Position pos) {
        return isValidPosition(pos.getX(), pos.getY());
    }
    
    public boolean isPassable(Position pos) {
        Tile tile = getTile(pos);
        return tile != null && tile.isPassable();
    }
    
    @Override
    public String toString() {
        return "Level " + id + ": " + name + " (" + difficulty + ")";
    }
}
