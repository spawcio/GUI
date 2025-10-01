import javax.swing.*;
import java.awt.*;

public class SnakeFrame extends JFrame {

    public static JLabel score = new JLabel("Score: ",SwingConstants.CENTER);
    public static JLabel hscore = new JLabel("Highscore: ",SwingConstants.CENTER);
    SnakeGame snakeGame = new SnakeGame();

    public SnakeFrame(){
        setTitle("Snake");
        add(snakeGame);
        add(score, BorderLayout.NORTH);
        add(hscore, BorderLayout.SOUTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        pack();
        setLocationRelativeTo(null);
    }
}
