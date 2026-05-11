package com.example.demo.item;

import lombok.Getter;

@Getter
public class Account {
	private String name;
	
	public Account(String name) {
		this.name = name;
	}
}
