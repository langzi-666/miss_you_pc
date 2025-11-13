package com.cardwindows;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * 主类：创建多个彩色卡片窗口，铺满全屏并逐个显示
 */
public class Main {
    
    // 卡片文本内容（扩展到更多）
    private static final String[] MESSAGES = {
        "别熬夜",
        "天冷了,多穿衣服",
        "今天过得开心",
        "保持微笑呀",
        "早点休息",
        "好好爱自己",
        "记得吃水果",
        "我想你了",
        "注意保暖",
        "记得喝水",
        "今天也要加油",
        "记得按时吃饭",
        "保持好心情",
        "记得运动",
        "放松一下",
        "相信你自己",
        "一切都会好的",
        "微笑面对生活",
        "记得深呼吸",
        "保持积极心态",
        "今天很棒",
        "你是最棒的",
        "坚持下去",
        "享受当下",
        "记得感恩",
        "保持专注",
        "相信自己",
        "梦想会实现",
        "加油努力",
        "保持耐心"
    };
    
    // 卡片颜色（扩展到更多）
    private static final Color[] CARD_COLORS = {
        new Color(230, 220, 250), // 浅紫色
        new Color(220, 240, 255), // 浅蓝色
        new Color(255, 240, 250), // 浅粉色
        Color.WHITE,              // 白色
        new Color(240, 255, 240), // 浅绿色
        new Color(255, 255, 220), // 浅黄色
        new Color(255, 235, 205), // 浅橙色
        new Color(255, 245, 245), // 浅红色
        new Color(245, 255, 250), // 薄荷绿
        new Color(250, 250, 255), // 淡蓝色
        new Color(255, 250, 240), // 浅米色
        new Color(240, 248, 255), // 爱丽丝蓝
        new Color(255, 248, 240), // 象牙白
        new Color(250, 240, 255), // 淡紫色
        new Color(240, 255, 255), // 淡青色
        new Color(255, 245, 238), // 贝壳白
        new Color(248, 248, 255), // 幽灵白
        new Color(255, 250, 250), // 雪花白
        new Color(240, 255, 240), // 蜜瓜绿
        new Color(255, 239, 213), // 木瓜橙
        new Color(230, 230, 250), // 淡紫色
        new Color(245, 245, 220), // 米黄色
        new Color(255, 228, 225), // 淡粉色
        new Color(224, 255, 255), // 淡青色
        new Color(255, 250, 205), // 柠檬雪纺
        new Color(238, 233, 233), // 雾玫瑰
        new Color(255, 248, 220), // 玉米丝
        new Color(240, 248, 255), // 天蓝色
        new Color(250, 235, 215), // 古董白
        new Color(255, 228, 196)  // 双色布
    };
    
    private static final int MIN_WINDOW_WIDTH = 250;   // 最小窗口宽度
    private static final int MAX_WINDOW_WIDTH = 500;   // 最大窗口宽度
    private static final int MIN_WINDOW_HEIGHT = 180;  // 最小窗口高度
    private static final int MAX_WINDOW_HEIGHT = 350;  // 最大窗口高度
    private static final int DISPLAY_DELAY = 200;      // 每个窗口显示的延迟（毫秒）
    private static final double COVERAGE_FACTOR = 1.2; // 覆盖因子（1.2表示生成的窗口总面积是屏幕的1.2倍，确保铺满）
    
    public static void main(String[] args) {
        // 使用Swing事件调度线程
        SwingUtilities.invokeLater(() -> {
            createCardWindows();
        });
    }
    
    /**
     * 创建多个卡片窗口，随机大小和位置，铺满全屏并逐个显示
     */
    private static void createCardWindows() {
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int screenWidth = screenSize.width;
        int screenHeight = screenSize.height;
        long screenArea = (long) screenWidth * screenHeight;
        
        Random random = new Random();
        
        // 计算平均窗口面积
        int avgWidth = (MIN_WINDOW_WIDTH + MAX_WINDOW_WIDTH) / 2;
        int avgHeight = (MIN_WINDOW_HEIGHT + MAX_WINDOW_HEIGHT) / 2;
        long avgWindowArea = (long) avgWidth * avgHeight;
        
        // 根据屏幕面积和覆盖因子计算需要的窗口数量
        int totalWindows = (int) ((screenArea * COVERAGE_FACTOR) / avgWindowArea);
        
        // 确保至少有足够数量的窗口
        totalWindows = Math.max(totalWindows, 20);
        
        // 生成窗口信息列表
        List<CardWindowInfo> windowInfos = new ArrayList<>();
        List<String> messagesList = new ArrayList<>();
        List<Color> colorsList = new ArrayList<>();
        
        // 扩展消息和颜色数组
        for (int i = 0; i < totalWindows; i++) {
            messagesList.add(MESSAGES[i % MESSAGES.length]);
            colorsList.add(CARD_COLORS[i % CARD_COLORS.length]);
        }
        
        // 打乱消息和颜色顺序
        for (int i = messagesList.size() - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            String tempMsg = messagesList.get(i);
            Color tempColor = colorsList.get(i);
            messagesList.set(i, messagesList.get(j));
            messagesList.set(j, tempMsg);
            colorsList.set(i, colorsList.get(j));
            colorsList.set(j, tempColor);
        }
        
        // 为每个窗口随机生成位置和大小
        for (int i = 0; i < totalWindows; i++) {
            // 随机生成窗口大小
            int windowWidth = MIN_WINDOW_WIDTH + random.nextInt(MAX_WINDOW_WIDTH - MIN_WINDOW_WIDTH + 1);
            int windowHeight = MIN_WINDOW_HEIGHT + random.nextInt(MAX_WINDOW_HEIGHT - MIN_WINDOW_HEIGHT + 1);
            
            // 随机生成窗口位置（确保窗口在屏幕范围内）
            int maxX = Math.max(0, screenWidth - windowWidth);
            int maxY = Math.max(0, screenHeight - windowHeight);
            int x = random.nextInt(maxX + 1);
            int y = random.nextInt(maxY + 1);
            
            windowInfos.add(new CardWindowInfo(
                messagesList.get(i),
                colorsList.get(i),
                x, y, windowWidth, windowHeight
            ));
        }
        
        // 打乱窗口显示顺序，让显示更随机
        for (int i = windowInfos.size() - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            CardWindowInfo temp = windowInfos.get(i);
            windowInfos.set(i, windowInfos.get(j));
            windowInfos.set(j, temp);
        }
        
        // 逐个显示窗口
        Timer timer = new Timer(DISPLAY_DELAY, null);
        final int[] currentIndex = {0};
        
        timer.addActionListener(e -> {
            if (currentIndex[0] < windowInfos.size()) {
                CardWindowInfo info = windowInfos.get(currentIndex[0]);
                CardWindow cardWindow = new CardWindow(info.message, info.color);
                cardWindow.setLocation(info.x, info.y);
                cardWindow.setSize(info.width, info.height);
                cardWindow.setVisible(true);
                currentIndex[0]++;
            } else {
                timer.stop();
            }
        });
        
        timer.start();
    }
    
    /**
     * 窗口信息类
     */
    private static class CardWindowInfo {
        String message;
        Color color;
        int x, y, width, height;
        
        CardWindowInfo(String message, Color color, int x, int y, int width, int height) {
            this.message = message;
            this.color = color;
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
        }
    }
    
}
