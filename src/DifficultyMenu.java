
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class DifficultyMenu extends JFrame implements ActionListener {

    JLabel title = new JLabel("Select Difficulty");

    JButton easyButton = new JButton("Easy");
    JButton mediumButton = new JButton("Medium");
    JButton hardButton = new JButton("Hard");
    JButton backButton = new JButton("Back");

    JPanel titlePanel = new JPanel();
    JPanel buttonPanel = new JPanel();

    public DifficultyMenu() {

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

        // Title
        title.setFont(new Font("Kristen ITC", Font.BOLD, 55));
        title.setForeground(Color.PINK);
        title.setHorizontalAlignment(JLabel.CENTER);

        titlePanel.setLayout(new BorderLayout());
        titlePanel.setBackground(new Color(245, 235, 210));
        titlePanel.setPreferredSize(new Dimension(800, 150));
        titlePanel.add(title);

        // Button panel
        buttonPanel.setLayout(new GridLayout(4, 1, 15, 15));
        buttonPanel.setBackground(new Color(245, 235, 210));
        buttonPanel.setBorder(
                BorderFactory.createEmptyBorder(30, 80, 30, 80));

        // Button design
        JButton[] buttons = {
            easyButton, mediumButton, hardButton, backButton
        };

        for (JButton button : buttons) {

            button.setFont(new Font("Kristen ITC", Font.BOLD, 40));
            button.setBackground(new Color(255, 253, 208));
            button.setForeground(Color.PINK);
            button.setFocusable(false);
            button.addActionListener(this);

            buttonPanel.add(button);
        }

        this.add(titlePanel, BorderLayout.NORTH);
        this.add(buttonPanel, BorderLayout.CENTER);

        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == easyButton) {
            this.dispose();
            new AIvsHuman("Easy");
        }

        else if (e.getSource() == mediumButton) {
            this.dispose();
            new AIvsHuman("Medium");
        }

        else if (e.getSource() == hardButton) {
            this.dispose();
            new AIvsHuman("Hard");
        }

        else if (e.getSource() == backButton) {
            this.dispose();
            new Menu();
        }
    }
}
