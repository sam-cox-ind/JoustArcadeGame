package mainApp;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JComponent;

public class Platform extends Object {
	final int w = 20;
	final int h = 10;
	final Color bottomPlatformColor = new Color(102, 51, 0);
	final Color otherPlatformColor = new Color(50, 31, 0);
	
	
	public Platform(){
		super();
	}
	
	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2 = (Graphics2D)g;
		if (yPos == 374) {
			g2.setColor(bottomPlatformColor);
			g2.fillRect(xPos, yPos, w, h);
			g2.setColor(otherPlatformColor);
			g2.drawRect(xPos, yPos, w, h);
		}
		else {
			g2.setColor(otherPlatformColor);
			g2.fillRect(xPos, yPos, w, h);
		}
	}
	
}
