package mainApp;

public class EliteTrackingEnemy extends Enemy{
	private String s;
	/**
	 * Creates an ElitTrackingEnemy instance of Enemy with the identifying string "T"
	 */
	public EliteTrackingEnemy() {
		super();
		this.s = "T";
	}
	/**
	 * @return returns identifying string
	 */
	protected String getString() {
		return s;
	}
}
