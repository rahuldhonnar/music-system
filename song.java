package musicLibrary;

import java.util.List;

public class song {
	
	private String title;
	private String artist;
	private int duration;
	private String gener;
	private String lang;
	
	
	public song(String title, String artist, int duration, String gener, String lang) {
		super();
		this.title = title;
		this.artist = artist;
		this.duration = duration;
		this.gener = gener;
		this.lang = lang;
	}


	public String getTitle() {
		return title;
	}


	public void setTitle(String title) {
		this.title = title;
	}


	public String getArtist() {
		return artist;
	}


	public void setArtist(String artist) {
		this.artist = artist;
	}


	public int getDuration() {
		return duration;
	}


	public void setDuration(int duration) {
		this.duration = duration;
	}


	public String getGener() {
		return gener;
	}


	public void setGener(String gener) {
		this.gener = gener;
	}


	public String getLang() {
		return lang;
	}


	public void setLang(String lang) {
		this.lang = lang;
	}


	@Override
	public String toString() {
		return "song [title=" + title + ", artist=" + artist + ", duration=" + duration + ", gener=" + gener + ", lang="
				+ lang + "]";
	}
	
	public List remove(song song) {
		return song.remove(song);
	}


}
