package mainApp;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;

public abstract class Enemy extends Object {
	private String s = "";
	protected int count = 0;
	Color red = new Color(255,0,0);
	Color black = new Color(0,0,0);
	protected int lives = 1;
	/**
	 * Creates new Enemy object with width and height of 15
	 */
	public Enemy() {
		super();
		width = 15;
		height = 15;
	}
	/**
	 * Paints the Enemy on the frame in the color red, then sets pen back to black
	 * @param Graphics a graphics component that is used to draw the Enemy
	 * @see Enemy box on frame
	 */
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2 = (Graphics2D)g;
		g2.setColor(red);
		g2.fillRect(xPos, yPos, width, height);
		g2.setColor(black);
	}
	/**
	 * 
	 * @return width and height of enemy
	 */
	protected int getWidthAndHeight() {
		return width;
	}
	/**
	 * 
	 * @return identifying string
	 */
	protected String getString() {
		return s;
	}
}
