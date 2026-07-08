package p2;

public class Character {
	private String characterName;
	private int level;
	private static final int MAX_LVL = 99;
		
		// test characters
		public Character(String characterName, int level) {
			this.characterName = characterName;
			this.level = level;
		}
		
		// create new user
		public Character(String characterName) {
			this.characterName = characterName;
			level = 1;
		}
		
		public void setCharacterName(String characterName) {
			this.characterName = characterName;
		}
		
		public void setLevel(int level) {
			this.level = level;
		}
		
		public String getCharacterName() {
			return characterName;
		}
		
		public int getLevel() {
			return level;
		}
}
