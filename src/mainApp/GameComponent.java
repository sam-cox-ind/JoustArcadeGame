package mainApp;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JPanel;
/**
 * Class: GameComponent
 * @author Sam Cox, Elenaor Brooks, Jonas Fleenor
 * <br>Purpose: Object that stores and runs objects as well as paints them to the frame
 * <br>Restrictions: None
 */
public class GameComponent extends JComponent{
	private int enemyTurnCounter = 0;
	public boolean inGame = true;
	private ArrayList<Enemy> enemies;
	private ArrayList<Egg> eggs = new ArrayList<Egg> ();
	private Hero hero;
	private Level level;
	public int currentLevelNumber = 1;
	private boolean gameLost;
	public Scoreboard board = new Scoreboard();
	ArrayList<Platform> platforms;
	
	public GameComponent() {
		this.setLevel(new Level());
		this.platforms = this.level.getPlatforms();
		this.setHero(this.getLevel().getPlayer());
		this.enemies = this.level.getEnemies();
		this.gameLost = false;
		repaint();
	}
	/**
	 * If Hero lost all lives, runs dying sequence. If Hero is respawning, respawns Hero.
	 * Otherwise, updates Hero, Enemies, and Eggs.
	 */
	public void updateState() {
		if (inGame) {
			if (hero.isDying) {
				getHero().dieSequence();
			}
			else if (getHero().isRespawning) {
				getHero().respawnSequence();
			}
			else {
				updateHero();
				updateEggs();
				updateEnemies();
				
			}
		}
		if(this.enemies.size()==0 && this.eggs.size()== 0 && board.score > 0 && currentLevelNumber < 4) {
			currentLevelNumber++;
			updateLevel();
			getHero().isRespawning = true;
			board.upLevelNum();
		}
		
	}
	/**
	 * Sets level depending on currentLevelNumber.
	 */
	private void updateLevel() {
		if(currentLevelNumber==2) setLevel(new Level("Levels/Level 2.txt"));
		if(currentLevelNumber==3) setLevel(new Level("Levels/Level 3.txt"));
		if(currentLevelNumber==4) setLevel(new Level("Levels/Level 4.txt"));
	}
	/**
	 * Changes Hero position based upon their velocity. Applies gravity to Hero and checks Hero with each collision method.
	 */
	private void updateHero() {
		this.setHero(this.getLevel().getPlayer());
		
		getHero().setXPos(getHero().getXPos() + getHero().getXVel());
		getHero().setYPos(getHero().getYPos() + getHero().getYVel());
		
		getHero().applyGravity();
		getHero().collide(platforms);
		
		collideEnemiesII(enemies);
		collideEggs();
		
		getHero().checkYBounds();
		getHero().wrapXBounds();
		
	}
	/**
	 * Updates movement of each enemy based on their method of movement. Uses identifying string of each enemy to determine
	 * how they should move. If there is no identifying string, move 'on patrol.' Also checks if enemy collides with any platforms.
	 */
	private void updateEnemies() {
		//if for tracking enemy
		this.enemies = this.level.getEnemies();
		for(Enemy enemy: enemies) {
			if(enemy.getString().equals("t")) {
				if(getHero().xPos > enemy.xPos) {
					enemy.xVel = 3;
				}
				if(getHero().xPos < enemy.xPos) {
					enemy.xVel = -3;
				}
			}
			if(enemy.getString().equals("T")) {
				enemy.count++;
				if(getHero().xPos > enemy.xPos) {
					enemy.xVel = 3;
				}
				if(getHero().xPos < enemy.xPos) {
					enemy.xVel = -3;
				}
				if(getHero().yPos < enemy.yPos && enemy.count == 4) {
					enemy.setYPos(enemy.yPos-5);
					enemy.count = 0;
				}
				if(getHero().yPos > enemy.yPos && enemy.count == 4) {
					enemy.count = 0;
					enemy.setYPos(enemy.yPos+5);
				}
			}
			if(enemy.getString().equals("B")) {
				enemy.count++;
				if(getHero().xPos > enemy.xPos) {
					enemy.xVel = 3;
				}
				if(getHero().xPos < enemy.xPos) {
					enemy.xVel = -3;
				}
				if(getHero().yPos < enemy.yPos && enemy.count == 4) {
					enemy.setYPos(enemy.yPos-5);
					enemy.count = 0;
				}
				if(getHero().yPos > enemy.yPos && enemy.count == 4) {
					enemy.count = 0;
					enemy.setYPos(enemy.yPos+5);
				}
			}
		}
		if(enemyTurnCounter == 85) {
			for(Enemy enemy : enemies) {
				enemy.changeXVel(-enemy.getXVel());
			}
			enemyTurnCounter = 0;
		}
		for(Enemy enemy: enemies) {
			enemy.setXPos(enemy.getXPos() + enemy.getXVel());
			enemy.collide(platforms);
		}
		enemyTurnCounter++;
	}
	/**
	 * Updates egg position as it falls.
	 * Checks if egg Timer reaches zero. if it does, create a new EliteTrackingEnemy to replace the egg.
	 * Applies gravity to te egg unless it collides with a platform.
	 */
	private void updateEggs() {
		ArrayList<Egg> eggsToRemove = new ArrayList<Egg>();
		for (Egg egg : eggs) {
			
			egg.setXPos(egg.getXPos() + egg.getXVel());
			egg.setYPos(egg.getYPos() + egg.getYVel());
			egg.timeUntilEnemy--;
			
			egg.applyGravity();
			egg.collide(platforms);
			
			
			if (egg.timeUntilEnemy <= 0) {
				eggsToRemove.add(egg);
			}
		}
		for (Egg egg : eggsToRemove) {
			eggs.remove(egg);
			Enemy e = new EliteTrackingEnemy();
			e.xPos = egg.xPos;
			e.yPos = egg.yPos;
			e.xVel = 1;
			enemies.add(e);
		}
	}
	/**
	 * resets the lives counter and the score, occurs when the reset key is pressed.
	 */
	public void resetScoreBoard() {
		board.updateLives(3);
		board.setScore(0);
		board.updateLevelNum(1);
	}
	
	
	public void drawScreen() {
		this.repaint();
	}
	
