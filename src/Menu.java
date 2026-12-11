
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Menu extends JFrame implements ActionListener {

    JLabel title = new JLabel("Tic-Tac-Toe");

    JButton humanButton = new JButton("Human vs. Human");
    JButton aiButton = new JButton("Human vs. AI");
    JButton exitButton = new JButton("Exit");

    JPanel titlePanel = new JPanel();
    JPanel buttonPanel = new JPanel();

    public Menu() {

        this.setTitle("Tic-Tac-Toe");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(800, 800);
        this.setResizable(false);
        this.setLayout(new BorderLayout());
        this.setLocationRelativeTo(null);

        // Window icon
        ImageIcon icon = new ImageIcon(
                getClass().getResource("/flower.png"));
        this.setIconImage(icon.getImage());

        // Title design
        title.setFont(new Font("Kristen ITC", Font.BOLD, 70));
        title.setForeground(Color.PINK);
        title.setHorizontalAlignment(JLabel.CENTER);

        // Title panel
        titlePanel.setLayout(new BorderLayout());
        titlePanel.setBackground(new Color(245, 235, 210));
        titlePanel.setPreferredSize(new Dimension(800, 150));
        titlePanel.add(title);

        // Button panel
        buttonPanel.setLayout(new GridLayout(3, 1, 15, 15));
        buttonPanel.setBackground(new Color(245, 235, 210));
        buttonPanel.setBorder(
                BorderFactory.createEmptyBorder(30, 80, 30, 80));

        // Button design
        JButton[] buttons = {
            humanButton, aiButton, exitButton
        };

        for (JButton button : buttons) {

            button.setFont(new Font("Kristen ITC", Font.BOLD, 40));
            button.setBackground(new Color(255, 253, 208));
            button.setForeground(Color.PINK);
            button.setFocusable(false);
            button.addActionListener(this);

            buttonPanel.add(button);
        }

        // Add panels
        this.add(titlePanel, BorderLayout.NORTH);
        this.add(buttonPanel, BorderLayout.CENTER);

        this.setVisible(true);
    }

    // Handles menu navigation
    @Override
    public void actionPerformed(ActionEvent e) {

        // Human vs. Human
        if (e.getSource() == humanButton) {
            this.dispose();
            new TicTacToe();
        }

        // Human vs. AI
        else if (e.getSource() == aiButton) {
            this.dispose();
            new DifficultyMenu();
        }

        // Exit the application
        else if (e.getSource() == exitButton) {
            System.exit(0);
        }
    }
}
