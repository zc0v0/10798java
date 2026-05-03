package data;

import model.*;
import java.util.ArrayList;
import java.util.List;

public class LevelData {
    
    public static List<Level> getAllLevels() {
        List<Level> levels = new ArrayList<>();
        
        levels.add(createLevel1());
        levels.add(createLevel2());
        levels.add(createLevel3());
        levels.add(createLevel4());
        levels.add(createLevel5());
        levels.add(createLevel6());
        
        return levels;
    }
    
    private static Level createLevel1() {
        Level level = new Level(
            1, 
            "初识", 
            "学习基础操作，控制电子和空穴到达目标位置", 
            8, 
            6, 
            Level.Difficulty.EASY
        );
        level.setMaxMoves(20);
        
        level.addPlayer(new Player(Player.PlayerType.N_TYPE_ELECTRON, new Position(1, 1)));
        level.addPlayer(new Player(Player.PlayerType.P_TYPE_HOLE, new Position(6, 1)));
        
        level.addTargetPosition(new Position(1, 4));
        level.addTargetPosition(new Position(6, 4));
        
        level.setTile(3, 0, Tile.TileType.INSULATOR);
        level.setTile(4, 0, Tile.TileType.INSULATOR);
        level.setTile(3, 1, Tile.TileType.INSULATOR);
        level.setTile(4, 1, Tile.TileType.INSULATOR);
        level.setTile(3, 2, Tile.TileType.INSULATOR);
        level.setTile(4, 2, Tile.TileType.INSULATOR);
        level.setTile(3, 3, Tile.TileType.INSULATOR);
        level.setTile(4, 3, Tile.TileType.INSULATOR);
        level.setTile(3, 4, Tile.TileType.INSULATOR);
        level.setTile(4, 4, Tile.TileType.INSULATOR);
        level.setTile(3, 5, Tile.TileType.INSULATOR);
        level.setTile(4, 5, Tile.TileType.INSULATOR);
        
        return level;
    }
    
    private static Level createLevel2() {
        Level level = new Level(
            2, 
            "短路危机", 
            "小心！在导体上靠近会发生短路", 
            10, 
            7, 
            Level.Difficulty.EASY
        );
        level.setMaxMoves(30);
        
        level.addPlayer(new Player(Player.PlayerType.N_TYPE_ELECTRON, new Position(1, 1)));
        level.addPlayer(new Player(Player.PlayerType.P_TYPE_HOLE, new Position(8, 1)));
        
        level.addTargetPosition(new Position(1, 5));
        level.addTargetPosition(new Position(8, 5));
        
        level.setTile(4, 2, Tile.TileType.INSULATOR);
        level.setTile(5, 2, Tile.TileType.INSULATOR);
        level.setTile(4, 3, Tile.TileType.INSULATOR);
        level.setTile(5, 3, Tile.TileType.INSULATOR);
        level.setTile(4, 4, Tile.TileType.INSULATOR);
        level.setTile(5, 4, Tile.TileType.INSULATOR);
        
        level.setTile(3, 3, Tile.TileType.INSULATOR);
        level.setTile(6, 3, Tile.TileType.INSULATOR);
        
        return level;
    }
    
    private static Level createLevel3() {
        Level level = new Level(
            3, 
            "逻辑入门", 
            "学习激活与门逻辑", 
            10, 
            8, 
            Level.Difficulty.MEDIUM
        );
        level.setMaxMoves(35);
        
        level.addPlayer(new Player(Player.PlayerType.N_TYPE_ELECTRON, new Position(1, 1)));
        level.addPlayer(new Player(Player.PlayerType.P_TYPE_HOLE, new Position(8, 1)));
        
        level.addTargetPosition(new Position(4, 6));
        level.addTargetPosition(new Position(5, 6));
        
        LogicGate andGate = new LogicGate(LogicGate.GateType.AND, new Position(4, 3));
        andGate.addInputPosition(new Position(3, 3));
        andGate.addInputPosition(new Position(5, 3));
        level.addLogicGate(andGate);
        
        level.setTile(2, 2, Tile.TileType.INSULATOR);
        level.setTile(7, 2, Tile.TileType.INSULATOR);
        
        level.setTile(4, 5, Tile.TileType.INSULATOR);
        level.setTile(5, 5, Tile.TileType.INSULATOR);
        
        level.setTile(0, 3, Tile.TileType.INSULATOR);
        level.setTile(9, 3, Tile.TileType.INSULATOR);
        
        return level;
    }
    
