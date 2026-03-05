package mainApp;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.FileNotFoundException;
import java.io.IOException;

import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

public class KeyHandlerLevel implements KeyListener {
	GameComponent component;
	private Level level;
	private int uKey = 85;
	private int dKey = 68;
	private int rKey = 82;
	boolean uKeyPressed;
	boolean dKeyPressed;
	private int levelCount;
	private Hero hero;
	Sound music;
	Sound bossMusic;
	public KeyHandlerLevel(GameComponent component) throws FileNotFoundException, UnsupportedAudioFileException, IOException, LineUnavailableException {
		this.hero = component.getHero();
		this.level = new Level("Levels/Level 1.txt");
		this.component = component;
		this.levelCount = 1;
		music = new Sound("JoustArcadeMusic.wav");
		music.play();
	}	
	
	
	public int getLevelCount() {
		return levelCount;
	}


	public void setLevelCount(int levelCount) {
		this.levelCount = levelCount;
	}


	public void playLevelMusic() {
		try {
			
			
			if(getLevelCount() <4)  {
				if (bossMusic != null) if(bossMusic.filepath =="JoustBossMusic.wav") bossMusic.stop();
				music.stop();
				music = new Sound("JoustArcadeMusic.wav");
				music.play();
			}
			if(getLevelCount()==4) {
				
				music.stop();
				bossMusic = new Sound("JoustBossMusic.wav");
				bossMusic.play();
			}
		
		} catch (UnsupportedAudioFileException | IOException | LineUnavailableException e1) {
			e1.printStackTrace();
		}
	}

	@Override
	public void keyPressed(KeyEvent e) {
		//U is pressed 
				if(e.getKeyCode() == uKey) {
					if(levelCount<4)this.levelCount++;
					if(levelCount==2) component.setLevel(new Level("Levels/Level 2.txt"));
					if(levelCount==3) component.setLevel(new Level("Levels/Level 3.txt")); 
					if(levelCount==4) component.setLevel(new Level("Levels/Level 4.txt"));
					playLevelMusic();
					component.setHero(component.getLevel().getPlayer());
					component.board.upLevelNum();
				}
				
				//D is pressed 
				if(e.getKeyCode() == dKey) {
					
					if(levelCount>0) this.levelCount--;
					if(levelCount==3) component.setLevel(new Level("Levels/Level 3.txt"));
					if(levelCount==2) component.setLevel(new Level("Levels/Level 2.txt"));
					if(levelCount==1) component.setLevel(new Level("Levels/Level 1.txt"));
					playLevelMusic();
					component.setHero(component.getLevel().getPlayer());
					component.board.downLevelNum();
					
				}
				
				if (e.getKeyCode() == rKey) {
					component.setLevel(new Level("Levels/Level 1.txt"));
					component.setHero(component.getLevel().getPlayer());
					component.resetScoreBoard();
					component.inGame = true;
					playLevelMusic();
				}
//				component.currentLevelNumber = levelCount;
				
	}
	
	@Override
	public void keyReleased(KeyEvent e) {
	
	}
	@Override
	public void keyTyped(KeyEvent e) {
		
	}


	public Level getLevel() {
		return level;
	}


	public void setLevel(Level level) {
		this.level = level;
	}
}