	/**
	 * Paints all objects (eggs, enemies, hero, score board and platforms) onto the frame.
	 * @see all eggs, enemies, Hero, scoreboard, and platforms on the level
	 */
	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2 = (Graphics2D)g;
		platforms = this.getLevel().getPlatforms();
		enemies = this.getLevel().getEnemies();
		g2.setColor(Color.RED);
		g2.fillRect(0, 420, 500, 80);
		board.paintComponent(g2);
		for(Platform platform: platforms) {
			platform.paintComponent(g2);
		}
		for(Enemy enemy : enemies) {
			enemy.paintComponent(g2);
		}
		for (Egg egg: eggs) {
			egg.paintComponent(g2);
		}
		getHero().paintComponent(g2);		
	}
	/**
	 * Cheks Hero's lives. If zero, display "Game Over" button and enable reset button.
	 * @see Game Over button over frame
	 */
	public void gameLostCheck() {
		setHero(this.getLevel().getPlayer());
		String buttonText = "GAME OVER" ;
		JButton restartButton = new JButton(buttonText);
		//JPanel panel = new JPanel();
		Font font = new Font("Serif", Font.BOLD, 15);
		
		if (getHero().getLives() <= 0){
			this.setLayout(null);
			restartButton.setFont(font);
			restartButton.setBounds(160,150,165,100);
			restartButton.setBorder(null);
			add(restartButton);
			restartButton.setVisible(true);
			restartButton.setEnabled(true);
			restartButton.addActionListener(new ActionListener(){
				public void actionPerformed(ActionEvent e) {
					getHero().setLives(3);
					setLevel(new Level());
					getHero().xPos = 45;
					getHero().yPos = 350;
					restartButton.setEnabled(false);
					restartButton.setVisible(false);
					remove(restartButton);
				}
			});
		}
	}
	/**
	 * Checks each enemy to determine if Hero is in contact with Enemy. Then determines if Hero is high enough to beat enemy.
	 * If it is, removes enemy and drops egg. If Enemy and hero 'tie,' they bounce apart. 
	 * If the Enemy is higher, the Hero loses a life and gets sent back to the starting position.
	 * If Hero loses all lives, game over.
	 * @param enemies Enemies alive in the level
	 * @see Hero gets hit, enemy gets hit, eggs drop, bouncing, and game over
	 */
	public void collideEnemiesII(ArrayList<Enemy> enemies) {
		ArrayList<Enemy> enemiesToRemove = new ArrayList<Enemy>();
		for (Enemy enemy : enemies) {
			if (getHero().xPos + getHero().height >= enemy.xPos && getHero().xPos <= enemy.xPos + 15 && getHero().yPos + getHero().height >= enemy.yPos && getHero().yPos <= enemy.yPos + 15) {
				int heroBody = getHero().yPos + (getHero().height / 2);
				int enemyBody = enemy.yPos + (15 / 2);
				if (heroBody - enemyBody >= 3) {
					System.out.println("Enemy Wins");
					if (getHero().lives > 1) {
						getHero().lives--;
						getHero().isDying = true;
					}
					else {
						getHero().lives--;
						inGame = false;
					}
					board.updateLives(getHero().lives);
					
					System.out.println(getHero().lives + " lives left");
				}
				else if (heroBody - enemyBody <= -3) {
					if(enemy.getString().equals("B")) {
						enemy.lives--;
						System.out.println("Boss has " + enemy.lives + " lives left");
						if(enemy.lives == 0) {
							enemiesToRemove.add(enemy);
							System.out.println("Boss defeated! Congratulations!");
						}
						else {
							if(getHero().xPos < enemy.xPos) {
								getHero().setXPos(getHero().xPos-15);
								getHero().changeXVel(0);
								enemy.setXPos(enemy.xPos+20);
							}
							if(getHero().xPos > enemy.xPos) {
								getHero().setXPos(getHero().xPos+15);
								getHero().changeXVel(0);
								enemy.setXPos(enemy.xPos-20);
							}
						}
					}
					else {
						System.out.println("Hero Wins");
						enemiesToRemove.add(enemy);
						if(getHero().xPos < enemy.xPos) {
							getHero().setXPos(getHero().xPos-10);
							getHero().changeXVel(0);
						}
						if(getHero().xPos > enemy.xPos) {
							getHero().setXPos(getHero().xPos+10);
							getHero().changeXVel(0);
						}
					}
				}
				else {
					System.out.println("Bounce");
					if (getHero().xVel / enemy.xVel >= 0) {
						getHero().xVel = -getHero().xVel;
						enemy.xVel = -enemy.xVel;
					}
					else {
						enemy.xVel = -enemy.xVel;
						getHero().xVel = -getHero().xVel;
					}
				}
			}
		}
		for (Enemy enemy : enemiesToRemove) {
			enemies.remove(enemy);
			Egg egg = new Egg(enemy);
			eggs.add(egg);
		}
	}	
	/**
	 * checks each egg to determine if it is in contact wit the Hero. If it is, removes the egg and increments points
	 */
	public void collideEggs() {
		ArrayList<Egg> eggsToRemove = new ArrayList<Egg>();
		for(Egg egg : eggs) {
			if (getHero().xPos + getHero().height >= egg.xPos && getHero().xPos <= egg.xPos + egg.width && getHero().yPos + getHero().height >= egg.yPos && getHero().yPos <= egg.yPos + egg.height) {
				eggsToRemove.add(egg);			
			}
			if (egg.yPos + egg.height >= 410) {
				eggsToRemove.add(egg);	
			}
		}
		for(Egg egg : eggsToRemove) {
			board.addScore(5);
			eggs.remove(egg);
			board.printScore();
		}
	}
	
	public boolean isGameLost() {
		return gameLost;
	}
	public void setGameLost(boolean gameLost) {
		this.gameLost = gameLost;
	}
	public ArrayList<Enemy> getEnemies() {
		return enemies;
	}
	public void setEnemies(ArrayList<Enemy> enemies) {
		this.enemies = enemies;
	}
	public ArrayList<Platform> getPlatforms() {
		return platforms;
	}
	public void setPlatforms(ArrayList<Platform> platforms) {
		this.platforms = platforms;
	}
	public Level getLevel() {
		return level;
	}
	public void setLevel(Level level) {
		this.level = level;
	}
	public Hero getHero() {
		return hero;
	}
	public void setHero(Hero hero) {
		this.hero = hero;
	}
}
