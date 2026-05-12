package com.example.demo.item;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.stereotype.Service;

@Service
public class PostUtil {
	final String HttpsRegex = "(https?://[\\\\w./?=&%-]+)";	
	
	final String titleBlank = "タイトルを入力してください";
	final String contentBlank = "内容を入力してください";
	
	public List<String> validate(String title, String content) {
				
		List<String> errMsgList = new ArrayList<>();
		
		if (title.equals(null) || title.isBlank()) {
			errMsgList.add(titleBlank);
		}
		
		if (content.equals(null) || content.isBlank()) {
			errMsgList.add(contentBlank);
		}
		
		System.out.println(errMsgList.size());
		
		return errMsgList;
	}
	
	public String autoURL(String input) {
	    String regex = "(https?://[\\w./?=&%-]+)";
	    Pattern p = Pattern.compile(regex);
	    Matcher m = p.matcher(input);

	    StringBuffer sb = new StringBuffer();

	    while (m.find()) {
	        String url = m.group();
	        String link = "<a href=\"" + url + "\" target=\"_blank\">" + url + "</a>";
	        m.appendReplacement(sb, Matcher.quoteReplacement(link));
	    }

	    m.appendTail(sb);
	    return sb.toString();
	}

	

}
