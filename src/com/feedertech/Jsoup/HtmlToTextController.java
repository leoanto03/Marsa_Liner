package com.feedertech.Jsoup;

import java.util.List;

public class HtmlToTextController {

	  public static List<String> convertHtmlToText(String html) {
		  List<String> text = HtmlToTextConverter.convertHtmlToText(html);
	      return text;
	  }
	  
}
