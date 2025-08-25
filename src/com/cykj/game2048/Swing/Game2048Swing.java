package com.cykj.game2048.Swing;

import com.cykj.game2048.database.DataManager;
import com.cykj.game2048.database.DatabaseManager;
import com.cykj.game2048.gamemanager.GameManager;
import com.cykj.game2048.user.UserManager;
import com.cykj.game2048.util.Common;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.HashMap;

public class Game2048Swing extends JFrame {
    // 游戏核心组件
    private GameManager gameManager;
    private UserManager userManager;
    private DataManager dataManager;


    // 界面组件
    private JPanel gameGridPanel;
    private JLabel[][] tileLabels;
    private JLabel scoreLabel;
    private JLabel highScoreLabel;
    private JLabel timerLabel;
    private JButton undoButton;

    // 游戏状态
    private int currentUserId;
    private int currentRecordId = -1;
    private boolean isTimingMode = false;
    private int remainingSeconds;
    private Timer gameTimer;

    // 颜色配置
    private static final Color BG_COLOR = new Color(0xBBADA0);
    private static final Color EMPTY_TILE_COLOR = new Color(0xCDC1B4);
    private static final Color[] TILE_COLORS = {
            new Color(0xEEE4DA), new Color(0xEDE0C8), new Color(0xF2B179),
            new Color(0xF59563), new Color(0xF67C5F), new Color(0xF65E3B),
            new Color(0xEDCF72), new Color(0xEDCC61), new Color(0xEDC850),
            new Color(0xEDC53F), new Color(0xF3C32C)
    };
    private static final Color[] TEXT_COLORS = {
            new Color(0x776E65), new Color(0x776E65), new Color(0xF9F6F2),
            new Color(0xF9F6F2), new Color(0xF9F6F2), new Color(0xF9F6F2),
            new Color(0xF9F6F2), new Color(0xF9F6F2), new Color(0xF9F6F2),
            new Color(0xF9F6F2), new Color(0xF9F6F2)
    };

    public Game2048Swing() {
        initComponents();
        initGame();
    }

    private void initGame() {
        // 初始化核心游戏组件
        userManager = new UserManager();
        dataManager = new DataManager();
        gameManager = new GameManager();



        // 显示登录/注册界面
        showAuthDialog();
    }

    private void initComponents() {
        setTitle("2048 Game");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 650);
        setLocationRelativeTo(null);
        setResizable(false);

        // 创建主面板
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        mainPanel.setBackground(BG_COLOR);

        // 顶部面板 - 分数和标题
        JPanel topPanel = new JPanel(new GridLayout(1, 3, 10, 10));
        topPanel.setOpaque(false);

        JPanel scorePanel = createScorePanel("SCORE", "0");
        JPanel highScorePanel = createScorePanel("BEST", "0");
        JPanel timerPanel = createScorePanel("TIME", "00:00");

        scoreLabel = (JLabel) scorePanel.getComponent(1);
        highScoreLabel = (JLabel) highScorePanel.getComponent(1);
        timerLabel = (JLabel) timerPanel.getComponent(1);

        topPanel.add(scorePanel);
        topPanel.add(highScorePanel);
        topPanel.add(timerPanel);

