package musicLibrary;

import java.util.ArrayList;
import java.util.List;

public class Musiclibrary {

	private String playlistname;
	private List<song> songs;

	public Musiclibrary(String playlistname) {
		super();
		this.playlistname = playlistname;
		songs=new ArrayList<song>();
	}


	public void addsong(song song)
	{
		songs.add(song);
		System.out.println("Song Added Succesfully \n"+song.getTitle()+"\t\t"+song.getDuration()+".00 min");
	}

	public boolean removeSong(String title) {
		for (song s : songs) {
			if (s.getTitle().equalsIgnoreCase(title)) {
				songs.remove(s);
				System.out.println("Song removed successfully");
				return true;
			}
		}
		System.out.println("Song not found");
		return false;
	}



	public String getPlaylistname() {
		return playlistname;
	}
	public void setPlaylistname(String playlistname) {
		this.playlistname = playlistname;
	}
	public List<song> getSongs() {
		return songs;
	}
	public void setSongs(List<song> songs) {
		this.songs = songs;
	}


	public void playsong(song song) {
		for (song s : songs) {

			if(s.getTitle().equalsIgnoreCase(song.getTitle()))
			{
				System.out.println(s.getTitle()+"song is playing .......("+song.getDuration()+")");
				try {
					Thread.sleep(5000);return;
				} catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();
				}


			}
		}
		System.out.println("song not found..");

	}
}

