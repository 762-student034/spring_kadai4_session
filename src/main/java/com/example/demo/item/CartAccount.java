package com.example.demo.item;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

import lombok.Data;

@Component
@Data
@SessionScope
public class CartAccount {
	private String name;
	
	public CartAccount(String name) {
		this.name = name;
	}
}
