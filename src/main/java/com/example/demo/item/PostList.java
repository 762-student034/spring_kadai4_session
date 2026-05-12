package com.example.demo.item;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

import lombok.Getter;

@Component
@Getter
@SessionScope
public class PostList {
	private List<Post> posts = new ArrayList<>();
}
