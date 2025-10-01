import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.*;
import java.util.Objects;
public class SnakeGame extends JPanel implements ActionListener {
    private final int pointSize=20;
    private final int width=600;
    private final int height=600;
    private final int maxAmOfUnits=(width*height)/pointSize;
    private int[] x_pos = new int [maxAmOfUnits];
    private int[] y_pos = new int [maxAmOfUnits];

    private int amOfParts=3;
    private int kremowkaEaten=0;
    private int kremowka_x;
    private int kremowka_y;

    private String dir="right";

    int highscore;

    private Timer timer;
    private boolean isInGame=false;
    private boolean isinMenu=true;

    public SnakeGame() {
        addKeyListener(new MyKeyAdapter());
        setPreferredSize(new Dimension(width, height));
        setBackground(Color.black);
        setFocusable(true);
        try {
            BufferedReader reader= new BufferedReader(new FileReader("highscore.txt"));
            highscore= Integer.parseInt(reader.readLine());
        } catch (IOException e) {
            e.printStackTrace();
        }
        SnakeFrame.hscore.setText("Highscore: "+highscore);
    }

    private void gameStart(){
        SnakeFrame.score.setText("Score: "+kremowkaEaten);
        createKremowka();
        isInGame = true;
        timer = new Timer(75,this);
        timer.start();
    }

    private void createKremowka(){
        kremowka_x=(int)(Math.random()*(width/pointSize))*pointSize;
        kremowka_y=(int)(Math.random()*(height/pointSize))*pointSize;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    private void draw(Graphics g){
        if(isinMenu&&!isInGame) {
            g.setColor(Color.white);
            g.setFont(new Font("Serif", Font.ITALIC, 68));
            g.drawString("Press Enter to start!", (width - g.getFontMetrics().stringWidth("Press Enter to start!")) / 2, (height / 2));
        }
        if(isInGame&&!isinMenu) {
            g.drawImage(new ImageIcon("kremowka.png").getImage(),kremowka_x,kremowka_y,this);
            for (int i = 0; i < amOfParts; i++) {
                if (i == 0) {
                    g.setColor(Color.red);
                } else {
                    g.setColor(Color.blue);
                }
                g.fillOval(x_pos[i], y_pos[i], pointSize, pointSize);
            }
        }else
        if(!isinMenu)
            gameOver(g);
    }

    private void move(){
        for (int i = amOfParts; i > 0 ; i--) {
            x_pos[i]=x_pos[i-1];
            y_pos[i]=y_pos[i-1];
        }

        switch (dir) {
            case "up" -> y_pos[0] = y_pos[0] - pointSize;
            case "down" -> y_pos[0] = y_pos[0] + pointSize;
            case "left" -> x_pos[0] = x_pos[0] - pointSize;
            case "right" -> x_pos[0] = x_pos[0] + pointSize;
        }
    }
    //funkcja sprawdza czy snake zjadl kremowke
    private void foundKremowka(){
        if(x_pos[0] == kremowka_x && y_pos[0] == kremowka_y){
            amOfParts++;
            kremowkaEaten++;
            createKremowka();
            SnakeFrame.score.setText("Score: "+kremowkaEaten);
        }
    }

    private void collisons(){
        for (int i = amOfParts-1; i > 0; i--) {
            if ((x_pos[0] == x_pos[i]) && (y_pos[0] == y_pos[i])) {
                isInGame = false;
                break;
            }
        }
        if(x_pos[0] < 0 || x_pos[0] >= width)
            isInGame=false;
        if(y_pos[0] < 0 || y_pos[0] >= height)
            isInGame=false;
        if(!isInGame)
            timer.stop();
    }

    private void gameOver(Graphics g){
        if(kremowkaEaten>highscore){
            g.setColor(Color.yellow);
            g.setFont(new Font("Serif",Font.BOLD,60));
            g.drawString("NEW HIGHSCORE!",(width-g.getFontMetrics().stringWidth("NEW HIGHSCORE!"))/2,(g.getFont().getSize()));
        }

        g.setColor(Color.red);
        g.setFont(new Font("Serif",Font.ITALIC,68));
        g.drawString("You Lost!",(width-g.getFontMetrics().stringWidth("You Lost!"))/2,(height/2));

        g.setColor(Color.blue);
        g.setFont(new Font("Serif",Font.ITALIC,50));
        g.drawString("Press Spacebar to restart!",(width-g.getFontMetrics().stringWidth("Press Spacebar to restart!"))/2,(height-g.getFont().getSize()));

        try {
            BufferedWriter writer= new BufferedWriter(new FileWriter("highscore.txt"));
            if(kremowkaEaten>highscore) {
                highscore=kremowkaEaten;
                writer.append(Integer.toString(kremowkaEaten));
                SnakeFrame.hscore.setText("Highscore: "+kremowkaEaten);
            }else {
                writer.append(Integer.toString(highscore));
            }
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        amOfParts=3;
        x_pos = new int [maxAmOfUnits];
        y_pos = new int [maxAmOfUnits];
        dir="right";
        kremowkaEaten=0;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(isInGame){
            move();
            foundKremowka();
            collisons();
        }
        repaint();
    }

    public class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent keyEvent){
            switch (keyEvent.getKeyCode()){
                case KeyEvent.VK_LEFT:
                    if(!Objects.equals(dir, "right"))
                        dir="left";
                    break;
                case KeyEvent.VK_RIGHT:
                    if(!Objects.equals(dir, "left"))
                        dir="right";
                    break;
                case KeyEvent.VK_UP:
                    if(!Objects.equals(dir, "down"))
                        dir="up";
                    break;
                case KeyEvent.VK_DOWN:
                    if(!Objects.equals(dir, "up"))
                        dir="down";
                    break;
                case KeyEvent.VK_ENTER:
                    if(!isInGame&&isinMenu){
                        isinMenu=false;
                        gameStart();
                    }
                    break;
                case KeyEvent.VK_SPACE:
                    if(!isInGame&&!isinMenu) {
                        gameStart();
                    }
                    break;
            }
        }
    }
}
