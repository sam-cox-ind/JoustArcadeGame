package mainApp;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.util.ArrayList;

public class Egg extends Object {
	public int timeUntilEnemy = 60; 
	private Color eggColor = new Color(250, 230, 100);
	
	public Egg(Enemy enemy) {
		yVel = 0;
		xVel = 0;
		xPos = enemy.xPos + (enemy.getWidthAndHeight() / 2);
		yPos = enemy.yPos + enemy.getWidthAndHeight() - height - 1;
		width = 6;
		height = 9;
		
	}
	
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2 = (Graphics2D)g;
		g2.setColor(eggColor);
		g2.fillOval(xPos, yPos, width, height);
	}
	
}
