package utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.HashSet;

import v2.PlayerProfile;

public class BackupPlayers {
	public static void backup(HashSet<PlayerProfile> players) {
		try {
			FileOutputStream dos = new FileOutputStream("players.dat");
			ObjectOutputStream oos = new ObjectOutputStream(dos);
			oos.writeObject(players);
			oos.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public static HashSet<PlayerProfile> restore() {
		File file = new File("players.dat");
		if (!file.exists()) {
			return null;
		} else { 
			try {
				FileInputStream fis = new FileInputStream("players.dat");
				ObjectInputStream ois = new ObjectInputStream(fis);
				HashSet<PlayerProfile> players = (HashSet<PlayerProfile>) ois.readObject();
				return players; 
				
			} catch (IOException | ClassNotFoundException e) {
				e.printStackTrace();
			}
		}
		return null;	
	}
}
