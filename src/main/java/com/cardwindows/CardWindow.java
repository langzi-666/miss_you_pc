package com.cardwindows;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;

/**
 * 卡片窗口类：实现彩色卡片样式和拖拽功能
 */
public class CardWindow extends JFrame {
    
    private String message;
    private Color cardColor;
    private Point mouseOffset;
    
    public CardWindow(String message, Color cardColor) {
        this.message = message;
        this.cardColor = cardColor;
        
        initializeWindow();
        createCardContent();
        setupDragListeners();
    }
    
    /**
     * 初始化窗口属性
     */
    private void initializeWindow() {
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setBackground(new Color(0, 0, 0, 0));
        setSize(400, 250);
        setLocationRelativeTo(null);
        
        // 设置窗口形状为圆角矩形
        updateWindowShape();
        
        // 监听窗口大小变化，更新形状
        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                updateWindowShape();
            }
        });
    }
    
    /**
     * 更新窗口形状为圆角矩形
     */
    private void updateWindowShape() {
        RoundRectangle2D roundedRect = new RoundRectangle2D.Float(
            0, 0, getWidth(), getHeight(), 15, 15);
        setShape(roundedRect);
    }
    
    /**
     * 创建卡片内容
     */
    private void createCardContent() {
        setLayout(new BorderLayout());
        
        // 创建文本标签
        JLabel messageLabel = new JLabel(message, SwingConstants.CENTER);
        messageLabel.setFont(new Font("Microsoft YaHei", Font.PLAIN, 28));
        messageLabel.setForeground(new Color(50, 50, 50));
        
        // 创建主面板，用于绘制背景和按钮
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                
                // 启用抗锯齿
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, 
                    RenderingHints.VALUE_ANTIALIAS_ON);
                
                // 设置圆角矩形
                int width = getWidth();
                int height = getHeight();
                int arc = 15; // 圆角半径
                
                // 绘制卡片背景（带圆角）
                RoundRectangle2D roundedRect = new RoundRectangle2D.Float(
                    0, 0, width, height, arc, arc);
                
                // 设置卡片颜色
                g2.setColor(cardColor);
                g2.fill(roundedRect);
                
                // 绘制边框（浅灰色）
                g2.setColor(new Color(200, 200, 200, 100));
                g2.setStroke(new BasicStroke(1.5f));
                g2.draw(roundedRect);
                
                // 绘制窗口控制按钮（三个圆形按钮）
                drawWindowControls(g2, width);
                
                g2.dispose();
            }
        };
        
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setOpaque(false);
        mainPanel.add(messageLabel, BorderLayout.CENTER);
        
        setContentPane(mainPanel);
    }
    
    /**
     * 绘制窗口控制按钮（红、黄、绿）
     */
    private void drawWindowControls(Graphics2D g2, int panelWidth) {
        int buttonSize = 12;
        int buttonSpacing = 8;
        int startX = 12;
        int startY = 12;
        
        // 红色按钮（关闭）
        g2.setColor(new Color(255, 95, 86));
        g2.fillOval(startX, startY, buttonSize, buttonSize);
        
        // 黄色按钮（最小化）
        g2.setColor(new Color(255, 189, 46));
        g2.fillOval(startX + buttonSize + buttonSpacing, startY, 
            buttonSize, buttonSize);
        
        // 绿色按钮（最大化）
        g2.setColor(new Color(38, 201, 54));
        g2.fillOval(startX + (buttonSize + buttonSpacing) * 2, startY, 
            buttonSize, buttonSize);
    }
    
    /**
     * 设置拖拽监听器
     */
    private void setupDragListeners() {
        mouseOffset = new Point();
        
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                // 检查是否点击了关闭按钮（红色按钮）
                if (isClickOnCloseButton(e.getX(), e.getY())) {
                    dispose(); // 关闭窗口
                    return;
                }
                
                // 检查是否点击了最小化按钮（黄色按钮）
                if (isClickOnMinimizeButton(e.getX(), e.getY())) {
                    setState(JFrame.ICONIFIED); // 最小化窗口
                    return;
                }
                
                // 检查是否点击了最大化按钮（绿色按钮）
                if (isClickOnMaximizeButton(e.getX(), e.getY())) {
                    if (getExtendedState() == JFrame.MAXIMIZED_BOTH) {
                        setExtendedState(JFrame.NORMAL); // 恢复窗口
                    } else {
                        setExtendedState(JFrame.MAXIMIZED_BOTH); // 最大化窗口
                    }
                    return;
                }
                
                // 如果不是点击按钮，则记录鼠标位置用于拖拽
                mouseOffset.x = e.getX();
                mouseOffset.y = e.getY();
            }
        });
        
        addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                // 如果窗口处于最大化状态，不进行拖拽
                if (getExtendedState() == JFrame.MAXIMIZED_BOTH) {
                    return;
                }
                
                Point currentLocation = getLocation();
                setLocation(
                    currentLocation.x + e.getX() - mouseOffset.x,
                    currentLocation.y + e.getY() - mouseOffset.y
                );
            }
        });
    }
    
    /**
     * 检查是否点击了关闭按钮
     */
    private boolean isClickOnCloseButton(int x, int y) {
        int buttonSize = 12;
        int startX = 12;
        int startY = 12;
        
        return x >= startX && x <= startX + buttonSize &&
               y >= startY && y <= startY + buttonSize;
    }
    
    /**
     * 检查是否点击了最小化按钮
     */
    private boolean isClickOnMinimizeButton(int x, int y) {
        int buttonSize = 12;
        int buttonSpacing = 8;
        int startX = 12 + buttonSize + buttonSpacing;
        int startY = 12;
        
        return x >= startX && x <= startX + buttonSize &&
               y >= startY && y <= startY + buttonSize;
    }
    
    /**
     * 检查是否点击了最大化按钮
     */
    private boolean isClickOnMaximizeButton(int x, int y) {
        int buttonSize = 12;
        int buttonSpacing = 8;
        int startX = 12 + (buttonSize + buttonSpacing) * 2;
        int startY = 12;
        
        return x >= startX && x <= startX + buttonSize &&
               y >= startY && y <= startY + buttonSize;
    }
}

