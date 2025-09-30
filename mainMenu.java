package musicLibrary;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class mainMenu {

	private static  Scanner sc=new Scanner(System.in);
	static List<song> globalLibrary=new ArrayList<song>();
	public  static void InitializeGlobalLIb()
	{
		globalLibrary.add(new song("Sundari", "sanju Rathod", 05, "Romantic", "Marathi"));
		globalLibrary.add(new song("Saiyara", "kishor Kumar", 04, "Romantic", "Hindi"));
		globalLibrary.add(new song("Dhun", "Arjit Sign", 06, "Romantic", "Hindi"));
		globalLibrary.add(new song("Born to shine", "Diljit", 05, "pop", "punjabi"));
		globalLibrary.add(new song("kala Chasma", " Ed,Sheeran", 03, "pop", "Hindi"));
		globalLibrary.add(new song("Wajle ki Bara", "bella shende", 07, "Lavni", "Marathi"));
	}
	public static void main(String[] args) {
		InitializeGlobalLIb();

		System.out.println("Enter Playlist Name :");
		Musiclibrary library=new Musiclibrary(sc.next());
		boolean Flag=true;
		while(Flag) {
			System.out.println("---------Music Library------------");
			System.out.println("1.Add Song");
			System.out.println("2.view all song");
			System.out.println("3.play a song");
			System.out.println("4.Remove a song");
			System.out.println("5.filter a Artist");
			System.out.println("6.filter a gener");
			System.out.println("7.filter aduration");
			System.out.println("8.view global library");
			System.out.println("9.Sort by Title");
			System.out.println("10.sort by Duration low to high ");
			System.out.println("12.sort by Duration high to low ");

			System.out.println("12.Exit");
			System.out.println("------------------------------------");
			System.out.println("Enter your Choice: ");
			int Choice=sc.nextInt();
			switch (Choice){
			case 1->{
				globalLibrary.forEach(val->System.out.println(val.getTitle()));
				System.out.println("-------------------------------");
				System.out.println("Enter Song Name :");
				sc.nextLine();
				String songname=sc.nextLine();
				song song=FindSongByName(songname);
				if(song!=null)
				{
					library.addsong(song);
				}else {
					System.out.println("Song not Present  ");
				}
			}
			case 2->{
				System.out.println("---------------------------------------------------------");
				library.getSongs().forEach(val->System.out.println(val.getTitle()+" ,\t"+val.getArtist()+" ,\t"+val.getDuration()+".00 Min's"));
			}
			case 3->{
				System.out.println("Enter Song Name :");
				sc.nextLine();
				String songname=sc.nextLine();
				song song=FindSongByName(songname);
				System.out.println("---------------------------------------------------------");
				library.playsong(song);

			}
			case 4->{
				library.getSongs().forEach(val->System.out.println(val.getTitle()));
				System.out.println("Enter Remove song  BY SOng Name: ");
				sc.nextLine();
				String title=sc.nextLine();
				System.out.println("---------------------------------------------------------");
				library.removeSong(title);
			}
			case 5->
			{
				System.out.println("Enter artist name");
				sc.nextLine();
				String name=sc.nextLine();
				List<song> songs=filterByArtist(name);
				System.out.println("---------------------------------------------------------");
				songs.forEach(val->System.out.println(val.getTitle()+" ,"+val.getArtist()+",("+val.getDuration()+")"));
			}
			case 6->{
				System.out.println("Enter artist name");
				sc.nextLine();
				String name=sc.nextLine();
				List<song> songs=filterByGener(name);
				System.out.println("---------------------------------------------------------");
				songs.forEach(val->System.out.println(val.getTitle()+" ,"+val.getArtist()+",("+val.getDuration()+")"));
			}
			case 7->{
				System.out.println("Enter maximum  time");
				int max=sc.nextInt();
				System.out.println("Enter minimum time");
				int min=sc.nextInt();
				List<song> songs=filterDuration(max,min);
				System.out.println("---------------------------------------------------------");
				songs.forEach(val->System.out.println(val.getTitle()+" ,"+val.getArtist()+",("+val.getDuration()+")"));
			}
			case 8->
			{
				globalLibrary.forEach(val->System.out.println(val.getTitle()+" ,"+val.getArtist()+",("+val.getDuration()+")"));
			}
			case 9->{
				System.out.println("\n------------------- Before sorting -------------\n");
				globalLibrary.forEach(val->System.out.println(val.getTitle()+" "+val.getArtist()+" "+val.getGener()+"  ("+val.getDuration()+") "));
				sortSongBytitle();
				System.out.println("\n------------------- After sorting --------------\n");
				globalLibrary.forEach(val->System.out.println(val.getTitle()+" "+val.getArtist()+" "+val.getGener()+"  ("+val.getDuration()+") "));

			}
			case 10->{
				System.out.println("\n------------------- Before sorting -------------\n");
				globalLibrary.forEach(val->System.out.println(val.getTitle()+" "+val.getArtist()+" "+val.getGener()+"  ("+val.getDuration()+") "));
				sortSongByDurationlowtohigh();;
				System.out.println("\n------------------- After sorting --------------\n");
				globalLibrary.forEach(val->System.out.println(val.getTitle()+" "+val.getArtist()+" "+val.getGener()+"  ("+val.getDuration()+") "));

			}
			case 11->{
				System.out.println("\n------------------- Before sorting -------------\n");
				globalLibrary.forEach(val->System.out.println(val.getTitle()+" "+val.getArtist()+" "+val.getGener()+"  ("+val.getDuration()+") "));
				sortSongByDurationhightolow();
				System.out.println("\n------------------- After sorting --------------\n");
				globalLibrary.forEach(val->System.out.println(val.getTitle()+" "+val.getArtist()+" "+val.getGener()+"  ("+val.getDuration()+") "));
			}
			case 12->{
				Flag=false;
				System.out.println("LogOut succesfully......");
			}
			}
		}

	}
	private static void sortSongByDurationlowtohigh() {
		globalLibrary.sort(Comparator.comparingInt(song::getDuration));
	}
	private static void sortSongByDurationhightolow() {
		globalLibrary.sort(Comparator.comparingInt(song::getDuration).reversed());
	}
	private static void sortSongBytitle() {
		globalLibrary.sort((s1,s2)->s1.getTitle().compareToIgnoreCase(s2.getTitle()));
	}
	private static List<song> filterDuration(int min, int max) {
		return  globalLibrary.stream().filter(val->val.getDuration()>=min && val.getDuration()<=max).collect(Collectors.toList());

	}
	private static List<song> filterByGener(String name) {
		return  globalLibrary.stream().filter(val->val.getGener().equalsIgnoreCase(name)).collect(Collectors.toList());

	}
	private static List<song> filterByArtist(String name) {
		return  globalLibrary.stream().filter(val->val.getArtist().equalsIgnoreCase(name)).collect(Collectors.toList());
	}
	public static song FindSongByName(String songname) {
		for(song s:globalLibrary)
		{
			if(s.getTitle().equalsIgnoreCase(songname)) {
				return s;
			}
		}
		return null;
	}
}
