package ui;

import data.LevelData;
import model.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class LevelSelector extends JDialog {
    private JFrame parentFrame;
    private JTable levelTable;
    private DefaultTableModel tableModel;
    private JComboBox<String> difficultyFilter;
    private List<Level> allLevels;
    
    public LevelSelector(JFrame parent) {
        super(parent, "选择关卡", true);
        this.parentFrame = parent;
        
        setSize(700, 500);
        setLocationRelativeTo(parent);
        setResizable(false);
        
        allLevels = LevelData.getAllLevels();
        createUI();
    }
    
    private void createUI() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(25, 35, 55));
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        
        // 标题面板
        JPanel titlePanel = new JPanel();
        titlePanel.setOpaque(false);
        titlePanel.setLayout(new BorderLayout());
        
        JLabel titleLabel = new JLabel("选择关卡");
        titleLabel.setFont(new Font("微软雅黑", Font.BOLD, 24));
        titleLabel.setForeground(new Color(100, 200, 255));
        titlePanel.add(titleLabel, BorderLayout.WEST);
        
        // 难度筛选
        JPanel filterPanel = new JPanel();
        filterPanel.setOpaque(false);
        JLabel filterLabel = new JLabel("难度: ");
        filterLabel.setForeground(Color.WHITE);
        filterLabel.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        
        String[] difficulties = {"全部", "简单", "中等", "困难"};
        difficultyFilter = new JComboBox<>(difficulties);
        difficultyFilter.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        difficultyFilter.addActionListener(e -> filterLevels());
        
        filterPanel.add(filterLabel);
        filterPanel.add(difficultyFilter);
        titlePanel.add(filterPanel, BorderLayout.EAST);
        
        mainPanel.add(titlePanel, BorderLayout.NORTH);
        
        // 关卡表格
        String[] columnNames = {"#", "关卡名称", "描述", "难度", "大小"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        levelTable = new JTable(tableModel);
        levelTable.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        levelTable.setRowHeight(30);
        levelTable.getTableHeader().setFont(new Font("微软雅黑", Font.BOLD, 14));
        levelTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        levelTable.setGridColor(new Color(80, 100, 140));
        levelTable.setBackground(new Color(35, 45, 70));
        levelTable.setForeground(Color.WHITE);
        levelTable.setSelectionBackground(new Color(60, 100, 160));
        levelTable.setSelectionForeground(Color.WHITE);
        
        JScrollPane scrollPane = new JScrollPane(levelTable);
        scrollPane.getViewport().setBackground(new Color(35, 45, 70));
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(60, 80, 120)));
        
        levelTable.addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    startSelectedLevel();
                }
            }
        });
        
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        
        // 按钮面板
        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.setLayout(new FlowLayout(FlowLayout.RIGHT, 15, 10));
        
        JButton startButton = createButton("开始游戏", new Color(60, 180, 120), e -> startSelectedLevel());
        JButton cancelButton = createButton("返回", new Color(120, 120, 130), e -> dispose());
        
        buttonPanel.add(startButton);
        buttonPanel.add(cancelButton);
        
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
        loadAllLevels();
    }
    
    private JButton createButton(String text, Color bgColor, java.awt.event.ActionListener action) {
        JButton button = new JButton(text);
        button.setFont(new Font("微软雅黑", Font.BOLD, 14));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(120, 35));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor.brighter());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor);
            }
        });
        
        button.addActionListener(action);
        return button;
    }
    
    private void loadAllLevels() {
        tableModel.setRowCount(0);
        for (Level level : allLevels) {
            String difficultyStr;
            switch (level.getDifficulty()) {
                case EASY: difficultyStr = "简单"; break;
                case MEDIUM: difficultyStr = "中等"; break;
                case HARD: difficultyStr = "困难"; break;
                default: difficultyStr = "未知";
            }
            String sizeStr = level.getWidth() + "x" + level.getHeight();
            tableModel.addRow(new Object[]{
                level.getId(),
                level.getName(),
                level.getDescription(),
                difficultyStr,
                sizeStr
            });
        }
    }
    
    private void filterLevels() {
        String selected = (String) difficultyFilter.getSelectedItem();
        tableModel.setRowCount(0);
        
        Level.Difficulty filter = null;
        if ("简单".equals(selected)) filter = Level.Difficulty.EASY;
        else if ("中等".equals(selected)) filter = Level.Difficulty.MEDIUM;
        else if ("困难".equals(selected)) filter = Level.Difficulty.HARD;
        
        for (Level level : allLevels) {
            if (filter == null || level.getDifficulty() == filter) {
                String difficultyStr;
                switch (level.getDifficulty()) {
                    case EASY: difficultyStr = "简单"; break;
                    case MEDIUM: difficultyStr = "中等"; break;
                    case HARD: difficultyStr = "困难"; break;
                    default: difficultyStr = "未知";
                }
                String sizeStr = level.getWidth() + "x" + level.getHeight();
                tableModel.addRow(new Object[]{
                    level.getId(),
                    level.getName(),
                    level.getDescription(),
                    difficultyStr,
                    sizeStr
                });
            }
        }
    }
    
    private void startSelectedLevel() {
        int selectedRow = levelTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, 
                "请先选择一个关卡！", 
                "提示", 
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        int levelId = (int) tableModel.getValueAt(selectedRow, 0);
        Level selectedLevel = findLevelById(levelId);
        
        if (selectedLevel != null) {
            dispose();
            startGame(selectedLevel);
        }
    }
    
    private Level findLevelById(int id) {
        for (Level level : allLevels) {
            if (level.getId() == id) {
                return copyLevel(level);
            }
        }
        return null;
    }
    
    private Level copyLevel(Level original) {
        Level copy = new Level(
            original.getId(),
            original.getName(),
            original.getDescription(),
            original.getWidth(),
            original.getHeight(),
            original.getDifficulty(),
            original.isUseRandomSpawn()
        );
        copy.setMaxMoves(original.getMaxMoves());
        
        for (int y = 0; y < original.getHeight(); y++) {
            for (int x = 0; x < original.getWidth(); x++) {
                Tile originalTile = original.getTile(x, y);
                copy.setTile(x, y, originalTile.getType());
            }
        }
        
        for (Position target : original.getTargetPositions()) {
            copy.addTargetPosition(new Position(target.getX(), target.getY()));
        }
        
        for (LogicGate gate : original.getLogicGates()) {
            LogicGate newGate = new LogicGate(gate.getType(), 
                new Position(gate.getPosition().getX(), gate.getPosition().getY()));
            
            for (Position input : gate.getInputPositions()) {
                newGate.addInputPosition(new Position(input.getX(), input.getY()));
            }
            for (Position output : gate.getOutputPositions()) {
                newGate.addOutputPosition(new Position(output.getX(), output.getY()));
            }
            
            copy.addLogicGate(newGate);
        }
        
        if (original.isUseRandomSpawn()) {
            Player electron = new Player(Player.PlayerType.N_TYPE_ELECTRON, new Position(0, 0));
            Player hole = new Player(Player.PlayerType.P_TYPE_HOLE, new Position(0, 0));
            copy.addPlayer(electron);
            copy.addPlayer(hole);
            copy.randomizePlayerPositions();
        } else {
            for (Player player : original.getPlayers()) {
                Player newPlayer = new Player(player.getType(), 
                    new Position(player.getPosition().getX(), player.getPosition().getY()));
                copy.addPlayer(newPlayer);
            }
        }
        
        return copy;
    }
    
    private void startGame(Level level) {
        JFrame gameFrame = new JFrame("芯片迷宫 - " + level.getName());
        gameFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        GameModel gameModel = new GameModel(level);
        GamePanel gamePanel = new GamePanel(gameModel, gameFrame);
        
        gameFrame.add(gamePanel);
        gameFrame.pack();
        gameFrame.setLocationRelativeTo(parentFrame);
        gameFrame.setResizable(false);
        gameFrame.setVisible(true);
        
        gamePanel.requestFocusInWindow();
        gamePanel.startAnimation();
    }
}
