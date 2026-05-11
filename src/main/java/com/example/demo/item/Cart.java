package com.example.demo.item;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

import lombok.Getter;

@SessionScope
@Getter
@Component
public class Cart {
	private List<Item> iList = new ArrayList<>();
}
