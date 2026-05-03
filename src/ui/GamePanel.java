package ui;

import model.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GamePanel extends JPanel implements KeyListener {
    private static final int TILE_SIZE = 50;
    private static final int PADDING = 20;
    
    private GameModel gameModel;
    private Level level;
    private JFrame parentFrame;
    private boolean showShortCircuitEffect;
    
    private Color backgroundColor = new Color(20, 30, 50);
    private Color conductorColor = new Color(30, 60, 100);
    private Color insulatorColor = new Color(120, 120, 130);
    private Color electronColor = new Color(60, 150, 255);
    private Color holeColor = new Color(255, 80, 80);
    private Color targetColor = new Color(255, 220, 60);
    private Color gateColor = new Color(100, 200, 150);
    private Color gateActiveColor = new Color(150, 255, 200);
    
    public GamePanel(GameModel gameModel, JFrame parentFrame) {
        this.gameModel = gameModel;
        this.level = gameModel.getCurrentLevel();
        this.parentFrame = parentFrame;
        this.showShortCircuitEffect = false;
        
        setBackground(backgroundColor);
        setFocusable(true);
        addKeyListener(this);
        
        int panelWidth = level.getWidth() * TILE_SIZE + PADDING * 2;
        int panelHeight = level.getHeight() * TILE_SIZE + PADDING * 2 + 60;
        setPreferredSize(new Dimension(panelWidth, panelHeight));
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        drawGrid(g2d);
        drawTargets(g2d);
        drawLogicGates(g2d);
        drawPlayers(g2d);
        drawInfoPanel(g2d);
        
        if (showShortCircuitEffect) {
            drawShortCircuitEffect(g2d);
        }
    }
    
    private void drawGrid(Graphics2D g2d) {
        for (int y = 0; y < level.getHeight(); y++) {
            for (int x = 0; x < level.getWidth(); x++) {
                int px = PADDING + x * TILE_SIZE;
                int py = PADDING + y * TILE_SIZE;
                
                Tile tile = level.getTile(x, y);
                Color tileColor;
                
                switch (tile.getType()) {
                    case INSULATOR:
                        tileColor = insulatorColor;
                        break;
                    case CONDUCTOR:
                    case EMPTY:
                    default:
                        tileColor = conductorColor;
                        break;
                }
                
                g2d.setColor(tileColor);
                g2d.fillRect(px, py, TILE_SIZE, TILE_SIZE);
                
                g2d.setColor(new Color(50, 80, 120));
                g2d.setStroke(new BasicStroke(1));
                g2d.drawRect(px, py, TILE_SIZE, TILE_SIZE);
                
                if (tile.getType() == Tile.TileType.INSULATOR) {
                    g2d.setColor(new Color(90, 90, 100));
                    g2d.fillRect(px + 5, py + 5, TILE_SIZE - 10, TILE_SIZE - 10);
                    g2d.setColor(new Color(140, 140, 150));
                    g2d.fillRect(px + 8, py + 8, TILE_SIZE - 16, TILE_SIZE - 16);
                }
            }
        }
    }
    
    private void drawTargets(Graphics2D g2d) {
        for (Position targetPos : level.getTargetPositions()) {
            int px = PADDING + targetPos.getX() * TILE_SIZE;
            int py = PADDING + targetPos.getY() * TILE_SIZE;
            
            float hue = (System.currentTimeMillis() % 2000) / 2000f;
            Color glowColor = new Color(
                Color.HSBtoRGB(hue * 0.1f + 0.1f, 0.8f, 1f)
            );
            
            g2d.setColor(glowColor);
            g2d.setStroke(new BasicStroke(3));
            g2d.drawRect(px + 2, py + 2, TILE_SIZE - 4, TILE_SIZE - 4);
            
            g2d.setColor(new Color(255, 220, 60, 100));
            g2d.fillRect(px + 5, py + 5, TILE_SIZE - 10, TILE_SIZE - 10);
            
            g2d.setColor(targetColor);
            g2d.fillRect(px + 15, py + 15, TILE_SIZE - 30, TILE_SIZE - 30);
        }
    }
    
    private void drawLogicGates(Graphics2D g2d) {
        for (LogicGate gate : level.getLogicGates()) {
            Position pos = gate.getPosition();
            int px = PADDING + pos.getX() * TILE_SIZE;
            int py = PADDING + pos.getY() * TILE_SIZE;
            
            Color color = gate.isActive() ? gateActiveColor : gateColor;
            
            g2d.setColor(color);
            g2d.fillRect(px + 5, py + 5, TILE_SIZE - 10, TILE_SIZE - 10);
            
            g2d.setColor(Color.WHITE);
            g2d.setFont(new Font("Arial", Font.BOLD, 24));
            FontMetrics fm = g2d.getFontMetrics();
            String symbol = String.valueOf(gate.getSymbol());
            int textX = px + (TILE_SIZE - fm.stringWidth(symbol)) / 2;
            int textY = py + (TILE_SIZE + fm.getAscent()) / 2 - 5;
            g2d.drawString(symbol, textX, textY);
            
            for (Position inputPos : gate.getInputPositions()) {
                int ipx = PADDING + inputPos.getX() * TILE_SIZE;
                int ipy = PADDING + inputPos.getY() * TILE_SIZE;
                
                g2d.setColor(new Color(150, 255, 150, 80));
                g2d.fillRect(ipx + 8, ipy + 8, TILE_SIZE - 16, TILE_SIZE - 16);
            }
            
            for (Position outputPos : gate.getOutputPositions()) {
                int opx = PADDING + outputPos.getX() * TILE_SIZE;
                int opy = PADDING + outputPos.getY() * TILE_SIZE;
                
                g2d.setColor(new Color(100, 200, 255, 80));
                g2d.fillRect(opx + 8, opy + 8, TILE_SIZE - 16, TILE_SIZE - 16);
            }
        }
    }
    
    private void drawPlayers(Graphics2D g2d) {
        for (Player player : level.getPlayers()) {
            if (!player.isActive()) {
                continue;
            }
            
            Position pos = player.getPosition();
            int px = PADDING + pos.getX() * TILE_SIZE;
            int py = PADDING + pos.getY() * TILE_SIZE;
            
            Color playerColor = (player.getType() == Player.PlayerType.N_TYPE_ELECTRON) 
                ? electronColor : holeColor;
            
            g2d.setColor(new Color(playerColor.getRed(), playerColor.getGreen(), playerColor.getBlue(), 50));
            g2d.fillOval(px + 2, py + 2, TILE_SIZE - 4, TILE_SIZE - 4);
            
            g2d.setColor(playerColor);
            g2d.fillRoundRect(px + 8, py + 8, TILE_SIZE - 16, TILE_SIZE - 16, 8, 8);
            
            g2d.setColor(Color.WHITE);
            g2d.setFont(new Font("Arial", Font.BOLD, 20));
            FontMetrics fm = g2d.getFontMetrics();
            String symbol = String.valueOf(player.getSymbol());
            int textX = px + (TILE_SIZE - fm.stringWidth(symbol)) / 2;
            int textY = py + (TILE_SIZE + fm.getAscent()) / 2 - 5;
            g2d.drawString(symbol, textX, textY);
        }
    }
    
    private void drawInfoPanel(Graphics2D g2d) {
        int panelY = PADDING + level.getHeight() * TILE_SIZE + 10;
        int panelHeight = 50;
        
        g2d.setColor(new Color(40, 50, 70));
        g2d.fillRect(PADDING, panelY, getWidth() - PADDING * 2, panelHeight);
        
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("微软雅黑", Font.BOLD, 14));
        
        String levelInfo = String.format("关卡: %s | 难度: %s", 
            level.getName(), 
            level.getDifficulty() == Level.Difficulty.EASY ? "简单" : 
            level.getDifficulty() == Level.Difficulty.MEDIUM ? "中等" : "困难");
        
        String moveInfo = String.format("步数: %d/%s", 
            gameModel.getMoveCount(), 
            level.getMaxMoves() > 0 ? level.getMaxMoves() : "无限制");
        
        String controls = "电子: 方向键 | 空穴: WASD | R: 重置 | ESC: 返回";
        
        FontMetrics fm = g2d.getFontMetrics();
        
        g2d.drawString(levelInfo, PADDING + 15, panelY + 20);
        g2d.drawString(moveInfo, PADDING + 15, panelY + 40);
        
        g2d.setColor(new Color(180, 200, 220));
        g2d.setFont(new Font("微软雅黑", Font.PLAIN, 12));
        g2d.drawString(controls, getWidth() - PADDING - 15 - fm.stringWidth(controls), panelY + 30);
    }
    
    private void drawShortCircuitEffect(Graphics2D g2d) {
        Player electron = level.getPlayer(Player.PlayerType.N_TYPE_ELECTRON);
        Player hole = level.getPlayer(Player.PlayerType.P_TYPE_HOLE);
        
        if (electron == null || hole == null) return;
        
        Position ePos = electron.getPosition();
        Position hPos = hole.getPosition();
        
        int ex = PADDING + ePos.getX() * TILE_SIZE + TILE_SIZE / 2;
        int ey = PADDING + ePos.getY() * TILE_SIZE + TILE_SIZE / 2;
        int hx = PADDING + hPos.getX() * TILE_SIZE + TILE_SIZE / 2;
        int hy = PADDING + hPos.getY() * TILE_SIZE + TILE_SIZE / 2;
        
        float alpha = 1.0f;
        for (int i = 0; i < 10; i++) {
            int offsetX = (int) (Math.random() * 10 - 5);
            int offsetY = (int) (Math.random() * 10 - 5);
            
            Color sparkColor = new Color(1f, 0.3f + (float) Math.random() * 0.3f, 0.1f, alpha);
            g2d.setColor(sparkColor);
            g2d.setStroke(new BasicStroke(2 + (float) Math.random() * 2));
            g2d.drawLine(ex + offsetX, ey + offsetY, hx + offsetX, hy + offsetY);
            alpha -= 0.08f;
        }
        
        g2d.setColor(new Color(1f, 0.5f, 0.2f, 0.3f));
        g2d.fillOval(ex - 30, ey - 30, 60, 60);
        g2d.fillOval(hx - 30, hy - 30, 60, 60);
    }
    
    @Override
    public void keyTyped(KeyEvent e) {
    }
    
    @Override
    public void keyPressed(KeyEvent e) {
        int keyCode = e.getKeyCode();
        
        if (keyCode == KeyEvent.VK_ESCAPE) {
            parentFrame.dispose();
            return;
        }
        
        if (keyCode == KeyEvent.VK_R) {
            resetGame();
            return;
        }
        
        boolean moved = false;
        Player.PlayerType playerType = null;
        int dx = 0, dy = 0;
        
        switch (keyCode) {
            case KeyEvent.VK_UP:
                playerType = Player.PlayerType.N_TYPE_ELECTRON;
                dy = -1;
                break;
            case KeyEvent.VK_DOWN:
                playerType = Player.PlayerType.N_TYPE_ELECTRON;
                dy = 1;
                break;
            case KeyEvent.VK_LEFT:
                playerType = Player.PlayerType.N_TYPE_ELECTRON;
                dx = -1;
                break;
            case KeyEvent.VK_RIGHT:
                playerType = Player.PlayerType.N_TYPE_ELECTRON;
                dx = 1;
                break;
                
            case KeyEvent.VK_W:
                playerType = Player.PlayerType.P_TYPE_HOLE;
                dy = -1;
                break;
            case KeyEvent.VK_S:
                playerType = Player.PlayerType.P_TYPE_HOLE;
                dy = 1;
                break;
            case KeyEvent.VK_A:
                playerType = Player.PlayerType.P_TYPE_HOLE;
                dx = -1;
                break;
            case KeyEvent.VK_D:
                playerType = Player.PlayerType.P_TYPE_HOLE;
                dx = 1;
                break;
        }
        
        if (playerType != null) {
            moved = gameModel.movePlayer(playerType, dx, dy);
        }
        
        if (moved) {
            repaint();
            checkGameState();
        }
    }
    
    @Override
    public void keyReleased(KeyEvent e) {
    }
    
    private void checkGameState() {
        if (gameModel.isGameOver() && !gameModel.isGameWon()) {
            showShortCircuitEffect = true;
            repaint();
            
            Timer timer = new Timer(800, e -> {
                showShortCircuitEffect = false;
                showGameOverDialog();
            });
            timer.setRepeats(false);
            timer.start();
        } else if (gameModel.isGameWon()) {
            showWinDialog();
        }
    }
    
    private void showGameOverDialog() {
        int option = JOptionPane.showOptionDialog(
            this,
            gameModel.getGameMessage() + "\n\n是否重新尝试？",
            "游戏失败",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.ERROR_MESSAGE,
            null,
            new String[]{"重新开始", "返回主菜单"},
            "重新开始"
        );
        
        if (option == JOptionPane.YES_OPTION) {
            resetGame();
        } else {
            parentFrame.dispose();
        }
    }
    
    private void showWinDialog() {
        int option = JOptionPane.showOptionDialog(
            this,
            gameModel.getGameMessage() + "\n\n使用了 " + gameModel.getMoveCount() + " 步完成！",
            "恭喜通关！",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.INFORMATION_MESSAGE,
            null,
            new String[]{"再玩一次", "返回主菜单"},
            "再玩一次"
        );
        
        if (option == JOptionPane.YES_OPTION) {
            resetGame();
        } else {
            parentFrame.dispose();
        }
    }
    
    private void resetGame() {
        gameModel.resetGame();
        showShortCircuitEffect = false;
        repaint();
    }
    
    public void startAnimation() {
        Timer timer = new Timer(50, e -> repaint());
        timer.start();
    }
}
