package projectPack;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JPanel;

import Entities.CollisionChecker;
import Entities.Player;
import Tile.Tilemanager;

public class GamePanel extends JPanel implements Runnable {

    // ===== TILE & SCALE =====
    public final int originaltileSize = 16;
    final int scale = 3;
    final int PlayerScale = 7;

    public final int tileSize = originaltileSize * scale;     // 80
    public final int PlayerSize = originaltileSize * PlayerScale; // 128

    // ===== SCREEN (VIEWPORT) =====
    public final int maxScreenCol = 16;
    public final int maxScreenRow = 9;
    public final int screenWidth = tileSize * maxScreenCol;
    public final int screenHeight = tileSize * maxScreenRow;

    // ===== WORLD =====
    public final int MaxWorldCol = 30;
    public final int MaxWorldRow = 30;
    public final int WorldWidth = tileSize * MaxWorldCol;
    public final int WorldHeight = tileSize * MaxWorldRow;

    final int FPS = 60;

    Thread gameThread;
    KeyHandler KeyH = new KeyHandler();
     public CollisionChecker cChecker = new CollisionChecker(this);
    public Player player = new Player(this, KeyH);
    public Tilemanager tileM = new Tilemanager(this);

    public GamePanel() {
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setDoubleBuffered(true);
        this.addKeyListener(KeyH);
        this.setFocusable(true);
    }

    public void StartGameThread() {
        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run() {
        double drawInterval = 1000000000.0 / FPS;
        double delta = 0;
        long lastTime = System.nanoTime();

        while (true) {
            long currentTime = System.nanoTime();
            delta += (currentTime - lastTime) / drawInterval;
            lastTime = currentTime;

            if (delta >= 1) {
                update();
                repaint();
                delta--;
            }
        }
    }

    public void update() {
        player.update();
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        tileM.drawLayer(g2, tileM.groundLayer);
        tileM.drawLayer(g2, tileM.objectLayer);
        tileM.drawLayer(g2, tileM.overlayLayer);
        player.draw(g2);

        g2.dispose();
    }
}
