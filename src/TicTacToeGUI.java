import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class TicTacToeGUI extends JFrame implements ActionListener {
    private JButton[][] buttons = new JButton[3][3];
    private TicTacToe game;

    public TicTacToeGUI() {
        game = new TicTacToe();
        setTitle("Tic Tac Toe");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(3, 3));

        Font font = new Font("Arial", Font.BOLD, 48);
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j] = new JButton("");
                buttons[i][j].setFont(font);
                buttons[i][j].setFocusPainted(false);
                buttons[i][j].addActionListener(this);
                add(buttons[i][j]);
            }
        }

        setSize(400, 400);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton clicked = (JButton) e.getSource();
        int row = -1, col = -1;

        // Finds which button was clicked by the player and may increase by 1 or decrease and reset to 0
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (buttons[i][j] == clicked) {
                    row = i;
                    col = j;
                }
            }
        }

        // This makes the move for the player
        if (game.getBoard().makeMove(row, col, game.getCurrentPlayer().getSymbol())) {
            clicked.setText(String.valueOf(game.getCurrentPlayer().getSymbol()));
            if (game.getBoard().checkWin()) {
                JOptionPane.showMessageDialog(this,
                        game.getCurrentPlayer().getName() + " wins!");
                resetGame();
            } else if (game.getBoard().isFull()) {
                JOptionPane.showMessageDialog(this, "It's a tie!");
                resetGame();
            } else {
                game.switchPlayer();
            }
        }
    }

    private void resetGame() {
        game.resetGame();
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j].setText("");
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(TicTacToeGUI::new);
    }
}
