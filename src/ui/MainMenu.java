package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainMenu extends JFrame {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    
    public MainMenu() {
        setTitle("芯片迷宫 - 半导体双操解谜游戏");
        setSize(WIDTH, HEIGHT);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        
        createUI();
    }
    
    private void createUI() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(25, 35, 55));
        
        // 标题面板
        JPanel titlePanel = new JPanel();
        titlePanel.setOpaque(false);
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setBorder(BorderFactory.createEmptyBorder(60, 0, 40, 0));
        
        JLabel titleLabel = new JLabel("芯片迷宫");
        titleLabel.setFont(new Font("微软雅黑", Font.BOLD, 48));
        titleLabel.setForeground(new Color(100, 200, 255));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel subtitleLabel = new JLabel("半导体双操解谜游戏");
        subtitleLabel.setFont(new Font("微软雅黑", Font.PLAIN, 20));
        subtitleLabel.setForeground(new Color(150, 180, 220));
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        titlePanel.add(titleLabel);
        titlePanel.add(Box.createVerticalStrut(15));
        titlePanel.add(subtitleLabel);
        
        // 游戏说明面板
        JPanel infoPanel = new JPanel();
        infoPanel.setOpaque(false);
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setBorder(BorderFactory.createEmptyBorder(20, 100, 20, 100));
        
        JLabel[] infoLabels = {
            new JLabel("• 控制N型电子(蓝色)和P型空穴(红色)"),
            new JLabel("• 电子: 方向键移动 | 空穴: WASD键移动"),
            new JLabel("• 在导体上靠近会发生短路湮灭"),
            new JLabel("• 站在绝缘块上可以安全靠近"),
            new JLabel("• 激活逻辑门，到达目标位置通关")
        };
        
        for (JLabel label : infoLabels) {
            label.setFont(new Font("微软雅黑", Font.PLAIN, 14));
            label.setForeground(new Color(200, 220, 240));
            label.setAlignmentX(Component.LEFT_ALIGNMENT);
            infoPanel.add(label);
            infoPanel.add(Box.createVerticalStrut(8));
        }
        
        // 按钮面板
        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(30, 0, 50, 0));
        
        JButton startButton = createStyledButton("开始游戏", new Color(60, 180, 120), e -> openLevelSelector());
        JButton instructionsButton = createStyledButton("游戏说明", new Color(80, 140, 200), e -> showInstructions());
        JButton exitButton = createStyledButton("退出游戏", new Color(200, 80, 80), e -> System.exit(0));
        
        buttonPanel.add(startButton);
        buttonPanel.add(Box.createVerticalStrut(20));
        buttonPanel.add(instructionsButton);
        buttonPanel.add(Box.createVerticalStrut(20));
        buttonPanel.add(exitButton);
        
        mainPanel.add(titlePanel, BorderLayout.NORTH);
        mainPanel.add(infoPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    private JButton createStyledButton(String text, Color bgColor, ActionListener action) {
        JButton button = new JButton(text);
        button.setFont(new Font("微软雅黑", Font.BOLD, 18));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(200, 45));
        button.setMaximumSize(new Dimension(200, 45));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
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
    
    private void openLevelSelector() {
        LevelSelector levelSelector = new LevelSelector(this);
        levelSelector.setVisible(true);
    }
    
    private void showInstructions() {
        JFrame instructionsFrame = new JFrame("游戏说明");
        instructionsFrame.setSize(600, 500);
        instructionsFrame.setLocationRelativeTo(this);
        instructionsFrame.setResizable(false);
        
        JTextArea textArea = new JTextArea();
        textArea.setEditable(false);
        textArea.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        textArea.setMargin(new Insets(20, 20, 20, 20));
        textArea.setBackground(new Color(245, 248, 255));
        
        String instructions = 
            "【游戏背景】\n" +
            "在芯片迷宫中，你需要同时控制两个角色：N型电子和P型空穴。\n" +
            "通过巧妙的走位，利用绝缘地形隔离它们，激活逻辑门，最终恢复芯片的信号导通。\n\n" +
            "【游戏角色】\n" +
            "• N型电子（蓝色方块）：使用方向键 ↑↓←→ 控制移动\n" +
            "• P型空穴（红色方块）：使用 WASD 键控制移动\n\n" +
            "【游戏规则】\n" +
            "• 短路湮灭：当电子和空穴在导体（蓝色背景）上相邻或重叠时，会发生短路湮灭，游戏失败。\n" +
            "• 安全区域：站在绝缘块（浅灰色）上时，即使靠近也不会发生短路。\n" +
            "• 逻辑门：站在逻辑门的输入位置可以激活逻辑门。\n" +
            "  - 与门(&)：需要两个输入同时有角色\n" +
            "  - 或门(|)：只要一个输入有角色\n" +
            "  - 非门(!)：输入没有角色\n" +
            "  - 异或门(^)：需要奇数个输入有角色\n\n" +
            "【胜利条件】\n" +
            "让两个角色同时到达目标位置（黄色发光块）即可通关。\n\n" +
            "【快捷键】\n" +
            "• R：重置当前关卡\n" +
            "• ESC：返回主菜单";
        
        textArea.setText(instructions);
        textArea.setCaretPosition(0);
        
        JScrollPane scrollPane = new JScrollPane(textArea);
        instructionsFrame.add(scrollPane);
        instructionsFrame.setVisible(true);
    }
}
