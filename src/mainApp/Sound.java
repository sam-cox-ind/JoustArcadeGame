package mainApp;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
/**
 * Class: Sound
 * @author Sam Cox, Elenaor Brooks, Jonas Fleenor
 * <br>Purpose: class music player, methods facilitate stopping and playing of music
 * <br>Restrictions: None
 */
public class Sound {
	Clip clip;
	String filepath;
	public String getFilepath() {
		return filepath;
	}
	public void setFilepath(String filepath) {
		this.filepath = filepath;
	}
	AudioInputStream audioInputStream;
	public Sound(String filepath) throws UnsupportedAudioFileException, IOException, LineUnavailableException, FileNotFoundException {
		this.filepath = filepath;
		try {
			audioInputStream = AudioSystem.getAudioInputStream(new File(filepath).getAbsoluteFile());
			this.clip = AudioSystem.getClip();
			
		} catch (UnsupportedAudioFileException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (LineUnavailableException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public void play() throws LineUnavailableException, IOException {
		clip.open(audioInputStream);
		clip.loop(Clip.LOOP_CONTINUOUSLY);
	}
	public void stop() {
		clip.close();
	}
}
