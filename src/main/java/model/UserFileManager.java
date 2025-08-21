package model;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class UserFileManager {
	private static final String PROJECT_ROOT = "C:/pleiades/2024-12/workspace/dokoTsubu/";
	private static final String FILE_PATH = PROJECT_ROOT + "users.txt";
	
	public static void saveUser(String userName, String password) {
		Map<String, String> users = loadUsers();
		users.put(userName, password);
		saveAllUsers(users);
	}
	
	public static boolean isUserExists(String userName) {
		Map<String, String> users = loadUsers();
		return users.containsKey(userName);
	}
	
	public static boolean validateUser(String userName, String password) {
		Map<String, String> users = loadUsers();
		return password.equals(users.get(userName));
	}
	
	private static void saveAllUsers(Map<String, String> users) {
		try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_PATH))) {
			for (Map.Entry<String, String> entry : users.entrySet()) {
				writer.println(entry.getKey() + "," + entry.getValue());
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public static Map<String, String> loadUsers() {
		Map<String, String> users = new HashMap<>();
		File file = new File(FILE_PATH);
		
		if (!file.exists()) {
			return users;
		}
		
		try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
			String line;
			while ((line = reader.readLine()) != null) {
				String[] parts = line.split(",", 2);
				if (parts.length == 2) {
					users.put(parts[0], parts[1]);
				}
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		return users;
	}
}