package com.example.demo.domains;

public class LoginUser {
	private String username;
	private String password;
	private String role; // "ADMIN" や "USER" など

	// これらを追加
	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}
}