        // 游戏网格面板
        gameGridPanel = new JPanel(new GridLayout(4, 4, 10, 10));
        gameGridPanel.setBackground(BG_COLOR);
        gameGridPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));

        tileLabels = new JLabel[4][4];
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                JLabel label = new JLabel("", SwingConstants.CENTER);
                label.setOpaque(true);
                label.setBackground(EMPTY_TILE_COLOR);
                label.setFont(new Font("Arial", Font.BOLD, 32));
                label.setPreferredSize(new Dimension(100, 100));
                gameGridPanel.add(label);
                tileLabels[i][j] = label;
            }
        }

        // 底部按钮面板
        JPanel buttonPanel = new JPanel(new GridLayout(1, 4, 10, 10));
        buttonPanel.setOpaque(false);

        undoButton = new JButton("撤销");
        undoButton.setEnabled(false);
        undoButton.addActionListener(e -> undoMove());

        JButton newGameButton = new JButton("新游戏");
        newGameButton.addActionListener(e -> showGameModeDialog());

        JButton continueButton = new JButton("继续游戏");
        continueButton.addActionListener(e -> continueGame());

        JButton rankingButton = new JButton("排行榜");
        rankingButton.addActionListener(e -> showRanking(userManager.getAccount()));

        buttonPanel.add(undoButton);
        buttonPanel.add(newGameButton);
        buttonPanel.add(continueButton);
        buttonPanel.add(rankingButton);

        // 添加组件到主面板
        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(gameGridPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        // 添加键盘监听
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                handleKeyPress(e.getKeyCode());
            }
        });

        setFocusable(true);
        setContentPane(mainPanel);
    }

    /**
    * @Author Ahtac
    * @Description 创建分数容器
    * @Date 06:41
    * @Param [title, value]
    * @return javax.swing.JPanel
    **/
    private JPanel createScorePanel(String title, String value) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);

        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setForeground(Color.WHITE);

        JLabel valueLabel = new JLabel(value, SwingConstants.CENTER);
        valueLabel.setFont(new Font("Arial", Font.BOLD, 24));
        valueLabel.setForeground(Color.WHITE);
        valueLabel.setOpaque(true);
        valueLabel.setBackground(new Color(0x8F7A66));
        valueLabel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(valueLabel, BorderLayout.CENTER);

        return panel;
    }

    /**
    * @Author Ahtac
    * @Description 显示登陆注册对话框
    * @Date 06:21
    * @Param []
    * @return void
    **/
    private void showAuthDialog() {
        JPanel authPanel = new JPanel(new GridLayout(3, 2, 10, 10));

        JTextField accountField = new JTextField();
        JPasswordField passwordField = new JPasswordField();

        authPanel.add(new JLabel("账号:"));
        authPanel.add(accountField);
        authPanel.add(new JLabel("密码:"));
        authPanel.add(passwordField);

        JButton loginButton = new JButton("登录");
        JButton registerButton = new JButton("注册");

        authPanel.add(loginButton);
        authPanel.add(registerButton);

        JDialog authDialog = new JDialog(this, "登录/注册", true);
        authDialog.setSize(300, 200);
        authDialog.setLocationRelativeTo(this);
        authDialog.setContentPane(authPanel);
        //登陆按钮点击操作
        loginButton.addActionListener(e -> {
            String account = accountField.getText();
            String password = new String(passwordField.getPassword());

            if (dataManager.loginVerification(account, password)) {
                userManager.setAccount(account);
                userManager.setPassword(password);
                currentUserId = dataManager.getUserIdbyAccount(account);
                updateHighScore();
                authDialog.dispose();
                JOptionPane.showMessageDialog(authDialog, "欢迎进入2048小游戏", "登录成功", JOptionPane.INFORMATION_MESSAGE);
                showMainMenu();

            } else {
                JOptionPane.showMessageDialog(authDialog, "账号或密码错误", "登录失败", JOptionPane.ERROR_MESSAGE);
            }
        });
        //注册按钮点击操作
        registerButton.addActionListener(e -> {
            String account = accountField.getText();
            String password = new String(passwordField.getPassword());

            if (dataManager.registerVerification(account)) {
                dataManager.storeInformation(account, password);
                userManager.setAccount(account);
                userManager.setPassword(password);
                currentUserId = dataManager.getUserIdbyAccount(account);
                dataManager.initRankingTable(account);
                updateHighScore();
                authDialog.dispose();
                JOptionPane.showMessageDialog(authDialog, "欢迎进入2048小游戏", "注册成功", JOptionPane.INFORMATION_MESSAGE);
                showMainMenu();
            } else {
                JOptionPane.showMessageDialog(authDialog, "账号已存在", "注册失败", JOptionPane.ERROR_MESSAGE);
            }
        });

        authDialog.setVisible(true);
    }

    /**
    * @Author Ahtac
    * @Description 显示游戏主菜单
    * @Date 06:22
    * @Param []
    * @return void
    **/
    private void showMainMenu() {
        JPanel menuPanel = new JPanel(new GridLayout(4, 1, 10, 10));

        JButton newGameButton = new JButton("开始新游戏");
        newGameButton.addActionListener(e -> showGameModeDialog());

        JButton continueButton = new JButton("继续游戏");
        continueButton.addActionListener(e -> continueGame());

        JButton rankingButton = new JButton("查看排行榜");
        rankingButton.addActionListener(e -> showRanking(userManager.getAccount()));

        JButton introButton = new JButton("游戏介绍");
        introButton.addActionListener(e -> showGameIntroduction());

        menuPanel.add(newGameButton);
        menuPanel.add(continueButton);
        menuPanel.add(rankingButton);
        menuPanel.add(introButton);

        getContentPane().removeAll();
        getContentPane().add(menuPanel, BorderLayout.CENTER);
        revalidate();
        repaint();
    }

    /**
    * @Author Ahtac
    * @Description 显示选择模式对话框
    * @Date 06:22
    * @Param []
    * @return void
    **/
    private void showGameModeDialog() {
        Object[] options = {"普通模式", "计时模式"};
        int choice = JOptionPane.showOptionDialog(this, "请选择游戏模式", "新游戏",
                JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE,
                null, options, options[0]);

        if (choice == 0) {
            startNewGame(false);
        } else if (choice == 1) {
            startNewGame(true);
        }
    }

    /**
    * @Author Ahtac
    * @Description 开始新游戏
    * @Date 06:22
    * @Param [timingMode]
    * @return void
    **/
    private void startNewGame(boolean timingMode) {
        isTimingMode = timingMode;
        dataManager.initGameRecord(userManager.getAccount(), currentUserId);
        gameManager.Initialize();

        currentRecordId = dataManager.getCurrectRecordId(userManager.getAccount());

        if (isTimingMode) {
            startTimer(180); // 3分钟
            dataManager.setTimingMode(currentUserId, currentRecordId);

        }

        updateGameGrid();
        updateScore();
        undoButton.setEnabled(true);

        getContentPane().removeAll();
        getContentPane().add(createGameUI(), BorderLayout.CENTER);
        revalidate();
        repaint();
        requestFocus();
    }

    /**
    * @Author Ahtac
    * @Description 继续游戏
    * @Date 06:23
    * @Param []
    * @return void
    **/
    private void continueGame() {
        ArrayList<ArrayList<String>> records = dataManager.getGameRecord(userManager.getAccount());
        if (records == null || records.isEmpty()) {
            JOptionPane.showMessageDialog(this, "没有可继续的游戏记录", "继续游戏", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        // 创建记录选择对话框
        String[] columnNames = {"记录ID", "分数", "游戏时间"};
        Object[][] data = new Object[records.size()][3];

        for (int i = 0; i < records.size(); i++) {
            ArrayList<String> record = records.get(i);
            data[i][0] = record.get(0); // 记录ID
            data[i][1] = record.get(1); // 分数
            data[i][2] = record.get(2); // 游戏时间
        }

        JTable table = new JTable(data, columnNames);
        JScrollPane scrollPane = new JScrollPane(table);

        int option = JOptionPane.showConfirmDialog(this, scrollPane, "选择要继续的游戏记录",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (option == JOptionPane.OK_OPTION) {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                currentRecordId = Integer.parseInt((String) data[selectedRow][0]);
                gameManager.getContinueGameGrid(dataManager, userManager, currentRecordId);
                updateGameGrid();
                updateScore();
                undoButton.setEnabled(true);

                if (isTimingMode) {
                    // 这里应该从数据库获取实际剩余时间
                    startTimer(120); // 示例值
                }

                getContentPane().removeAll();
                getContentPane().add(createGameUI(), BorderLayout.CENTER);
                revalidate();
                repaint();
                requestFocus();
            }
        }
    }

    private JPanel createGameUI() {
        JPanel gamePanel = new JPanel(new BorderLayout(10, 10));
        gamePanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        gamePanel.setBackground(BG_COLOR);

        // 顶部面板
        JPanel topPanel = new JPanel(new GridLayout(1, 3, 10, 10));
        topPanel.setOpaque(false);

        JPanel scorePanel = createScorePanel("SCORE", "0");
        JPanel highScorePanel = createScorePanel("BEST", "0");
        JPanel timerPanel = createScorePanel("TIME", "00:00");

        scoreLabel = (JLabel) scorePanel.getComponent(1);
        highScoreLabel = (JLabel) highScorePanel.getComponent(1);
        timerLabel = (JLabel) timerPanel.getComponent(1);

        topPanel.add(scorePanel);
        topPanel.add(highScorePanel);
        topPanel.add(timerPanel);

        // 游戏网格面板
        gameGridPanel = new JPanel(new GridLayout(4, 4, 10, 10));
        gameGridPanel.setBackground(BG_COLOR);
        gameGridPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));

        tileLabels = new JLabel[4][4];
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                JLabel label = new JLabel("", SwingConstants.CENTER);
                label.setOpaque(true);
                label.setBackground(EMPTY_TILE_COLOR);
                label.setFont(new Font("Arial", Font.BOLD, 32));
                label.setPreferredSize(new Dimension(100, 100));
                gameGridPanel.add(label);
                tileLabels[i][j] = label;
            }
        }

        // 更新网格
        updateGameGrid();

        // 底部按钮面板
        JPanel buttonPanel = new JPanel(new GridLayout(1, 4, 10, 10));
        buttonPanel.setOpaque(false);

        undoButton = new JButton("撤销");
        undoButton.setEnabled(true);
        undoButton.addActionListener(e -> undoMove());

        JButton menuButton = new JButton("主菜单");
        menuButton.addActionListener(e -> saveAndReturnToMenu());

        JButton saveButton = new JButton("保存");
        saveButton.addActionListener(e -> saveGame());

        JButton exitButton = new JButton("退出");
        exitButton.addActionListener(e -> exitGame());

        buttonPanel.add(undoButton);
        buttonPanel.add(menuButton);
        buttonPanel.add(saveButton);
        buttonPanel.add(exitButton);

        gamePanel.add(topPanel, BorderLayout.NORTH);
        gamePanel.add(gameGridPanel, BorderLayout.CENTER);
        gamePanel.add(buttonPanel, BorderLayout.SOUTH);

        return gamePanel;
    }

    /**
    * @Author Ahtac
    * @Description 更新游戏网格
    * @Date 06:52
    * @Param []
    * @return void
    **/
    private void updateGameGrid() {
        int[][] grid = gameManager.getGameGrid();
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                int value = grid[i][j];
                JLabel label = tileLabels[i][j];

                if (value == 0) {
                    label.setText("");
                    label.setBackground(EMPTY_TILE_COLOR);
                } else {
                    label.setText(String.valueOf(value));
                    int index = (int) (Math.log(value) / Math.log(2)) - 1;
                    if (index >= TILE_COLORS.length) {
                        index = TILE_COLORS.length - 1;
                    }
                    label.setBackground(TILE_COLORS[index]);
                    label.setForeground(TEXT_COLORS[index]);
                }
            }
        }
    }

    /**
    * @Author Ahtac
    * @Description 更新分数
    * @Date 06:52
    * @Param []
    * @return void
    **/
    private void updateScore() {
        int score = gameManager.getCurrectScore();
        scoreLabel.setText(String.valueOf(score));

        int highScore = gameManager.getMaxScore(userManager);
        highScoreLabel.setText(String.valueOf(highScore));
    }

    /**
    * @Author Ahtac
    * @Description 更新最高分数
    * @Date 06:53
    * @Param []
    * @return void
    **/
    private void updateHighScore() {
        int highScore = gameManager.getMaxScore(userManager);
        highScoreLabel.setText(String.valueOf(highScore));
    }

    private void handleKeyPress(int keyCode) {
        int userId = dataManager.getUserIdbyAccount(userManager.getAccount());

        switch (keyCode) {
            case KeyEvent.VK_UP :
                gameManager.controlDirection("w", userManager, currentRecordId, userId);
                break;
            case KeyEvent.VK_DOWN:
                gameManager.controlDirection("s", userManager, currentRecordId, userId);
                break;
            case KeyEvent.VK_LEFT:
                gameManager.controlDirection("a", userManager, currentRecordId, userId);
                break;
            case KeyEvent.VK_RIGHT:
                gameManager.controlDirection("d", userManager, currentRecordId, userId);
                break;
            default:
                return;
        }

        if (!gameManager.isFull()) {
            gameManager.createNumberAndPutGrid();
        }

        updateGameGrid();
        updateScore();

        if (gameManager.isUpdateMaxScore(userManager, currentRecordId)) {
            dataManager.updateMaxScore(userManager.getAccount(), gameManager.getCurrectScore());
            updateHighScore();
        }


        if (gameManager.isGameOver()) {
            gameOver();
        }
    }

    private void undoMove() {
        gameManager.undo(currentUserId, currentRecordId);
        updateGameGrid();
        updateScore();

        requestFocusInWindow();
    }

    private void startTimer(int seconds) {
        remainingSeconds = seconds;

        if (gameTimer != null && gameTimer.isRunning()) {
            gameTimer.stop();
        }

        gameTimer = new Timer(1000, e -> {
            remainingSeconds--;
            if (remainingSeconds <= 0) {
                gameTimer.stop();
                gameOver();
            }
            updateTimerLabel();
        });

        gameTimer.start();
        updateTimerLabel();
    }

    private void updateTimerLabel() {
        int minutes = remainingSeconds / 60;
        int seconds = remainingSeconds % 60;
        timerLabel.setText(String.format("%02d:%02d", minutes, seconds));
    }

    private void gameOver() {
        if (gameTimer != null && gameTimer.isRunning()) {
            gameTimer.stop();
        }

        int score = gameManager.getCurrectScore();
        JOptionPane.showMessageDialog(this, "游戏结束！\n最终得分: " + score, "游戏结束", JOptionPane.INFORMATION_MESSAGE);

        // 标记游戏结束
        dataManager.setIsover(userManager.getAccount(), currentRecordId);

        // 返回主菜单
        showMainMenu();
    }

    private void saveGame() {
        gameManager.saveCurrentGameGrid(dataManager, userManager, currentRecordId);
        dataManager.setScore(userManager.getAccount(),
                gameManager.getCurrectScore());
        JOptionPane.showMessageDialog(this, "游戏已保存", "保存成功", JOptionPane.INFORMATION_MESSAGE);
    }

    private void saveAndReturnToMenu() {
        saveGame();
        showMainMenu();
    }

    private void exitGame() {
        saveGame();
        DatabaseManager.closeConnection();
        System.exit(0);
    }

    /**
    * @Author Ahtac
    * @Description 显排行榜对话框
    * @Date 06:31
    * @Param []
    * @return void
    **/
    private void showRanking(String account) {
        //dataManager.initRankingTable(account);
        HashMap<Integer, ArrayList<String>> ranking = dataManager.getRanking(5);

        String[] columnNames = {"名次", "用户ID", "账号", "最高分数", "时间"};
        Object[][] data = new Object[ranking.size()][5];

        for (int i = 1; i <= ranking.size(); i++) {
            ArrayList<String> rowData = ranking.get(i);
            data[i-1][0] = i;
            data[i-1][1] = rowData.get(0); // 用户ID
            data[i-1][2] = rowData.get(1); // 账号
            data[i-1][3] = rowData.get(2); // 最高分数
            data[i-1][4] = rowData.get(3); // 时间

        }

        JTable table = new JTable(data, columnNames);
        JScrollPane scrollPane = new JScrollPane(table);

        JOptionPane.showMessageDialog(this, scrollPane, "游戏排行榜", JOptionPane.PLAIN_MESSAGE);
    }

    private void showGameIntroduction() {
        String introText = "2048是一款由意大利开发者Gabriele Cirulli于2014年创建的数字益智游戏，玩家通过滑动合并相同数字方块、\n" +
                "目标为合成2048，其简单规则与策略性玩法衍生出40余种创新版本。\n\n" +
                "核心玩法与规则\n" +
                "2048游戏在4×4方格中进行，玩家通过上下左右滑动使相同数字方块碰撞合并（如2+2=4），\n" +
                "每次滑动后空白处随机生成数字2或4。\n\n" +
                "核心策略\n" +
                "将最大数字固定于角落、避免分散合并，并规划多步叠加路径";

        JTextArea textArea = new JTextArea(introText);
        textArea.setEditable(false);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setFont(new Font("Microsoft YaHei", Font.PLAIN, 14));

        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(500, 300));

        JOptionPane.showMessageDialog(this, scrollPane, "游戏介绍", JOptionPane.PLAIN_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }

            Game2048Swing game = new Game2048Swing();
            game.setVisible(true);
        });
    }
}
