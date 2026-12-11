
import java.awt.*;
import java.awt.event.*;
import java.util.Random;
import javax.swing.*;

public class TicTacToe extends JFrame implements ActionListener {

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

    JLabel xScoreLabel = new JLabel();
    JLabel oScoreLabel = new JLabel();
    JLabel drawScoreLabel = new JLabel();

    int xScore = 0;
    int oScore = 0;
    int drawScore = 0;

    boolean player1;
    boolean gameOver = false;
    int moves = 0;

    Logic logic = new Logic();

    public TicTacToe() {

        this.setTitle("Tic-Tac-Toe");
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
            xScoreLabel, drawScoreLabel, oScoreLabel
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

        if (player1)
            text.setText("X Turn");

        else
            text.setText("O Turn");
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

        if (gameOver)
            return;

        // Handle player moves
        for (int i = 0; i < 9; i++) {

            if (e.getSource() == button[i]) {

                if (button[i].getText().equals("")) {

                    if (player1) {

                        button[i].setText("X");
                        button[i].setForeground(
                                new Color(255, 232, 160));
                    }

                    else {

                        button[i].setText("O");
                        button[i].setForeground(
                                new Color(150, 210, 155));
                    }

                    moves++;

                    check();

                    // Switch turns if the game is not over
                    if (!gameOver) {

                        player1 = !player1;

                        if (player1)
                            text.setText("X Turn");

                        else
                            text.setText("O Turn");
                    }
                }

                return;
            }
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

    // Player X wins
    public void Xwins(int a, int b, int c) {

        gameOver = true;

        xScore++;
        updateScoreboard();

        text.setText("X Wins!");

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

    // Player O wins
    public void Owins(int a, int b, int c) {

        gameOver = true;

        oScore++;
        updateScoreboard();

        text.setText("O Wins!");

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

        xScoreLabel.setText("Player X: " + xScore);
        drawScoreLabel.setText("Draws: " + drawScore);
        oScoreLabel.setText("Player O: " + oScore);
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
