package mainApp;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.util.ArrayList;

import javax.swing.JComponent;
import javax.swing.JFrame;


public class Hero extends Object {
	public int origX;
	public int origY;
	public boolean isDying = false;
	public boolean isRespawning = false;
	private boolean drawHero = true;
	private int dieCount = 0;
	int lives = 3;
	int respawnConstant = 0;
	
	public int getLives() {
		return lives;
	}

	public void setLives(int lives) {
		this.lives = lives;
	}

	public Hero() {
		super();
		width = 20;
		height = 20;
	}
	public Hero(int x, int y) {
		super();
		this.xPos = x;
		this.yPos = y;
		origX = x;
		origY = y;
		width = 20;
		height = 20;
		
	}
	
	protected void wrapXBounds() {
		if (super.xPos > 500) {
			super.xPos = -20;
		}
		if (super.xPos < -20) {
			super.xPos = 480;
		}
	}
	
	protected void checkYBounds() {
		if (yPos <= 0) {
			yPos = 1;
			yVel = 0;
		}
		if (yPos >= 400) {
			lives--;
			isDying = true;
		}
	}
	
	protected void dieSequence() {
		yPos += 4;
		if (yPos >= 500) {
			isDying = false;
			isRespawning = true;
			drawHero = true;
			return;
		}
		if (dieCount % 4 == 0) {
			drawHero = !drawHero;
		}
		dieCount++;
	}
	
	protected void respawnSequence() {
		if (respawnConstant == 0) {
			xPos = origX;
			yPos = origY + height - 3;
			xVel = 0;
			yVel = 0;
			height = 0;
		}
		yPos -= 1;
		height += 1;
		respawnConstant++;
		if (respawnConstant == 20) {
			isRespawning = false;
			respawnConstant = 0;
		}
	}
	
	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2 = (Graphics2D)g;
		if (drawHero) {
			g2.setColor(Color.GREEN);
			g2.fillRect(xPos, yPos, width, height);
		}
	}
}
