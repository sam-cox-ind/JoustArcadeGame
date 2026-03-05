package mainApp;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeystrokeHandler implements KeyListener{
	private Hero hero;
	final int leftArrow = 37;
	final int upArrow = 38;
	final int rightArrow = 39;
	
	private GameComponent component;

	public KeystrokeHandler(GameComponent component) {
		this.component = component;
		this.hero = component.getHero();
	}

	public Hero getHero() {
		return hero;
	}

	public void setHero(Hero hero) {
		this.hero = hero;
	}

	@Override
	public void keyTyped(KeyEvent e) {

	}

	@Override
	public void keyPressed(KeyEvent e) {
		if(e.getKeyCode() == leftArrow) {
			component.getHero().moveLeft();
		}
		
		if(e.getKeyCode() == upArrow) {
			component.getHero().moveUp();
		}
		if(e.getKeyCode() == rightArrow) {
			component.getHero().moveRight();
		}
		
		
		
	}

	@Override
	public void keyReleased(KeyEvent e) {
		// TODO Auto-generated method stub
		
	}
	
	

}
