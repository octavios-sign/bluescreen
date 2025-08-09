package main;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JPanel;

import entity.Player;
import tile.tileManager;

public class GamePanel extends JPanel implements Runnable{

	final int originalTileSize = 16; //16x16 tamanho padrao
	public final int scale = 3; //16 por 16 so que vai exibir como  48 agora
	public final int tileSize = originalTileSize * scale; //48x48 tile
	public final int maxScreenCol = 16; //coluna
	public final int maxScreenRow = 12; // row=fila
	//escala final 3x4 16x12
	public final int screenWidth = tileSize * maxScreenCol; //768 pixels
	public final int screenHeight = tileSize * maxScreenRow; // 576 pixels
	
	//CONFIGUACOES DE MUNDO
	public final int maxWorldCol = 50; //ALTERE DE ACORDO COM O TAMANHO DO MAPA PLMDS
	public final int maxWorldRow = 50; //ISSO AQUI TBM (trabalhe para carregar direitinho pfv)
	public final int worldWidth = tileSize * maxWorldCol;
	public final int worldHeight = tileSize * maxWorldRow;
	
	
	//FPS
	int FPS = 60;
	
	tileManager tileM = new tileManager(this);
	
	KeyHandler keyH = new KeyHandler();
	
	Thread gameThread;
	
	public CollisionChecker cChecker = new CollisionChecker(this);
	
	public Player player = new Player(this,keyH);
	
	public GamePanel() {
		
		this.setPreferredSize (new Dimension(screenWidth,screenHeight));
		this.setBackground(Color.black);
		this.setDoubleBuffered(true);
		this.addKeyListener(keyH);
		this.setFocusable(true);
	}
	
	public void startGameThread() {
		
		gameThread = new Thread(this);
		gameThread.start();
	}
	
	@Override
	public void run() {
		
		double drawInterval = 1000000000/FPS; //0.016666 seg
		double nextDrawTime = System.nanoTime() + drawInterval;
		
		
		
		while(gameThread != null) {
			
			update();
			
			repaint();
			
			
			
			try {
				double remaningTime = nextDrawTime - System.nanoTime();
				remaningTime = remaningTime/1000000;
				
				if(remaningTime < 0) {
					remaningTime = 0;
				}
				
				Thread.sleep((long) remaningTime);
				
				nextDrawTime += drawInterval;
				
			} catch (InterruptedException e) {
				
				e.printStackTrace();
			}
		}
	}
	public void update() {
		player.update();
	}
	public void paintComponent(Graphics g) {
		
		super.paintComponent(g);
		
		Graphics2D g2 = (Graphics2D)g;
		
		tileM.draw(g2);
		
		player.draw(g2);
		
		g2.dispose();
		
	}
	
	

}
