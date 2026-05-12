package com.example.demo.item;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.stereotype.Service;

@Service
public class PostUtil {
	final String HttpsRegex = "\\b((https?://)?(www\\.)?[A-Za-z0-9.-]+\\.[A-Za-z]{2,})(/[\\w./?=&%-]*)?";
	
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
	    Pattern p = Pattern.compile(HttpsRegex);
	    Matcher m = p.matcher(input);

	    StringBuffer sb = new StringBuffer();

	    while (m.find()) {
	    	String url = m.group();
	        
	        String href = url.startsWith("http") ? url : "https://" + url;

	        String link = "<a href=\"" + href + "\" target=\"_blank\" rel=\"noopener noreferrer\">" 
	                        + url + "</a>";

	        m.appendReplacement(sb, Matcher.quoteReplacement(link));
	    }

	    m.appendTail(sb);
	    return sb.toString();
	}

	

}
