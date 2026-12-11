
import java.awt.*;
import java.awt.event.*;
import java.util.Random;
import javax.swing.*;

public class AIvsHuman extends JFrame implements ActionListener {

    Random random = new Random();

    JLabel text = new JLabel();
    JPanel textPanel = new JPanel();

    JButton[] button = new JButton[9];
    JPanel buttonPanel = new JPanel();

    JButton replayButton = new JButton("Play Again");
    JButton menuButton = new JButton("Main Menu");
    JPanel replayPanel = new JPanel();

    // Scoreboard
    JPanel scorePanel = new JPanel();
    JLabel humanScoreLabel = new JLabel();
    JLabel aiScoreLabel = new JLabel();
    JLabel drawScoreLabel = new JLabel();

    int humanScore = 0;
    int aiScore = 0;
    int drawScore = 0;

    boolean player1;
    boolean gameOver = false;
    int moves = 0;

    Logic logic = new Logic();
    AI ai = new AI();

    String difficulty;

    public AIvsHuman(String difficulty) {

        this.difficulty = difficulty;

        this.setTitle("Tic-Tac-Toe - " + difficulty);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(800, 800);
        this.setResizable(false);
        this.setLayout(new BorderLayout());
        this.setLocationRelativeTo(null);
        this.getContentPane().setBackground(Color.GRAY);

        // Window icon
        ImageIcon icon = new ImageIcon(
                getClass().getResource("/flower.png"));
        this.setIconImage(icon.getImage());

        // Turn and result text
        text.setFont(new Font("Kristen ITC", Font.BOLD, 70));
        text.setBackground(new Color(245, 235, 210));
        text.setForeground(Color.PINK);
        text.setHorizontalAlignment(JLabel.CENTER);
        text.setOpaque(true);

        // Scoreboard panel
        scorePanel.setLayout(new GridLayout(1, 3));
        scorePanel.setBackground(new Color(245, 235, 210));
        scorePanel.setPreferredSize(new Dimension(800, 50));

        JLabel[] scoreLabels = {
            humanScoreLabel, drawScoreLabel, aiScoreLabel
        };

        for (JLabel label : scoreLabels) {

            label.setFont(new Font("Kristen ITC", Font.BOLD, 22));
            label.setForeground(new Color(190, 130, 150));
            label.setHorizontalAlignment(JLabel.CENTER);

            scorePanel.add(label);
        }

        updateScoreboard();

        // Top panel
        textPanel.setLayout(new BorderLayout());
        textPanel.setPreferredSize(new Dimension(800, 150));

        textPanel.add(text, BorderLayout.CENTER);
        textPanel.add(scorePanel, BorderLayout.SOUTH);

        // Game board
        buttonPanel.setLayout(new GridLayout(3, 3));

        for (int i = 0; i < 9; i++) {

            button[i] = new JButton();
            button[i].setFont(new Font("Kristen ITC", Font.PLAIN, 100));
            button[i].setBackground(new Color(255, 253, 208));
            button[i].setFocusable(false);
            button[i].addActionListener(this);

            buttonPanel.add(button[i]);
        }

        // Replay and Main Menu buttons
        JButton[] navigationButtons = {
            replayButton, menuButton
        };

        for (JButton btn : navigationButtons) {

            btn.setFont(new Font("Kristen ITC", Font.BOLD, 30));
            btn.setBackground(new Color(255, 253, 208));
            btn.setForeground(Color.PINK);
            btn.setFocusable(false);
            btn.addActionListener(this);
        }

        replayPanel.setLayout(new GridLayout(1, 2, 10, 0));
        replayPanel.setBackground(new Color(245, 235, 210));
        replayPanel.setPreferredSize(new Dimension(800, 80));

        replayPanel.add(replayButton);
        replayPanel.add(menuButton);

        // Add panels
        this.add(textPanel, BorderLayout.NORTH);
        this.add(buttonPanel, BorderLayout.CENTER);
        this.add(replayPanel, BorderLayout.SOUTH);

        replayPanel.setVisible(false);

        this.setVisible(true);

        firstTurn();
    }

