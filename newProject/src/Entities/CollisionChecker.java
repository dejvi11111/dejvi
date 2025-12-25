package Entities;

import projectPack.GamePanel;

public class CollisionChecker {
	
	GamePanel panel;
	
	public CollisionChecker(GamePanel panel) {
		this.panel=panel;
		
	}
	
	public void checkTile(Entity entity) {
		
		int entityLeftWorldX = entity.worldX + entity.solidArea.x;
		int entityRightWorldX = entity.worldX + entity.solidArea.x + entity.solidArea.width;
		int entityTopWorldY = entity.worldY + entity.solidArea.y;
		int entityBottomWorldY = entity.worldY + entity.solidArea.y + entity.solidArea.height;
		
		int entityLeftCol = entityLeftWorldX/panel.tileSize;
		int entityRightCol = entityRightWorldX/panel.tileSize;
		int entityTopRow = entityTopWorldY/panel.tileSize;
		int entityBottomRow = entityBottomWorldY/panel.tileSize;
		
		int tileNum1, tileNum2;
		
        switch (entity.direction) {
        case 3: entityTopWorldY    -= entity.speed; break; // UP
        case 0: entityBottomWorldY += entity.speed; break; // DOWN
        case 1: entityLeftWorldX   -= entity.speed; break; // LEFT
        case 2: entityRightWorldX  += entity.speed; break; // RIGHT
    }

    int leftCol   = entityLeftWorldX / panel.tileSize;
    int rightCol  = entityRightWorldX / panel.tileSize;
    int topRow    = entityTopWorldY / panel.tileSize;
    int bottomRow = entityBottomWorldY / panel.tileSize;

    if (panel.tileM.isBlocked(topRow, leftCol) ||
        panel.tileM.isBlocked(topRow, rightCol) ||
        panel.tileM.isBlocked(bottomRow, leftCol) ||
        panel.tileM.isBlocked(bottomRow, rightCol)) {

        entity.collisionOn = true;
    }
}
}
