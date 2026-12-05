import java.awt.*;
import java.awt.event.*;
import java.util.HashSet;
import  java.util.Random;
import javax.swing.*;

public class PacMan extends JPanel {
    private int rowCount = 21;
    private int columnCount = 19;
    private int tileSize = 32;
    private int boardWidth = rowCount * tileSize;
    private int boardHeight = columnCount * tileSize;

    private Image wallImage;
    private Image blueGhostImage;
    private Image orangeGhostImage;
    private Image pinkGhostImage;
    private Image redGhostImage;

    private Image packmanUpImage;
    private Image packmanDownImage;
    private Image packmanLeftImage;
    private Image packmanRightImage;


    PacMan() {
        setPreferredSize(new Dimension(boardWidth, boardHeight));
        setBackground(Color.black);

        wallImage = new ImageIcon(getClass().getResource("./wall.png")).getImage();
        blueGhostImage = new ImageIcon(getClass().getResource("./blueGhost.png")).getImage();
        redGhostImage = new ImageIcon(getClass().getResource("./redGhost.png")).getImage();
        pinkGhostImage = new ImageIcon(getClass().getResource("./pinkGhost.png")).getImage();
        orangeGhostImage = new ImageIcon(getClass().getResource("./orangeGhost.png")).getImage();

        packmanUpImage = new ImageIcon(getClass().getResource("./pacmanUp.png")).getImage();
        packmanDownImage = new ImageIcon(getClass().getResource("./pacmanDown.png")).getImage();
        packmanLeftImage = new ImageIcon(getClass().getResource("./pacmanLeft.png")).getImage();
        packmanRightImage = new ImageIcon(getClass().getResource("./pacmanRight.png")).getImage();


    }
}
