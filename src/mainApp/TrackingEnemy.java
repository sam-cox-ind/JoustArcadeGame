package mainApp;

public class TrackingEnemy extends Enemy{
	private String s;
	/**
	 * creates a new TrackingEnemy instance of Enemy with the identifying string "t"
	 */
	public TrackingEnemy(){
		super();
		s = "t";
	}
	/**
	 * @return returns identifying string
	 */
	protected String getString() {
		return s;
	}
}
