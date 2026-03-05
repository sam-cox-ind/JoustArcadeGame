package mainApp;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

import javax.swing.JComponent;



public class Level extends JComponent {
	private ArrayList<Enemy> enemies = new ArrayList<Enemy>();
	private Hero player;
	private ArrayList<Platform> platforms = new ArrayList<Platform>();
	final int levelHeightMin = 20;
//	private Hero player;
//	public Level (Hero hero) {
//		this.player = hero;
//	}
	private String inputFile;
	private void readFile(String inputFilename){
		this.inputFile = inputFilename;
		Scanner scanner = null;
		File f1 = null;
		try {
			f1 = new File(inputFilename);
			scanner = new Scanner(f1);
		} catch (FileNotFoundException e) {
			System.out.println(e.getMessage());
			File parentFolder = f1.getParentFile();
			System.out.println("Folder searched for the file not found: " + parentFolder.getAbsolutePath());
			System.exit(1);
		} // end try-catch
		
		
		String title = scanner.nextLine();
		System.out.println("Title: " + title);
		while (scanner.hasNextLine()) {
			String line = scanner.nextLine();
			System.out.println(line);
		} // end while
		
		scanner.close();	
	} // readFile}
	private void writeFile(String outputFilename) {
		PrintWriter pw = null;
		Scanner scanner = null;
		
		File f1 = null;
		try {
			f1 = new File(outputFilename);
//			pw = new PrintWriter(outputFilename);
			scanner = new Scanner(f1);
		} catch (FileNotFoundException e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
			System.exit(1);
		} 
		
		int y =0;
		while(scanner.hasNextLine()){
			int x = -40;
			String line = scanner.nextLine();
			
			for(int i=0; i<line.length(); i++) {
				x += 20;
				if(line.charAt(i) == 'H') {
					 player = new Hero(x, y);	 
				}
				if(line.charAt(i) == '-') {
					Platform plat = new Platform();
					plat.setXPos(x);
					plat.setYPos(y);
					System.out.println("x: " + x);
					System.out.println("y: " + y);
					platforms.add(plat);
					
				}
				if(line.charAt(i) == 'F') {
					Enemy e = new FlyEnemy();
					e.setXPos(x);
					e.setYPos(y);
					e.changeXVel(1);
					enemies.add(e);
				}
				if(line.charAt(i) == 'G') {
					Enemy e = new GroundEnemy();
					e.setXPos(x);
					e.setYPos(y);
					e.changeXVel(1);
					enemies.add(e);
				}
				if(line.charAt(i) == 'T') {
					Enemy e = new TrackingEnemy();
					e.setXPos(x);
					e.setYPos(y);
					enemies.add(e);
				}
				if(line.charAt(i) == 'E') {
					Enemy e = new EliteTrackingEnemy();
					e.setXPos(x);
					e.setYPos(y);
					enemies.add(e);
				}
				if(line.charAt(i) == 'B') {
					Enemy e = new BossEnemy();
					e.setXPos(x);
					e.setYPos(y);
					enemies.add(e);
				}
				
			}
			y += 17;
			
//			pw.println(line);
		}
		Platform plat1 = new Platform();
		plat1.setXPos(-20);
		plat1.setYPos(374);
		platforms.add(plat1);
		// hyphen - floor or ceiling boundary
				// vertical bar - side wall boundary
				// period - empty space
				// H - Hero
				// F - FlyingEnemy
				// G - GroundEnemy
		//make text file reset
		
		} // writeFile
	
	/**
	 * ensures: 1st writes a text file, then reads it back in
	 * @throws InvalidLevelFormatException 
	 */
	public void runApp(String filename){
		
		writeFile(filename);
		readFile(filename);
	} // runApp

	//-----------------------------------------------------------------------------------

	/**
	 * ensures: runs the app
	 * @param args parameter ignored
	 */
	public Level() {
		this.runApp("Levels/Level 1.txt");
	} 
	
	public Level(String filename) {
		this.runApp(filename);
	} 
	public Hero getPlayer() {
		return player;
	}
	public void setPlayer(Hero player) {
		this.player = player;
	}
	public ArrayList<Platform> getPlatforms() {
		return platforms;
	}
	public void setPlatforms(ArrayList<Platform> platforms) {
		this.platforms = platforms;
	}
	public ArrayList<Enemy> getEnemies(){
		return enemies;
	}
}