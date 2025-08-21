package model;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class MutterFileManager {
	private static final String PROJECT_ROOT = "C:/pleiades/2024-12/workspace/dokoTsubu/";
	private static final String FILE_PATH = PROJECT_ROOT + "mutters.txt";
	
	public static void saveMutters(List<Mutter> mutterList) {
		try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_PATH))) {
			for (Mutter mutter : mutterList) {
				writer.println(mutter.getId() + "," + mutter.getUserName() + "," + mutter.getText());
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public static List<Mutter> loadMutters() {
		List<Mutter> mutterList = new ArrayList<>();
		File file = new File(FILE_PATH);
		
		if (!file.exists()) {
			return mutterList;
		}
		
		try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
			String line;
			while ((line = reader.readLine()) != null) {
				String[] parts = line.split(",", 3);
				if (parts.length == 3) {
					mutterList.add(new Mutter(parts[0], parts[1], parts[2]));
				} else if (parts.length == 2) {
					// 旧形式のファイル対応（ID無し）
					Mutter mutter = new Mutter(parts[0], parts[1]);
					mutter.setId(String.valueOf(System.currentTimeMillis()));
					mutterList.add(mutter);
				}
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		return mutterList;
	}
	
	public static boolean deleteMutter(String mutterId, String userName) {
		List<Mutter> mutterList = loadMutters();
		boolean removed = mutterList.removeIf(mutter -> 
			mutterId.equals(mutter.getId()) && userName.equals(mutter.getUserName()));
		
		if (removed) {
			saveMutters(mutterList);
		}
		
		return removed;
	}
	
	public static String generateId() {
		return String.valueOf(System.currentTimeMillis());
	}
}