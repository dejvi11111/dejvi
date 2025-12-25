package Entities;

import java.awt.Rectangle;
import java.awt.image.BufferedImage;

public class Entity {
	
	public int worldX,worldY;
	public int speed;
	
	public Rectangle solidArea;
	public boolean collisionOn;
	int direction= 0;
	
	public BufferedImage walking[];
	

}
