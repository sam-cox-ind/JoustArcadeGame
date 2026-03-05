package mainApp;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;

public class Scoreboard extends Object{
	public int score;
	private int lives = 3;
	private int level = 1;
	final Color baseColor = new Color(102, 51, 0);
	final Color backGroundScoreColor = new Color(50, 31, 0);
	
	public Scoreboard() {
		score = 0;
		xPos = 150;
		yPos = 383;
		width = 200;
		height = 115;
	}
	
	public int getScore() {
		return score;
	}
	
	public void setScore(int num) {
		score = num;
	}
	
	protected void printScore() {
		System.out.println("You have " + score + " points!");
	}
	
	protected void addScore(int num) {
		score += num;
	}
	
	protected void updateLives(int num) {
		lives = num;
	}
	
	protected void updateLevelNum(int num) {
		level = num;
	}
	
	protected void upLevelNum() {
		level++;
	}
	
	protected void downLevelNum() {
		level--;
	}
	
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2 = (Graphics2D)g;
		g2.setColor(backGroundScoreColor);
		g2.fillRect(xPos, yPos, width, height);
		
		g2.setColor(Color.BLACK);
		g2.fillRect(xPos + 15, yPos + 15, 70, 20);
		g2.fillRect(xPos + 115, yPos + 15, 70, 20);
		g2.fillRect(xPos + 15, yPos + 50, 170, 20);
		
		g2.setColor(Color.WHITE);
		g2.drawString("Score: " + score, xPos + 25, yPos + 30);
		g2.drawString("Lives: " + lives, xPos + 127, yPos + 30);
		// need to fix
		if (lives > 0) {
			g2.drawString("Level: " + level, xPos + 80, yPos + 65);
		}
		else {
			g2.drawString("Game Over! Press r to restart" , xPos + 21, yPos + 65);
		}
		
		
	}
	
}
