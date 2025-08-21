package model;
import java.io.Serializable;

public class Mutter implements Serializable {
	private String id; // 投稿ID
	private String userName; // ユーザー名
	private String text; // つぶやき内容
	
	public Mutter() {}
	public Mutter(String userName, String text) {
		this.userName = userName;
		this.text = text;
	}
	public Mutter(String id, String userName, String text) {
		this.id = id;
		this.userName = userName;
		this.text = text;
	}
	
	public String getId() { return id; }
	public void setId(String id) { this.id = id; }
	public String getUserName() { return userName; }
	public String getText() { return text; }
	}