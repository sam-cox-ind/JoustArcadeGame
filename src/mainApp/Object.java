package mainApp;

import java.util.ArrayList;

import javax.swing.JComponent;
/**
 * Class: Object
 * @author Sam Cox, Elenaor Brooks, Jonas Fleenor
 * <br>Purpose: parent object super class for Enemy, Hero, Platform
 * <br>Restrictions: None
 */
public abstract class Object extends JComponent {
	static final int MAX_SPEED = 6;
	static final int MAX_FALL_SPEED = 7;
	static final int JUMP_CONSTANT = -5;
	int xPos;
	int yPos;
	int xVel;
	int yVel;
	int width;
	int height;
	
	public Object(int xPos, int yPos) {
		this.xPos = xPos;
		this.yPos = yPos;
	}
	public Object() {
		xPos = 0;
		yPos = 0;
		xVel = 0;
		yVel = 0;
	}
	protected int getXPos() {
		return xPos;
	}
	
	protected int getYPos() {
		return yPos;
	}
	
	protected void setXPos(int newPos) {
		xPos = newPos;
	}
	
	protected void setYPos(int newPos) {
		yPos = newPos;
	}
	protected void changeXVel(int v) {
		xVel = v;
	}
	
	protected void changeYVel(int v) {
		yVel = v;
	}
	
	protected int getXVel() {
		return xVel;
	}
	
	protected int getYVel() {
		return yVel;
	}
	protected void moveLeft() {
		if (xVel >= -MAX_SPEED) {
			xVel -= 3;
		}
	}
	
	protected void moveRight() {
		if (xVel <= MAX_SPEED) {
			xVel += 3;
		}
	}
	protected void moveUp() {
		yVel = JUMP_CONSTANT;
	}
	
	public void collide(ArrayList<Platform> platforms) {
		for (Platform platform : platforms) {
			if (this.xPos + width >= platform.xPos && this.xPos <= platform.xPos + platform.w) {
				if (this.yPos < platform.yPos && this.yPos + height > platform.yPos) {
					this.yVel = 0;
					this.yPos = platform.yPos - height;
				}
				if (this.yPos < platform.yPos + platform.h && this.yPos + height > platform.yPos + platform.h) {
					this.yVel = 0;
					this.yPos = platform.yPos + platform.h;
				}
			}
		}
	}
	
	protected void applyGravity() {
		if (yVel <= MAX_FALL_SPEED) {
			yVel++;
		}
	}
	
}
