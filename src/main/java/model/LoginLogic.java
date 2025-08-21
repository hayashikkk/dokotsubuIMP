package model;

public class LoginLogic {
	public boolean execute(User user) {
		return UserFileManager.validateUser(user.getName(), user.getPass());
	}
}
