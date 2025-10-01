import java.awt.*;

public class Main {
    public static void main(String[] args) {
        EventQueue.invokeLater(()->{
            SnakeFrame snakeFrame= new SnakeFrame();
            snakeFrame.setVisible(true);
        });
    }
}
