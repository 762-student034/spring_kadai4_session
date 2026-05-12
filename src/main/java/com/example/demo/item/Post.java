package com.example.demo.item;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import lombok.Getter;

@Getter
public class Post {
	//日付文字列の書式
	private final static DateTimeFormatter FMT = 
			DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");
	
	//フィールド
	private LocalDateTime createdAt; //投稿日時
	private String title; //タイトル
	private String content; //内容
	private Integer mood; //気分
	
	//コンストラクタ
	public Post(String title, String content, Integer mood) {
		this.title = title;
		this.content = content;
		this.mood = mood;
		this.createdAt = LocalDateTime.now();
	}
	
	public String getContent() {
		return content.replaceAll("\n", "<br>");
	}
	
	public String getCreatedAt() {
		return createdAt.format(FMT);
	}
}
