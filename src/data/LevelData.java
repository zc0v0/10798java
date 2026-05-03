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
        levels.add(createLevel7());
        levels.add(createLevel8());
        levels.add(createLevel9());
        
        return levels;
    }
    
    private static Level createLevel1() {
        Level level = new Level(
            1, 
            "初识", 
            "学习基础操作：电子(方向键)和空穴(WASD)到达目标位置", 
            10, 
            8, 
            Level.Difficulty.EASY,
            false
        );
        level.setMaxMoves(25);
        
        level.addPlayer(new Player(Player.PlayerType.N_TYPE_ELECTRON, new Position(1, 1)));
        level.addPlayer(new Player(Player.PlayerType.P_TYPE_HOLE, new Position(8, 1)));
        
        level.addTargetPosition(new Position(1, 6));
        level.addTargetPosition(new Position(8, 6));
        
        for (int x = 4; x <= 5; x++) {
            for (int y = 0; y <= 7; y++) {
                level.setTile(x, y, Tile.TileType.INSULATOR);
            }
        }
        
        level.setTile(4, 2, Tile.TileType.EMPTY);
        level.setTile(5, 2, Tile.TileType.EMPTY);
        level.setTile(4, 5, Tile.TileType.EMPTY);
        level.setTile(5, 5, Tile.TileType.EMPTY);
        
        return level;
    }
    
    private static Level createLevel2() {
        Level level = new Level(
            2, 
            "短路危机", 
            "中间没有完整隔离，小心规划路线避免短路", 
            12, 
            9, 
            Level.Difficulty.EASY,
            true
        );
        level.setMaxMoves(35);
        
        level.addPlayer(new Player(Player.PlayerType.N_TYPE_ELECTRON, new Position(1, 1)));
        level.addPlayer(new Player(Player.PlayerType.P_TYPE_HOLE, new Position(10, 1)));
        
        level.addTargetPosition(new Position(1, 7));
        level.addTargetPosition(new Position(10, 7));
        
        level.setTile(5, 2, Tile.TileType.INSULATOR);
        level.setTile(6, 2, Tile.TileType.INSULATOR);
        level.setTile(5, 3, Tile.TileType.INSULATOR);
        level.setTile(6, 3, Tile.TileType.INSULATOR);
        
        level.setTile(4, 4, Tile.TileType.INSULATOR);
        level.setTile(7, 4, Tile.TileType.INSULATOR);
        
        level.setTile(5, 5, Tile.TileType.INSULATOR);
        level.setTile(6, 5, Tile.TileType.INSULATOR);
        level.setTile(5, 6, Tile.TileType.INSULATOR);
        level.setTile(6, 6, Tile.TileType.INSULATOR);
        
        level.setTile(3, 3, Tile.TileType.INSULATOR);
        level.setTile(8, 3, Tile.TileType.INSULATOR);
        level.setTile(3, 6, Tile.TileType.INSULATOR);
        level.setTile(8, 6, Tile.TileType.INSULATOR);
        
        return level;
    }
    
    private static Level createLevel3() {
        Level level = new Level(
            3, 
            "逻辑入门", 
            "与门：两个角色同时站在输入位置，打开通路", 
            12, 
            10, 
            Level.Difficulty.MEDIUM,
            false
        );
        level.setMaxMoves(45);
        
        level.addPlayer(new Player(Player.PlayerType.N_TYPE_ELECTRON, new Position(1, 1)));
        level.addPlayer(new Player(Player.PlayerType.P_TYPE_HOLE, new Position(10, 1)));
        
        level.addTargetPosition(new Position(5, 8));
        level.addTargetPosition(new Position(6, 8));
        
        LogicGate andGate = new LogicGate(LogicGate.GateType.AND, new Position(5, 4));
        andGate.addInputPosition(new Position(2, 4));
        andGate.addInputPosition(new Position(9, 4));
        andGate.addControlledPosition(new Position(5, 6));
        andGate.addControlledPosition(new Position(6, 6));
        level.addLogicGate(andGate);
        
        for (int x = 1; x <= 10; x++) {
            if (x != 5 && x != 6) {
                level.setTile(x, 7, Tile.TileType.INSULATOR);
            }
        }
        
        level.setTile(5, 5, Tile.TileType.INSULATOR);
        level.setTile(6, 5, Tile.TileType.INSULATOR);
        level.setTile(5, 6, Tile.TileType.INSULATOR);
        level.setTile(6, 6, Tile.TileType.INSULATOR);
        
        for (int x = 4; x <= 7; x++) {
            if (x != 5 && x != 6) {
                level.setTile(x, 6, Tile.TileType.INSULATOR);
            }
        }
        
        for (int x = 4; x <= 7; x++) {
            level.setTile(x, 5, Tile.TileType.INSULATOR);
        }
        
        level.setTile(0, 4, Tile.TileType.INSULATOR);
        level.setTile(11, 4, Tile.TileType.INSULATOR);
        level.setTile(0, 5, Tile.TileType.INSULATOR);
        level.setTile(11, 5, Tile.TileType.INSULATOR);
        level.setTile(0, 6, Tile.TileType.INSULATOR);
        level.setTile(11, 6, Tile.TileType.INSULATOR);
        level.setTile(0, 7, Tile.TileType.INSULATOR);
        level.setTile(11, 7, Tile.TileType.INSULATOR);
        
        return level;
    }
    
    private static Level createLevel4() {
        Level level = new Level(
            4, 
            "迷宫穿越", 
            "复杂地形中的精准走位", 
            14, 
            11, 
            Level.Difficulty.MEDIUM,
            true
        );
        level.setMaxMoves(55);
        
        level.addPlayer(new Player(Player.PlayerType.N_TYPE_ELECTRON, new Position(1, 1)));
        level.addPlayer(new Player(Player.PlayerType.P_TYPE_HOLE, new Position(12, 1)));
        
        level.addTargetPosition(new Position(1, 9));
        level.addTargetPosition(new Position(12, 9));
        
        LogicGate orGate = new LogicGate(LogicGate.GateType.OR, new Position(6, 5));
        orGate.addInputPosition(new Position(3, 5));
        orGate.addInputPosition(new Position(10, 5));
        orGate.addControlledPosition(new Position(6, 7));
        orGate.addControlledPosition(new Position(7, 7));
        level.addLogicGate(orGate);
        
        for (int x = 2; x <= 11; x += 4) {
            for (int y = 2; y <= 8; y += 3) {
                level.setTile(x, y, Tile.TileType.INSULATOR);
                level.setTile(x + 1, y, Tile.TileType.INSULATOR);
            }
        }
        
        for (int x = 6; x <= 7; x++) {
            for (int y = 3; y <= 6; y += 3) {
                level.setTile(x, y, Tile.TileType.INSULATOR);
            }
        }
        
        for (int x = 1; x <= 12; x++) {
            if (x != 6 && x != 7) {
                level.setTile(x, 8, Tile.TileType.INSULATOR);
            }
        }
        
        for (int x = 5; x <= 8; x++) {
            level.setTile(x, 7, Tile.TileType.INSULATOR);
        }
        
        level.setTile(6, 4, Tile.TileType.INSULATOR);
        level.setTile(7, 4, Tile.TileType.INSULATOR);
        level.setTile(6, 6, Tile.TileType.INSULATOR);
        level.setTile(7, 6, Tile.TileType.INSULATOR);
        level.setTile(6, 7, Tile.TileType.INSULATOR);
        level.setTile(7, 7, Tile.TileType.INSULATOR);
        
        return level;
    }
    
    private static Level createLevel5() {
        Level level = new Level(
            5, 
            "双门挑战", 
            "需要同时激活两个逻辑门才能通过", 
            14, 
            12, 
            Level.Difficulty.MEDIUM,
            false
        );
        level.setMaxMoves(70);
        
        level.addPlayer(new Player(Player.PlayerType.N_TYPE_ELECTRON, new Position(1, 1)));
        level.addPlayer(new Player(Player.PlayerType.P_TYPE_HOLE, new Position(12, 1)));
        
        level.addTargetPosition(new Position(6, 10));
        level.addTargetPosition(new Position(7, 10));
        
        LogicGate andGate1 = new LogicGate(LogicGate.GateType.AND, new Position(3, 4));
        andGate1.addInputPosition(new Position(1, 4));
        andGate1.addInputPosition(new Position(5, 4));
        andGate1.addControlledPosition(new Position(6, 7));
        level.addLogicGate(andGate1);
        
        LogicGate andGate2 = new LogicGate(LogicGate.GateType.AND, new Position(10, 4));
        andGate2.addInputPosition(new Position(8, 4));
        andGate2.addInputPosition(new Position(12, 4));
        andGate2.addControlledPosition(new Position(7, 7));
        level.addLogicGate(andGate2);
        
        for (int x = 1; x <= 12; x++) {
            if (x != 6 && x != 7) {
                level.setTile(x, 9, Tile.TileType.INSULATOR);
            }
        }
        
        for (int x = 5; x <= 8; x++) {
            if (x != 6 && x != 7) {
                level.setTile(x, 8, Tile.TileType.INSULATOR);
            }
        }
        
        for (int x = 5; x <= 8; x++) {
            level.setTile(x, 6, Tile.TileType.INSULATOR);
        }
        
        for (int x = 6; x <= 7; x++) {
            level.setTile(x, 7, Tile.TileType.INSULATOR);
        }
        
        level.setTile(5, 3, Tile.TileType.INSULATOR);
        level.setTile(8, 3, Tile.TileType.INSULATOR);
        level.setTile(5, 5, Tile.TileType.INSULATOR);
        level.setTile(8, 5, Tile.TileType.INSULATOR);
        
        level.setTile(0, 3, Tile.TileType.INSULATOR);
        level.setTile(13, 3, Tile.TileType.INSULATOR);
        level.setTile(0, 4, Tile.TileType.INSULATOR);
        level.setTile(13, 4, Tile.TileType.INSULATOR);
        level.setTile(0, 5, Tile.TileType.INSULATOR);
        level.setTile(13, 5, Tile.TileType.INSULATOR);
        
        return level;
    }
    
    private static Level createLevel6() {
        Level level = new Level(
            6, 
            "异或谜题", 
            "异或门：只需一个角色站在输入位置", 
            15, 
            12, 
            Level.Difficulty.HARD,
            true
        );
        level.setMaxMoves(75);
        
        level.addPlayer(new Player(Player.PlayerType.N_TYPE_ELECTRON, new Position(1, 1)));
        level.addPlayer(new Player(Player.PlayerType.P_TYPE_HOLE, new Position(13, 1)));
        
        level.addTargetPosition(new Position(7, 10));
        level.addTargetPosition(new Position(8, 10));
        
        LogicGate xorGate = new LogicGate(LogicGate.GateType.XOR, new Position(7, 5));
        xorGate.addInputPosition(new Position(3, 5));
        xorGate.addInputPosition(new Position(11, 5));
        xorGate.addControlledPosition(new Position(7, 8));
        xorGate.addControlledPosition(new Position(8, 8));
        level.addLogicGate(xorGate);
        
        for (int x = 2; x <= 12; x += 5) {
            for (int y = 2; y <= 9; y += 4) {
                level.setTile(x, y, Tile.TileType.INSULATOR);
                level.setTile(x + 1, y, Tile.TileType.INSULATOR);
            }
        }
        
        for (int x = 6; x <= 9; x++) {
            for (int y = 3; y <= 7; y += 2) {
                if (y != 5) {
                    level.setTile(x, y, Tile.TileType.INSULATOR);
                }
            }
        }
        
        for (int x = 1; x <= 13; x++) {
            if (x != 7 && x != 8) {
                level.setTile(x, 9, Tile.TileType.INSULATOR);
            }
        }
        
        for (int x = 6; x <= 9; x++) {
            level.setTile(x, 7, Tile.TileType.INSULATOR);
        }
        
        for (int x = 5; x <= 10; x++) {
            level.setTile(x, 8, Tile.TileType.INSULATOR);
        }
        
        level.setTile(0, 5, Tile.TileType.INSULATOR);
        level.setTile(14, 5, Tile.TileType.INSULATOR);
        level.setTile(0, 6, Tile.TileType.INSULATOR);
        level.setTile(14, 6, Tile.TileType.INSULATOR);
        level.setTile(0, 7, Tile.TileType.INSULATOR);
        level.setTile(14, 7, Tile.TileType.INSULATOR);
        
        level.setTile(7, 8, Tile.TileType.INSULATOR);
        level.setTile(8, 8, Tile.TileType.INSULATOR);
        
        return level;
    }
    
    private static Level createLevel7() {
        Level level = new Level(
            7, 
            "链式逻辑", 
            "需要按顺序激活多个逻辑门", 
            16, 
            13, 
            Level.Difficulty.HARD,
            false
        );
        level.setMaxMoves(90);
        
        level.addPlayer(new Player(Player.PlayerType.N_TYPE_ELECTRON, new Position(1, 1)));
        level.addPlayer(new Player(Player.PlayerType.P_TYPE_HOLE, new Position(14, 1)));
        
        level.addTargetPosition(new Position(7, 11));
        level.addTargetPosition(new Position(8, 11));
        
        LogicGate andGate1 = new LogicGate(LogicGate.GateType.AND, new Position(4, 4));
        andGate1.addInputPosition(new Position(2, 4));
        andGate1.addInputPosition(new Position(6, 4));
        andGate1.addControlledPosition(new Position(4, 6));
        level.addLogicGate(andGate1);
        
        LogicGate orGate = new LogicGate(LogicGate.GateType.OR, new Position(11, 4));
        orGate.addInputPosition(new Position(9, 4));
        orGate.addInputPosition(new Position(13, 4));
        orGate.addControlledPosition(new Position(11, 6));
        level.addLogicGate(orGate);
        
        LogicGate andGate2 = new LogicGate(LogicGate.GateType.AND, new Position(7, 8));
        andGate2.addInputPosition(new Position(4, 8));
        andGate2.addInputPosition(new Position(11, 8));
        andGate2.addControlledPosition(new Position(7, 10));
        andGate2.addControlledPosition(new Position(8, 10));
        level.addLogicGate(andGate2);
        
        for (int x = 3; x <= 12; x += 4) {
            for (int y = 2; y <= 10; y += 3) {
                if (y != 4 && y != 8) {
                    level.setTile(x, y, Tile.TileType.INSULATOR);
                    level.setTile(x + 1, y, Tile.TileType.INSULATOR);
                }
            }
        }
        
        for (int x = 6; x <= 9; x++) {
            for (int y = 3; y <= 7; y += 2) {
                level.setTile(x, y, Tile.TileType.INSULATOR);
            }
        }
        
        for (int x = 1; x <= 14; x++) {
            if (x != 7 && x != 8) {
                level.setTile(x, 10, Tile.TileType.INSULATOR);
            }
        }
        
        for (int x = 5; x <= 10; x++) {
            if (x != 7 && x != 8) {
                level.setTile(x, 9, Tile.TileType.INSULATOR);
            }
        }
        
        for (int x = 3; x <= 5; x++) {
            level.setTile(x, 5, Tile.TileType.INSULATOR);
        }
        for (int x = 10; x <= 12; x++) {
            level.setTile(x, 5, Tile.TileType.INSULATOR);
        }
        
        for (int x = 6; x <= 9; x++) {
            level.setTile(x, 6, Tile.TileType.INSULATOR);
        }
        for (int x = 6; x <= 9; x++) {
            level.setTile(x, 7, Tile.TileType.INSULATOR);
        }
        
        level.setTile(4, 6, Tile.TileType.INSULATOR);
        level.setTile(11, 6, Tile.TileType.INSULATOR);
        level.setTile(7, 10, Tile.TileType.INSULATOR);
        level.setTile(8, 10, Tile.TileType.INSULATOR);
        
        return level;
    }
    
    private static Level createLevel8() {
        Level level = new Level(
            8, 
            "蛇形迷宫", 
            "复杂的蛇形路径，需要极高的协调能力", 
            16, 
            14, 
            Level.Difficulty.HARD,
            true
        );
        level.setMaxMoves(100);
        
        level.addPlayer(new Player(Player.PlayerType.N_TYPE_ELECTRON, new Position(1, 1)));
        level.addPlayer(new Player(Player.PlayerType.P_TYPE_HOLE, new Position(14, 1)));
        
        level.addTargetPosition(new Position(7, 12));
        level.addTargetPosition(new Position(8, 12));
        
        LogicGate andGate = new LogicGate(LogicGate.GateType.AND, new Position(7, 6));
        andGate.addInputPosition(new Position(2, 6));
        andGate.addInputPosition(new Position(13, 6));
        andGate.addControlledPosition(new Position(7, 10));
        andGate.addControlledPosition(new Position(8, 10));
        level.addLogicGate(andGate);
        
        for (int x = 2; x <= 13; x += 3) {
            for (int y = 2; y <= 11; y += 2) {
                if ((x / 3 + y / 2) % 2 == 0) {
                    level.setTile(x, y, Tile.TileType.INSULATOR);
                    level.setTile(x + 1, y, Tile.TileType.INSULATOR);
                }
            }
        }
        
        for (int x = 2; x <= 13; x += 6) {
            level.setTile(x, 3, Tile.TileType.INSULATOR);
            level.setTile(x + 1, 3, Tile.TileType.INSULATOR);
            level.setTile(x, 7, Tile.TileType.INSULATOR);
            level.setTile(x + 1, 7, Tile.TileType.INSULATOR);
        }
        
        for (int x = 5; x <= 10; x++) {
            for (int y = 3; y <= 9; y += 3) {
                if (y != 6) {
                    level.setTile(x, y, Tile.TileType.INSULATOR);
                }
            }
        }
        
        for (int x = 1; x <= 14; x++) {
            if (x != 7 && x != 8) {
                level.setTile(x, 11, Tile.TileType.INSULATOR);
            }
        }
        
        for (int x = 6; x <= 9; x++) {
            level.setTile(x, 9, Tile.TileType.INSULATOR);
        }
        
        for (int x = 5; x <= 10; x++) {
            level.setTile(x, 10, Tile.TileType.INSULATOR);
        }
        
        level.setTile(7, 5, Tile.TileType.INSULATOR);
        level.setTile(8, 5, Tile.TileType.INSULATOR);
        level.setTile(7, 7, Tile.TileType.INSULATOR);
        level.setTile(8, 7, Tile.TileType.INSULATOR);
        level.setTile(7, 10, Tile.TileType.INSULATOR);
        level.setTile(8, 10, Tile.TileType.INSULATOR);
        
        return level;
    }
    
    private static Level createLevel9() {
        Level level = new Level(
            9, 
            "终极迷宫", 
            "复杂逻辑与精准操作的终极挑战", 
            18, 
            15, 
            Level.Difficulty.HARD,
            false
        );
        level.setMaxMoves(130);
        
        level.addPlayer(new Player(Player.PlayerType.N_TYPE_ELECTRON, new Position(1, 1)));
        level.addPlayer(new Player(Player.PlayerType.P_TYPE_HOLE, new Position(16, 1)));
        
        level.addTargetPosition(new Position(8, 13));
        level.addTargetPosition(new Position(9, 13));
        
        LogicGate andGate1 = new LogicGate(LogicGate.GateType.AND, new Position(4, 4));
        andGate1.addInputPosition(new Position(2, 4));
        andGate1.addInputPosition(new Position(6, 4));
        andGate1.addControlledPosition(new Position(4, 6));
        level.addLogicGate(andGate1);
        
        LogicGate andGate2 = new LogicGate(LogicGate.GateType.AND, new Position(13, 4));
        andGate2.addInputPosition(new Position(11, 4));
        andGate2.addInputPosition(new Position(15, 4));
        andGate2.addControlledPosition(new Position(13, 6));
        level.addLogicGate(andGate2);
        
        LogicGate xorGate = new LogicGate(LogicGate.GateType.XOR, new Position(8, 7));
        xorGate.addInputPosition(new Position(4, 7));
        xorGate.addInputPosition(new Position(13, 7));
        xorGate.addControlledPosition(new Position(8, 9));
        xorGate.addControlledPosition(new Position(9, 9));
        level.addLogicGate(xorGate);
        
        LogicGate orGate = new LogicGate(LogicGate.GateType.OR, new Position(8, 10));
        orGate.addInputPosition(new Position(6, 10));
        orGate.addInputPosition(new Position(11, 10));
        orGate.addControlledPosition(new Position(8, 12));
        orGate.addControlledPosition(new Position(9, 12));
        level.addLogicGate(orGate);
        
        for (int x = 2; x <= 15; x += 4) {
            for (int y = 2; y <= 12; y += 3) {
                if ((x / 4 + y / 3) % 3 != 0) {
                    level.setTile(x, y, Tile.TileType.INSULATOR);
                    level.setTile(x + 1, y, Tile.TileType.INSULATOR);
                }
            }
        }
        
        for (int x = 7; x <= 10; x++) {
            for (int y = 3; y <= 9; y += 3) {
                if (y != 7 && y != 10) {
                    level.setTile(x, y, Tile.TileType.INSULATOR);
                }
            }
        }
        
        for (int x = 1; x <= 16; x++) {
            if (x != 8 && x != 9) {
                level.setTile(x, 12, Tile.TileType.INSULATOR);
            }
        }
        
        for (int x = 6; x <= 11; x++) {
            if (x != 8 && x != 9) {
                level.setTile(x, 11, Tile.TileType.INSULATOR);
            }
        }
        
        for (int x = 3; x <= 5; x++) {
            level.setTile(x, 5, Tile.TileType.INSULATOR);
        }
        for (int x = 12; x <= 14; x++) {
            level.setTile(x, 5, Tile.TileType.INSULATOR);
        }
        
        for (int x = 6; x <= 11; x++) {
            level.setTile(x, 5, Tile.TileType.INSULATOR);
        }
        for (int x = 6; x <= 11; x++) {
            level.setTile(x, 6, Tile.TileType.INSULATOR);
        }
        
        for (int x = 7; x <= 10; x++) {
            level.setTile(x, 8, Tile.TileType.INSULATOR);
        }
        for (int x = 7; x <= 10; x++) {
            if (x != 8 && x != 9) {
                level.setTile(x, 9, Tile.TileType.INSULATOR);
            }
        }
        for (int x = 7; x <= 10; x++) {
            if (x != 8 && x != 9) {
                level.setTile(x, 10, Tile.TileType.INSULATOR);
            }
        }
        
        level.setTile(4, 6, Tile.TileType.INSULATOR);
        level.setTile(13, 6, Tile.TileType.INSULATOR);
        level.setTile(8, 5, Tile.TileType.INSULATOR);
        level.setTile(9, 5, Tile.TileType.INSULATOR);
        level.setTile(8, 6, Tile.TileType.INSULATOR);
        level.setTile(9, 6, Tile.TileType.INSULATOR);
        level.setTile(8, 9, Tile.TileType.INSULATOR);
        level.setTile(9, 9, Tile.TileType.INSULATOR);
        level.setTile(8, 12, Tile.TileType.INSULATOR);
        level.setTile(9, 12, Tile.TileType.INSULATOR);
        
        return level;
    }
}
