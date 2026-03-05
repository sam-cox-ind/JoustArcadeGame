package mainApp;

import java.awt.BorderLayout;
import java.awt.Color;
import java.io.FileNotFoundException;
import java.io.IOException;

import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.swing.JFrame;
import javax.swing.Timer;

import mainApp.GameAdvanceListener;
import mainApp.GameComponent;

/**
 * Class: MainApp
 * @author Sam Cox, Elenaor Brooks, Jonas Fleenor
 * <br>Purpose: Top level class for CSSE220 Project containing main method 
 * <br>Restrictions: None
 */
public class MainApp {
	private int startXPos = 250;
	private int startYPos = 250;
	private Color backGroundColor = new Color(25, 25, 25);
	final int DELAY = 40;
	Sound music;
	Sound bossMusic;
	private void runApp() throws FileNotFoundException, UnsupportedAudioFileException, IOException, LineUnavailableException {
		
		JFrame frame = new JFrame("Joust!");
		frame.setSize(500, 500);
		frame.getContentPane().setBackground(backGroundColor);
		
		GameComponent component = new GameComponent();
		frame.add(component, BorderLayout.CENTER);
		
		KeystrokeHandler keystrokeHandler = new KeystrokeHandler(component);
		KeyHandlerLevel keyHandlerLevel = new KeyHandlerLevel(component);
	//	component.setLevel(keyHandlerLevel.getLevel());
		frame.addKeyListener(keystrokeHandler);
		frame.addKeyListener(keyHandlerLevel);
		GameAdvanceListener advanceListener = new GameAdvanceListener(component);
	// (keystrokeHandler.getLevel());
		Timer timer = new Timer(DELAY, advanceListener);
		timer.start();
		
		frame.setVisible(true);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		
	} // runApp

	/**
	 * ensures: runs the application
	 * @param args unused
	 * @throws LineUnavailableException 
	 * @throws IOException 
	 * @throws UnsupportedAudioFileException 
	 * @throws FileNotFoundException 
	 */
	public static void main(String[] args) throws FileNotFoundException, UnsupportedAudioFileException, IOException, LineUnavailableException {
		MainApp mainApp = new MainApp();
		mainApp.runApp();		
	} // main

}