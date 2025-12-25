package Tile;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import javax.imageio.ImageIO;

import projectPack.GamePanel;

public class Tilemanager {

    GamePanel panel;
    public Tile[] tiles;

    public int[][] groundLayer;
    public int[][] objectLayer;
    public int[][] overlayLayer;

    private final int TILE_SIZE = 16;
    private final int MAX_TILES = 1755;

    public Tilemanager(GamePanel panel) {
        this.panel = panel;

        tiles = new Tile[MAX_TILES];
        for (int i = 0; i < MAX_TILES; i++) {
            tiles[i] = new Tile();
        }

        loadTileset();
        setupCollision();

        groundLayer  = new int[panel.MaxWorldRow][panel.MaxWorldCol];
        objectLayer  = new int[panel.MaxWorldRow][panel.MaxWorldCol];
        overlayLayer = new int[panel.MaxWorldRow][panel.MaxWorldCol];

        loadMap("/map/samplemap2._Tile Layer 1.csv", groundLayer);
        loadMap("/map/samplemap2._Tile Layer 2.csv", objectLayer);
        loadMap("/map/samplemap2._Tile Layer 3.csv", overlayLayer);
    }

  
    public void drawLayer(Graphics2D g2, int[][] layer) {

 
        int cameraX = panel.player.worldX - panel.player.screenX;
        int cameraY = panel.player.worldY - panel.player.screenY;


        cameraX = Math.max(0,
                Math.min(cameraX, panel.WorldWidth - panel.screenWidth));

        cameraY = Math.max(0,
                Math.min(cameraY, panel.WorldHeight - panel.screenHeight));

        for (int row = 0; row < layer.length; row++) {
            for (int col = 0; col < layer[row].length; col++) {

                int tileId = layer[row][col];
                if (tileId == -1) continue;
                if (tileId < 0 || tileId >= tiles.length) continue;
                if (tiles[tileId].image == null) continue;

                int worldX = col * panel.tileSize;
                int worldY = row * panel.tileSize;

                int screenX = worldX - cameraX;
                int screenY = worldY - cameraY;

                
                if (screenX + panel.tileSize < 0 ||
                    screenX > panel.screenWidth ||
                    screenY + panel.tileSize < 0 ||
                    screenY > panel.screenHeight) {
                    continue;
                }

                g2.drawImage(
                    tiles[tileId].image,
                    screenX,
                    screenY,
                    panel.tileSize,
                    panel.tileSize,
                    null
                );
            }
        }
    }


    private void loadTileset() {
        try {
            BufferedImage tileset = ImageIO.read(
                getClass().getResourceAsStream("/tiles/punyworld-overworld-tileset.png")
            );

            int cols = tileset.getWidth() / TILE_SIZE;
            int rows = tileset.getHeight() / TILE_SIZE;
            int id = 0;

            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) {
                    if (id >= MAX_TILES) return;

                    tiles[id].image = tileset.getSubimage(
                        c * TILE_SIZE,
                        r * TILE_SIZE,
                        TILE_SIZE,
                        TILE_SIZE
                    );
                    tiles[id].collision = false;
                    id++;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadMap(String path, int[][] map) {
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(getClass().getResourceAsStream(path)))) {

            String line;
            int row = 0;

            while ((line = br.readLine()) != null && row < map.length) {
                String[] values = line.split(",");
                for (int col = 0; col < values.length; col++) {
                    map[row][col] = Integer.parseInt(values[col].trim());
                }
                row++;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private void mark(int start, int end) {
        for (int i = start; i <= end && i < tiles.length; i++) {
            tiles[i].collision = true;
        }
    }


    private void setupCollision() {
    	tiles[107].collision = true;
        mark(108,112);
        mark(119,123);
        mark(135,139);
        mark(146,150);
        mark(162,166);
        mark(173,177);

        mark(189,206);
        mark(216,233);
        mark(243,260);

        mark(270,273);
        tiles[275].collision = true;
        mark(277,296);

        mark(297,323);

        mark(324,327);
        tiles[329].collision = true;
        mark(331,343);
        mark(346,349);

        mark(351,354);
        tiles[356].collision = true;
        mark(358,377);

        mark(378,404);
        mark(405,408);
        tiles[410].collision = true;
        mark(412,424);
        mark(427,429);

        mark(432,435);
        tiles[437].collision = true;
        mark(439,458);

        mark(459,484);

        mark(486,489);
        tiles[491].collision = true;
        mark(493,495);
        mark(498,500);
        mark(503,505);
        mark(508,510);

        mark(513,516);
        tiles[518].collision = true;
        mark(520,522);
        mark(525,527);
        mark(530,539);

        mark(540,549);
        mark(552,554);
        mark(557,566);

        mark(567,570);
        tiles[572].collision = true;
        mark(574,576);
        mark(579,581);
        mark(584,586);
        mark(589,591);

        mark(594,601);

        mark(621,624);
        mark(648,651);
        mark(675,678);
        
        mark(702,807);
        tiles[748].collision = false;
        tiles[804].collision = false;
        tiles[727].collision = false;
        tiles[728].collision = false;
        tiles[754].collision=false;
        tiles[755].collision=false;
        tiles[781].collision=false;
        tiles[782].collision=false;
        tiles[808].collision=false;
        tiles[809].collision=false;
        tiles[26].collision=false;
    }


    public boolean isBlocked(int row, int col) {
        if (row < 0 || col < 0 ||
            row >= objectLayer.length ||
            col >= objectLayer[0].length) {
            return true; // treat outside world as solid
        }

        int id = objectLayer[row][col];
        return id != -1 && tiles[id].collision;
    }
}
