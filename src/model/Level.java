package model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class Level {
    private int id;
    private String name;
    private String description;
    private int width;
    private int height;
    private Tile[][] grid;
    private Tile[][] originalGrid;
    private List<Player> players;
    private List<LogicGate> logicGates;
    private List<Position> targetPositions;
    private Map<Position, Tile.TileType> originalControlledTiles;
    private Difficulty difficulty;
    private int maxMoves;
    
    private Position initialElectronPos;
    private Position initialHolePos;
    private boolean useRandomSpawn;
    
    private Random random = new Random();
    
    public enum Difficulty {
        EASY, MEDIUM, HARD
    }
    
    public Level(int id, String name, String description, int width, int height, Difficulty difficulty) {
        this(id, name, description, width, height, difficulty, false);
    }
    
    public Level(int id, String name, String description, int width, int height, Difficulty difficulty, boolean useRandomSpawn) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.width = width;
        this.height = height;
        this.difficulty = difficulty;
        this.useRandomSpawn = useRandomSpawn;
        this.grid = new Tile[height][width];
        this.originalGrid = new Tile[height][width];
        this.players = new ArrayList<>();
        this.logicGates = new ArrayList<>();
        this.targetPositions = new ArrayList<>();
        this.originalControlledTiles = new HashMap<>();
        this.maxMoves = -1;
        
        initializeGrid();
    }
    
    private void initializeGrid() {
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                grid[y][x] = new Tile(Tile.TileType.EMPTY);
                originalGrid[y][x] = new Tile(Tile.TileType.EMPTY);
            }
        }
    }
    
    public void saveOriginalControlledTiles() {
        originalControlledTiles.clear();
        for (LogicGate gate : logicGates) {
            for (Position pos : gate.getControlledPositions()) {
                Tile tile = getTile(pos);
                if (tile != null) {
                    originalControlledTiles.put(new Position(pos.getX(), pos.getY()), tile.getType());
                }
            }
        }
    }
    
    public void restoreControlledTiles() {
        for (Map.Entry<Position, Tile.TileType> entry : originalControlledTiles.entrySet()) {
            setTile(entry.getKey(), entry.getValue());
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
        
        if (player.getType() == Player.PlayerType.N_TYPE_ELECTRON) {
            initialElectronPos = new Position(player.getPosition().getX(), player.getPosition().getY());
        } else if (player.getType() == Player.PlayerType.P_TYPE_HOLE) {
            initialHolePos = new Position(player.getPosition().getX(), player.getPosition().getY());
        }
    }
    
    public boolean isUseRandomSpawn() {
        return useRandomSpawn;
    }
    
    public void setUseRandomSpawn(boolean useRandomSpawn) {
        this.useRandomSpawn = useRandomSpawn;
    }
    
    public Position getInitialElectronPos() {
        return initialElectronPos;
    }
    
    public Position getInitialHolePos() {
        return initialHolePos;
    }
    
    public void resetPlayersToInitialPositions() {
        Player electron = getPlayer(Player.PlayerType.N_TYPE_ELECTRON);
        Player hole = getPlayer(Player.PlayerType.P_TYPE_HOLE);
        
        if (useRandomSpawn) {
            randomizePlayerPositions();
        } else {
            if (electron != null && initialElectronPos != null) {
                electron.setPosition(new Position(initialElectronPos.getX(), initialElectronPos.getY()));
            }
            if (hole != null && initialHolePos != null) {
                hole.setPosition(new Position(initialHolePos.getX(), initialHolePos.getY()));
            }
        }
    }
    
    public void randomizePlayerPositions() {
        Player electron = getPlayer(Player.PlayerType.N_TYPE_ELECTRON);
        Player hole = getPlayer(Player.PlayerType.P_TYPE_HOLE);
        
        if (electron == null || hole == null) {
            return;
        }
        
        List<Position> validPositions = getValidSpawnPositions();
        
        if (validPositions.size() < 2) {
            return;
        }
        
        int maxAttempts = 100;
        for (int attempt = 0; attempt < maxAttempts; attempt++) {
            Position ePos = validPositions.get(random.nextInt(validPositions.size()));
            Position hPos = validPositions.get(random.nextInt(validPositions.size()));
            
            if (!ePos.equals(hPos) && !arePositionsAdjacentOnConductor(ePos, hPos)) {
                electron.setPosition(new Position(ePos.getX(), ePos.getY()));
                hole.setPosition(new Position(hPos.getX(), hPos.getY()));
                return;
            }
        }
    }
    
    private List<Position> getValidSpawnPositions() {
        List<Position> positions = new ArrayList<>();
        
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                Position pos = new Position(x, y);
                Tile tile = getTile(pos);
                
                if (tile == null) continue;
                
                boolean isTarget = targetPositions.contains(pos);
                boolean isLogicGate = false;
                for (LogicGate gate : logicGates) {
                    if (gate.getPosition().equals(pos) || 
                        gate.getInputPositions().contains(pos) || 
                        gate.getOutputPositions().contains(pos)) {
                        isLogicGate = true;
                        break;
                    }
                }
                
                if (!isTarget && !isLogicGate && tile.isPassable()) {
                    positions.add(pos);
                }
            }
        }
        
        return positions;
    }
    
    private boolean arePositionsAdjacentOnConductor(Position pos1, Position pos2) {
        if (!pos1.isAdjacent(pos2)) {
            return false;
        }
        
        Tile tile1 = getTile(pos1);
        Tile tile2 = getTile(pos2);
        
        if (tile1 == null || tile2 == null) {
            return false;
        }
        
        boolean bothConductive = tile1.isConductive() && tile2.isConductive();
        boolean oneOnInsulator = tile1.getType() == Tile.TileType.INSULATOR || 
                                 tile2.getType() == Tile.TileType.INSULATOR;
        
        return bothConductive && !oneOnInsulator;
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
