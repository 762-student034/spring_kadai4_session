package com.example.demo.controller;

import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.item.Account;
import com.example.demo.item.Post;
import com.example.demo.item.PostList;
import com.example.demo.item.PostUtil;

@Controller
@RequestMapping("/chap15")
public class BlogController {
	private final HttpSession session; //セッションスコープ
	private final Account account;
	private final PostList postList;


	public BlogController(HttpSession session, Account account, PostList postList) {
		this.session = session;
		this.account = account;
		this.postList = postList;
	}

	//ログイン画面の表示
	@GetMapping({ "/", "/logout", "" })
	public String index() {
		//全セッションの破棄
		session.invalidate();

		return "login";
	}

	//ログインボタンクリック時
	@PostMapping("/login")
	public String login(@RequestParam String name) {
		//セッションスコープに保持されたアカウント情報に名前をセット
		account.setName(name);
		
		return "blog";
	}
	
	//投稿するボタンクリック時
	@PostMapping("/blog")
	public String posts(
			@RequestParam String title,
			@RequestParam String content,
			@RequestParam Integer mood,
			Model m
			) {
		PostUtil postUtil = new PostUtil();

		//セッションスコープに保持された投稿リストを取得
		List<Post> allPosts = postList.getPosts();
		List<String> errMsgList = new ArrayList<>();
		
		
		errMsgList = postUtil.validate(title, content);
		
		if(errMsgList != null && !errMsgList.isEmpty()) {
			m.addAttribute("errMsgList", errMsgList);
			return "blog";
		}
		
		//受取ったパラメータ（投稿データ）をリストに追加
		allPosts.add(new Post(title, postUtil.autoURL(content), mood));
		
		return "blog";
	}
}