    private static Level createLevel4() {
        Level level = new Level(
            4, 
            "迷宫穿越", 
            "复杂地形中的精准走位", 
            12, 
            9, 
            Level.Difficulty.MEDIUM
        );
        level.setMaxMoves(50);
        
        level.addPlayer(new Player(Player.PlayerType.N_TYPE_ELECTRON, new Position(1, 1)));
        level.addPlayer(new Player(Player.PlayerType.P_TYPE_HOLE, new Position(10, 1)));
        
        level.addTargetPosition(new Position(1, 7));
        level.addTargetPosition(new Position(10, 7));
        
        for (int i = 2; i <= 9; i += 2) {
            level.setTile(i, 2, Tile.TileType.INSULATOR);
            level.setTile(i, 4, Tile.TileType.INSULATOR);
            level.setTile(i, 6, Tile.TileType.INSULATOR);
        }
        
        level.setTile(5, 3, Tile.TileType.INSULATOR);
        level.setTile(6, 3, Tile.TileType.INSULATOR);
        level.setTile(5, 5, Tile.TileType.INSULATOR);
        level.setTile(6, 5, Tile.TileType.INSULATOR);
        
        LogicGate orGate = new LogicGate(LogicGate.GateType.OR, new Position(5, 4));
        orGate.addInputPosition(new Position(4, 4));
        orGate.addInputPosition(new Position(6, 4));
        level.addLogicGate(orGate);
        
        return level;
    }
    
    private static Level createLevel5() {
        Level level = new Level(
            5, 
            "双门挑战", 
            "需要同时激活两个逻辑门", 
            12, 
            10, 
            Level.Difficulty.HARD
        );
        level.setMaxMoves(60);
        
        level.addPlayer(new Player(Player.PlayerType.N_TYPE_ELECTRON, new Position(1, 1)));
        level.addPlayer(new Player(Player.PlayerType.P_TYPE_HOLE, new Position(10, 1)));
        
        level.addTargetPosition(new Position(5, 8));
        level.addTargetPosition(new Position(6, 8));
        
        LogicGate andGate1 = new LogicGate(LogicGate.GateType.AND, new Position(3, 4));
        andGate1.addInputPosition(new Position(2, 4));
        andGate1.addInputPosition(new Position(4, 4));
        level.addLogicGate(andGate1);
        
        LogicGate andGate2 = new LogicGate(LogicGate.GateType.AND, new Position(8, 4));
        andGate2.addInputPosition(new Position(7, 4));
        andGate2.addInputPosition(new Position(9, 4));
        level.addLogicGate(andGate2);
        
        for (int x = 1; x <= 10; x++) {
            if (x != 5 && x != 6) {
                level.setTile(x, 6, Tile.TileType.INSULATOR);
            }
        }
        
        level.setTile(5, 4, Tile.TileType.INSULATOR);
        level.setTile(6, 4, Tile.TileType.INSULATOR);
        level.setTile(5, 5, Tile.TileType.INSULATOR);
        level.setTile(6, 5, Tile.TileType.INSULATOR);
        
        level.setTile(0, 3, Tile.TileType.INSULATOR);
        level.setTile(11, 3, Tile.TileType.INSULATOR);
        level.setTile(0, 5, Tile.TileType.INSULATOR);
        level.setTile(11, 5, Tile.TileType.INSULATOR);
        
        return level;
    }
    
    private static Level createLevel6() {
        Level level = new Level(
            6, 
            "终极迷宫", 
            "复杂逻辑与精准操作的终极挑战", 
            14, 
            11, 
            Level.Difficulty.HARD
        );
        level.setMaxMoves(80);
        
        level.addPlayer(new Player(Player.PlayerType.N_TYPE_ELECTRON, new Position(1, 1)));
        level.addPlayer(new Player(Player.PlayerType.P_TYPE_HOLE, new Position(12, 1)));
        
        level.addTargetPosition(new Position(6, 9));
        level.addTargetPosition(new Position(7, 9));
        
        for (int x = 2; x <= 11; x += 3) {
            level.setTile(x, 3, Tile.TileType.INSULATOR);
            level.setTile(x, 5, Tile.TileType.INSULATOR);
            level.setTile(x, 7, Tile.TileType.INSULATOR);
        }
        
        LogicGate xorGate = new LogicGate(LogicGate.GateType.XOR, new Position(6, 5));
        xorGate.addInputPosition(new Position(5, 5));
        xorGate.addInputPosition(new Position(7, 5));
        level.addLogicGate(xorGate);
        
        LogicGate andGate = new LogicGate(LogicGate.GateType.AND, new Position(6, 7));
        andGate.addInputPosition(new Position(5, 7));
        andGate.addInputPosition(new Position(7, 7));
        level.addLogicGate(andGate);
        
        level.setTile(6, 8, Tile.TileType.INSULATOR);
        level.setTile(7, 8, Tile.TileType.INSULATOR);
        
        level.setTile(6, 6, Tile.TileType.INSULATOR);
        level.setTile(7, 6, Tile.TileType.INSULATOR);
        
        level.setTile(0, 2, Tile.TileType.INSULATOR);
        level.setTile(13, 2, Tile.TileType.INSULATOR);
        level.setTile(0, 4, Tile.TileType.INSULATOR);
        level.setTile(13, 4, Tile.TileType.INSULATOR);
        level.setTile(0, 6, Tile.TileType.INSULATOR);
        level.setTile(13, 6, Tile.TileType.INSULATOR);
        
        return level;
    }
}
