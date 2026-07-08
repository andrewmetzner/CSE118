package p9;

public class Movie {
	private String title;
	private String genre;
	private int durationInMinutes;
	
	public Movie(String title, String genre, int duration) {
		this.title = title;
		this.genre = genre;
		this.durationInMinutes = duration;
	}
	
	public boolean isLongMovie() {
		return durationInMinutes > 150;
	}
	
	public String getTitle() {
		return title;
	}
	
	public void setTitle(String title) {
		this.title = title;
	}
	
	public String getGenre() {
		return genre;
	}
	
	public void setGenre(String genre) {
		this.genre = genre;
	}
	
	public int getDuration() {
		return durationInMinutes;
	}
	
	public void setDuration(int duration) {
		this.durationInMinutes = duration;
	}
	
}
