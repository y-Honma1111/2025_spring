package com.example.demo.domains;

public class Goods {
	
	private int id;
	private String name;
	private String effect;
	

	public Goods(String name, String effect) {
		this.name = name;
		this.effect = effect;
	}

	public int getId() {
	    return id;
	}

	public void setId(int id) {
	    this.id = id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getEffect() {
		return effect;
	}


	public void setEffect(String effect) {
		this.effect = effect;
	}
	
	
}
