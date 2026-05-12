package com.example.demo.item;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

import lombok.Data;

@Component
@Data
@SessionScope
public class Account {
	public Account(String name) {
		this.name = name;
	}

	private String name;
}
