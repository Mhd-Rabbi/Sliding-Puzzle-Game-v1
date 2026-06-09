import javax.swing.*;
import java.awt.*;

public class GameFrame extends JFrame {

    PuzzleBoard board;
    User user;
    JButton[][] btn;

    int seconds = 0;
    int moves = 0;
    int maxMoves;
    int mode;

    javax.swing.Timer gameTimer;
    JLabel timerLabel;
    JLabel coinLabel;
    JLabel moveLabel;

    static final Color[] TILE_COLORS = {
        new Color(18, 18, 30),
        new Color(99, 102, 241),
        new Color(139, 92, 246),
        new Color(244, 63, 94),
        new Color(239, 68, 68),
        new Color(249, 115, 22),
        new Color(234, 179, 8),
        new Color(34, 197, 94),
        new Color(20, 184, 166),
        new Color(6, 182, 212),
        new Color(59, 130, 246),
        new Color(168, 85, 247),
        new Color(244, 63, 94),
        new Color(251, 146, 60),
        new Color(163, 230, 53),
        new Color(45, 212, 191),
        new Color(129, 140, 248),
        new Color(192, 132, 252),
        new Color(251, 113, 133),
        new Color(253, 186, 116),
        new Color(134, 239, 172),
        new Color(103, 232, 249),
        new Color(165, 180, 252),
        new Color(216, 180, 254),
        new Color(253, 164, 175),
    };

    public GameFrame(User u, int m) {

        user = u;
        mode = m;
        board = new PuzzleBoard(mode);

        maxMoves = mode == 1 ? 50 : mode == 2 ? 100 : 150;

        setTitle("Sliding Puzzle");
        setSize(420, 580);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(LoginFrame.BG);
        setLayout(new BorderLayout(0, 0));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(25, 25, 40));
        topPanel.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        topPanel.setPreferredSize(new Dimension(0, 45));

        JButton back = LoginFrame.makeButton("Back",
            new Color(25, 25, 40), LoginFrame.SUBTEXT,
            new Font("Segoe UI", Font.BOLD, 13));
        back.addActionListener(e -> {
            gameTimer.stop();
            new MenuFrame(user);
            dispose();
        });

        String modeText = mode == 1 ? "Easy 3x3"
                        : mode == 2 ? "Medium 4x4"
                        :             "Hard 5x5";

        JLabel modeLabel = new JLabel(modeText, JLabel.CENTER);
        modeLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        modeLabel.setForeground(LoginFrame.TEXT);

        coinLabel = new JLabel("Coins: " + user.coins);
        coinLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        coinLabel.setForeground(new Color(234, 179, 8));

        topPanel.add(back, BorderLayout.WEST);
        topPanel.add(modeLabel, BorderLayout.CENTER);
        topPanel.add(coinLabel, BorderLayout.EAST);


        JPanel infoPanel = new JPanel(new GridLayout(1, 2));
        infoPanel.setBackground(new Color(20, 20, 35));
        infoPanel.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
        infoPanel.setPreferredSize(new Dimension(0, 38));

        timerLabel = new JLabel("Time: 00:00", JLabel.CENTER);
        timerLabel.setFont(new Font("Segoe UI", Font.BOLD, 15));
        timerLabel.setForeground(new Color(99, 102, 241));

        moveLabel = new JLabel("Moves: " + moves + "/" + maxMoves, JLabel.CENTER);
        moveLabel.setFont(new Font("Segoe UI", Font.BOLD, 15));
        moveLabel.setForeground(new Color(34, 197, 94));

        infoPanel.add(timerLabel);
        infoPanel.add(moveLabel);

        JPanel bestPanel = new JPanel(new BorderLayout());
        bestPanel.setBackground(new Color(15, 15, 28));
        bestPanel.setBorder(BorderFactory.createEmptyBorder(3, 15, 3, 15));
        bestPanel.setPreferredSize(new Dimension(0, 28));

        int bestTime = getBestTime();
        String bestStr = bestTime == 0 ? "No record yet" : formatTime(bestTime);
        JLabel bestLabel = new JLabel("Best: " + bestStr, JLabel.CENTER);
        bestLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        bestLabel.setForeground(new Color(234, 179, 8));
        bestPanel.add(bestLabel, BorderLayout.CENTER);

