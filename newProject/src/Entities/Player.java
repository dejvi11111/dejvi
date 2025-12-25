package Entities;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import projectPack.GamePanel;
import projectPack.KeyHandler;

public class Player extends Entity {

    GamePanel panel;
    KeyHandler keyH;
    public int screenX;
    public int screenY;

    BufferedImage[][] sprites;
    int spriteCol = 0;
    int spriteCounter = 0;

    public Player(GamePanel panel, KeyHandler keyH) {
        this.panel = panel;
        this.keyH = keyH;
        
        screenX = panel.screenWidth/2 - (panel.tileSize/2);
        screenY = panel.screenHeight/2 - (panel.tileSize/2);
        
        solidArea = new Rectangle();
        solidArea.x =8;
        solidArea.y= 18;
        solidArea.width=36;
        solidArea.height =36;
        
        setDefValues();
        getPlayerImage();
    }

    public void setDefValues() {
        worldX = panel.tileSize * 15;
        worldY = panel.tileSize * 12;
        speed = 1;
    }

    public void getPlayerImage() {
        try {
            BufferedImage sheet = ImageIO.read(
                getClass().getResourceAsStream("/Player/Unarmed_Walk_with_shadow.png")
            );

            int rows = 4;
            int cols = 6;

            int frameWidth = sheet.getWidth() / cols;
            int frameHeight = sheet.getHeight() / rows;

            sprites = new BufferedImage[rows][cols];

            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) {
                    sprites[r][c] = sheet.getSubimage(
                        c * frameWidth,
                        r * frameHeight,
                        frameWidth,
                        frameHeight
                    );
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void update() {
        boolean moving = false;


            if (keyH.upPressed) {
                direction = 3;
                moving = true;
            }
            else if (keyH.downPressed) {
                direction = 0;
                moving = true;
            }
            else if (keyH.leftPressed) {
                direction = 1;
                moving = true;
            }
            else if (keyH.rightPressed) {
                direction = 2;
                moving = true;
            }

            collisionOn = false;

            if (moving) {
                panel.cChecker.checkTile(this);

                if (!collisionOn) {
                    switch (direction) {
                        case 3: worldY -= speed; break;
                        case 0: worldY += speed; break;
                        case 1: worldX -= speed; break;
                        case 2: worldX += speed; break;
                    }
                }

                spriteCounter++;
                if (spriteCounter > 8) {
                    spriteCol = (spriteCol + 1) % 4;
                    spriteCounter = 0;
                }
            } else {
                spriteCol = 0;
            }
    }

    public void draw(Graphics2D g2) {

        int cameraX = worldX - panel.player.screenX;
        int cameraY = worldY - panel.player.screenY;

        cameraX = Math.max(0,
                Math.min(cameraX, panel.WorldWidth - panel.screenWidth));
        cameraY = Math.max(0,
                Math.min(cameraY, panel.WorldHeight - panel.screenHeight));

        int drawX = worldX - cameraX;
        int drawY = worldY - cameraY;

        g2.drawImage(
            sprites[direction][spriteCol],
            drawX,
            drawY,
            panel.PlayerSize,
            panel.PlayerSize,
            null
        );
    }
    

}