    // Randomly selects the starting player
    public void firstTurn() {

        player1 = random.nextBoolean();

        if (player1) {
            text.setText("Your Turn (X)");
        }

        else {
            text.setText("AI's Turn (O)");
            aiTurn();
        }
    }

    // Handles button clicks
    @Override
    public void actionPerformed(ActionEvent e) {

        // Replay the game
        if (e.getSource() == replayButton) {
            resetGame();
            return;
        }

        // Return to the main menu
        if (e.getSource() == menuButton) {
            this.dispose();
            new Menu();
            return;
        }

        if (gameOver || !player1)
            return;

        // Human's move
        for (int i = 0; i < 9; i++) {

            if (e.getSource() == button[i]) {

                if (button[i].getText().equals("")) {

                    button[i].setText("X");
                    button[i].setForeground(
                            new Color(255, 232, 160));

                    moves++;

                    check();

                    if (!gameOver) {

                        player1 = false;
                        text.setText("AI's Turn (O)");

                        aiTurn();
                    }
                }

                return;
            }
        }
    }

    // AI selects a move based on the chosen difficulty
    public void aiTurn() {

        if (gameOver)
            return;

        String[] board = getBoard();

        int bestMove = ai.selectMove(board, difficulty);

        if (bestMove != -1) {

            button[bestMove].setText("O");
            button[bestMove].setForeground(
                    new Color(150, 210, 155));

            moves++;

            player1 = true;
            text.setText("Your Turn (X)");

            check();
        }
    }

    // Returns the current board state
    public String[] getBoard() {

        String[] board = new String[9];

        for (int i = 0; i < 9; i++) {
            board[i] = button[i].getText();
        }

        return board;
    }

    // Checks for a winner or a draw
    public void check() {

        String[] board = getBoard();

        int[] winner = logic.winnerChecker(board);

        if (winner != null) {

            if (board[winner[0]].equals("X"))
                Xwins(winner[0], winner[1], winner[2]);

            else
                Owins(winner[0], winner[1], winner[2]);
        }

        else if (moves == 9) {
            draw();
        }
    }

    // Human wins
    public void Xwins(int a, int b, int c) {

        gameOver = true;

        humanScore++;
        updateScoreboard();

        text.setText("You Win!");

        button[a].setBackground(new Color(245, 220, 220));
        button[b].setBackground(new Color(245, 220, 220));
        button[c].setBackground(new Color(245, 220, 220));

        for (int i = 0; i < 9; i++) {
            button[i].setEnabled(false);
        }

        replayPanel.setVisible(true);

        this.revalidate();
        this.repaint();
    }

    // AI wins
    public void Owins(int a, int b, int c) {

        gameOver = true;

        aiScore++;
        updateScoreboard();

        text.setText("AI Wins!");

        button[a].setBackground(new Color(245, 220, 220));
        button[b].setBackground(new Color(245, 220, 220));
        button[c].setBackground(new Color(245, 220, 220));

        for (int i = 0; i < 9; i++) {
            button[i].setEnabled(false);
        }

        replayPanel.setVisible(true);

        this.revalidate();
        this.repaint();
    }

    // Draw
    public void draw() {

        gameOver = true;

        drawScore++;
        updateScoreboard();

        text.setText("Draw!");

        for (int i = 0; i < 9; i++) {
            button[i].setEnabled(false);
        }

        replayPanel.setVisible(true);

        this.revalidate();
        this.repaint();
    }

    // Updates the scoreboard
    public void updateScoreboard() {

        humanScoreLabel.setText("You (X): " + humanScore);
        drawScoreLabel.setText("Draws: " + drawScore);
        aiScoreLabel.setText("AI (O): " + aiScore);
    }

    // Resets the board without resetting the scores
    public void resetGame() {

        moves = 0;
        gameOver = false;

        for (int i = 0; i < 9; i++) {

            button[i].setText("");
            button[i].setEnabled(true);
            button[i].setBackground(new Color(255, 253, 208));
        }

        replayPanel.setVisible(false);

        this.revalidate();
        this.repaint();

        firstTurn();
    }
}
