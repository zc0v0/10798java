package model;

import java.util.List;

public class GameModel {
    private Level currentLevel;
    private int moveCount;
    private boolean gameOver;
    private boolean gameWon;
    private String gameMessage;
    
    public GameModel(Level level) {
        this.currentLevel = level;
        this.moveCount = 0;
        this.gameOver = false;
        this.gameWon = false;
        this.gameMessage = "";
        
        currentLevel.saveOriginalControlledTiles();
        updateGatesControlledTiles();
    }
    
    public Level getCurrentLevel() {
        return currentLevel;
    }
    
    public int getMoveCount() {
        return moveCount;
    }
    
    public boolean isGameOver() {
        return gameOver;
    }
    
    public boolean isGameWon() {
        return gameWon;
    }
    
    public String getGameMessage() {
        return gameMessage;
    }
    
    public boolean movePlayer(Player.PlayerType playerType, int dx, int dy) {
        if (gameOver || gameWon) {
            return false;
        }
        
        Player player = currentLevel.getPlayer(playerType);
        if (player == null || !player.isActive()) {
            return false;
        }
        
        Position currentPos = player.getPosition();
        Position newPos = new Position(currentPos.getX() + dx, currentPos.getY() + dy);
        
        if (!currentLevel.isValidPosition(newPos)) {
            return false;
        }
        
        if (!currentLevel.isPassable(newPos)) {
            return false;
        }
        
        if (isPositionOccupied(newPos, playerType)) {
            return false;
        }
        
        player.setPosition(newPos);
        moveCount++;
        
        checkShortCircuit();
        checkLogicGates();
        checkWinCondition();
        
        return true;
    }
    
    private boolean isPositionOccupied(Position pos, Player.PlayerType excludeType) {
        for (Player player : currentLevel.getPlayers()) {
            if (player.getType() != excludeType && player.isActive() && player.getPosition().equals(pos)) {
                return true;
            }
        }
        return false;
    }
    
    private void checkShortCircuit() {
        Player electron = currentLevel.getPlayer(Player.PlayerType.N_TYPE_ELECTRON);
        Player hole = currentLevel.getPlayer(Player.PlayerType.P_TYPE_HOLE);
        
        if (electron == null || hole == null || !electron.isActive() || !hole.isActive()) {
            return;
        }
        
        Position electronPos = electron.getPosition();
        Position holePos = hole.getPosition();
        
        if (electronPos.equals(holePos) || electronPos.isAdjacent(holePos)) {
            Tile electronTile = currentLevel.getTile(electronPos);
            Tile holeTile = currentLevel.getTile(holePos);
            
            boolean bothConductive = electronTile.isConductive() && holeTile.isConductive();
            boolean oneOnInsulator = electronTile.getType() == Tile.TileType.INSULATOR || 
                                     holeTile.getType() == Tile.TileType.INSULATOR;
            
            if (bothConductive && !oneOnInsulator) {
                electron.setActive(false);
                hole.setActive(false);
                gameOver = true;
                gameMessage = "短路！电子和空穴在导体上相遇，发生湮灭！";
            }
        }
    }
    
    private void checkLogicGates() {
        for (LogicGate gate : currentLevel.getLogicGates()) {
            List<Position> inputPositions = gate.getInputPositions();
            boolean[] inputs = new boolean[inputPositions.size()];
            
            for (int i = 0; i < inputPositions.size(); i++) {
                Position inputPos = inputPositions.get(i);
                inputs[i] = isPlayerOnPosition(inputPos);
            }
            
            boolean result = gate.evaluate(inputs);
            gate.setActive(result);
        }
        
        updateGatesControlledTiles();
    }
    
    private void updateGatesControlledTiles() {
        for (LogicGate gate : currentLevel.getLogicGates()) {
            if (gate.hasStateChanged()) {
                if (gate.isActive()) {
                    for (Position pos : gate.getControlledPositions()) {
                        currentLevel.setTile(pos, Tile.TileType.EMPTY);
                    }
                } else {
                    for (Position pos : gate.getControlledPositions()) {
                        currentLevel.restoreControlledTiles();
                    }
                }
            }
        }
    }
    
    private boolean isPlayerOnPosition(Position pos) {
        for (Player player : currentLevel.getPlayers()) {
            if (player.isActive() && player.getPosition().equals(pos)) {
                return true;
            }
        }
        return false;
    }
    
    private void checkWinCondition() {
        if (gameOver) {
            return;
        }
        
        List<Position> targets = currentLevel.getTargetPositions();
        boolean allTargetsOccupied = true;
        
        for (Position target : targets) {
            if (!isPlayerOnPosition(target)) {
                allTargetsOccupied = false;
                break;
            }
        }
        
        if (allTargetsOccupied) {
            gameWon = true;
            gameMessage = "恭喜！你成功恢复了芯片迷宫的信号导通！";
        }
        
        if (currentLevel.getMaxMoves() > 0 && moveCount >= currentLevel.getMaxMoves() && !gameWon) {
            gameOver = true;
            gameMessage = "步数用尽！请重试。";
        }
    }
    
    public void resetGame() {
        this.moveCount = 0;
        this.gameOver = false;
        this.gameWon = false;
        this.gameMessage = "";
        
        for (Player player : currentLevel.getPlayers()) {
            player.setActive(true);
        }
        
        for (LogicGate gate : currentLevel.getLogicGates()) {
            gate.setActive(false);
        }
        
        currentLevel.restoreControlledTiles();
        currentLevel.resetPlayersToInitialPositions();
    }
}