        JPanel topStack = new JPanel();
        topStack.setLayout(new BoxLayout(topStack, BoxLayout.Y_AXIS));
        topStack.setBackground(LoginFrame.BG);
        topStack.add(topPanel);
        topStack.add(infoPanel);
        topStack.add(bestPanel);

        add(topStack, BorderLayout.NORTH);

        JPanel boardWrapper = new JPanel(new GridBagLayout());
        boardWrapper.setBackground(LoginFrame.BG);

        JPanel p = new JPanel(new GridLayout(board.size, board.size, 6, 6));
        p.setBackground(new Color(10, 10, 20));
        p.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        int tileSize = mode == 1 ? 90 : mode == 2 ? 72 : 58;
        int boardPx  = board.size * tileSize + (board.size - 1) * 6 + 16;
        p.setPreferredSize(new Dimension(boardPx, boardPx));

        btn = new JButton[board.size][board.size];
        Font tileFont = new Font("Segoe UI", Font.BOLD,
                mode == 1 ? 30 : mode == 2 ? 24 : 18);

        for (int i = 0; i < board.size; i++) {
            for (int j = 0; j < board.size; j++) {
                JButton b = new JButton();
                b.setFont(tileFont);
                b.setFocusPainted(false);
                b.setBorderPainted(false);
                b.setOpaque(true);
                b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                btn[i][j] = b;

                int x = i, y = j;
                b.addActionListener(e -> {
                    int prevEx = board.ex;
                    int prevEy = board.ey;
                    board.move(x, y);

                    if (board.ex != prevEx || board.ey != prevEy) {
                        moves++;
                        updateMoveLabel();
                        refresh();

                        if (board.win()) {
                            gameTimer.stop();
                            handleWin();
                            return;
                        }

                        if (moves >= maxMoves) {
                            gameTimer.stop();
                            handleGameOver();
                        }
                    }
                });
                p.add(b);
            }
        }

