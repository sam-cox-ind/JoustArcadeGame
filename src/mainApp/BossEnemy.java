package mainApp;

public class BossEnemy extends Enemy{
	private String s;
	/**
	 * creates new BossEnemy instance of Enemy with altered height and width, identifying string "B," and 3 lives
	 */
	public BossEnemy() {
		super();
		width = 20;
		height = 20;
		lives = 3;
		this.s = "B";
	}
	/**
	 * @return returns identifying string
	 */
	protected String getString() {
		return s;
	}
}