        boardWrapper.add(p);
        add(boardWrapper, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new GridLayout(1, 2, 8, 0));
        bottomPanel.setBackground(LoginFrame.BG);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(8, 15, 10, 15));
        bottomPanel.setPreferredSize(new Dimension(0, 50));

        Font btnF = new Font("Segoe UI", Font.BOLD, 13);

        JButton hintBtn = LoginFrame.makeButton(
            "Hint (-50 coins)", new Color(99, 102, 241), Color.WHITE, btnF);
        JButton buyBtn = LoginFrame.makeButton(
            "+20 Moves (-30 coins)", new Color(34, 197, 94), Color.WHITE, btnF);

        hintBtn.addActionListener(e -> useHint());
        buyBtn.addActionListener(e  -> buyMoves());

        bottomPanel.add(hintBtn);
        bottomPanel.add(buyBtn);
        add(bottomPanel, BorderLayout.SOUTH);

        gameTimer = new javax.swing.Timer(1000, e -> {
            seconds++;
            timerLabel.setText("Time: " + formatTime(seconds));
        });
        gameTimer.start();

        refresh();
        setVisible(true);
    }

    void useHint() {
        if (user.coins < 50) {
            JOptionPane.showMessageDialog(this,
                "Not enough coins! You need 50 coins for a hint.");
            return;
        }

        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};

        for (int d = 0; d < 4; d++) {
            int nx = board.ex + dx[d];
            int ny = board.ey + dy[d];
            if (nx >= 0 && nx < board.size && ny >= 0 && ny < board.size) {
                btn[nx][ny].setBorder(
                    BorderFactory.createLineBorder(Color.WHITE, 3));

                user.coins -= 50;
                coinLabel.setText("Coins: " + user.coins);
                SaveManager.save(user);

                JOptionPane.showMessageDialog(this,
                    "Move the highlighted tile!\n" +
                    "Remaining coins: " + user.coins);

                btn[nx][ny].setBorder(null);
                break;
            }
        }
    }

    void buyMoves() {
        if (user.coins < 30) {
            JOptionPane.showMessageDialog(this,
                "Not enough coins! You need 30 coins for +20 moves.");
            return;
        }
        user.coins -= 30;
        maxMoves += 20;
        coinLabel.setText("Coins: " + user.coins);
        updateMoveLabel();
        SaveManager.save(user);
        JOptionPane.showMessageDialog(this,
            "+20 Moves added!\n" +
            "Moves left: " + (maxMoves - moves) + "\n" +
            "Remaining coins: " + user.coins);
    }

    void handleGameOver() {
        int choice = JOptionPane.showOptionDialog(this,
            "GAME OVER! You ran out of moves!\n\n" +
            "Buy +20 moves for 30 coins?\n" +
            "Your coins: " + user.coins,
            "Game Over",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE,
            null,
            new String[]{"Buy Moves (30 coins)", "Quit"},
            "Buy Moves"
        );

        if (choice == 0) {
            if (user.coins >= 30) {
                buyMoves();
                gameTimer.start();
            } else {
                JOptionPane.showMessageDialog(this, "Not enough coins!");
                new MenuFrame(user);
                dispose();
            }
        } else {
            new MenuFrame(user);
            dispose();
        }
    }

    void handleWin() {
        user.coins += 50;

        int xpGain = mode == 1 ? 10 : mode == 2 ? 20 : 30;
        user.xp += xpGain;

        String levelUpMsg = "";
        while (user.xp >= 100 && user.level < 100) {
            user.xp -= 100;
            user.level++;

            int reward = getLevelReward(user.level);
            if (reward > 0) {
                user.coins += reward;
                levelUpMsg += "\nLEVEL UP! Level " + user.level +
                              " - Reward: +" + reward + " coins!";
            } else {
                levelUpMsg += "\nLEVEL UP! Level " + user.level + "!";
            }
        }

        String newRecordMsg = "";
        int prevBest = getBestTime();
        if (prevBest == 0 || seconds < prevBest) {
            setBestTime(seconds);
            newRecordMsg = "\nNew Best Time: " + formatTime(seconds) + "!";
        }

        SaveManager.save(user);

        JOptionPane.showMessageDialog(this,
            "YOU WIN!\n" +
            "Time: " + formatTime(seconds) + "\n" +
            "Moves used: " + moves + "/" + maxMoves + "\n" +
            "+50 Coins  |  Total: " + user.coins + "\n" +
            "+" + xpGain + " XP  |  Level: " + user.level +
            newRecordMsg + levelUpMsg
        );

        new MenuFrame(user);
        dispose();
    }

    int getLevelReward(int lv) {
        if (lv == 5)   return 100;
        if (lv == 10)  return 200;
        if (lv == 25)  return 500;
        if (lv == 50)  return 1000;
        if (lv == 100) return 2000;
        return 0;
    }

    void updateMoveLabel() {
        int left = maxMoves - moves;
        moveLabel.setForeground(
            left <= 10 ? new Color(239, 68, 68) :
            left <= 20 ? new Color(234, 179, 8) :
                         new Color(34, 197, 94)
        );
        moveLabel.setText("Moves: " + moves + "/" + maxMoves);
    }

    int getBestTime() {
        if (mode == 1) return user.bestTime3x3;
        if (mode == 2) return user.bestTime4x4;
        return user.bestTime5x5;
    }

    void setBestTime(int t) {
        if (mode == 1) user.bestTime3x3 = t;
        else if (mode == 2) user.bestTime4x4 = t;
        else user.bestTime5x5 = t;
    }

    String formatTime(int sec) {
        int mn = sec / 60;
        int s  = sec % 60;
        return String.format("%02d:%02d", mn, s);
    }

    void refresh() {
        for (int i = 0; i < board.size; i++) {
            for (int j = 0; j < board.size; j++) {
                int v = board.board[i][j];
                JButton b = btn[i][j];
                if (v == 0) {
                    b.setText("");
                    b.setBackground(new Color(10, 10, 20));
                } else {
                    b.setText(String.valueOf(v));
                    b.setForeground(Color.WHITE);
                    b.setBackground(TILE_COLORS[v % TILE_COLORS.length]);
                }
            }
        }
    }
}