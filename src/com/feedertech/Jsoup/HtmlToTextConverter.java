package com.feedertech.Jsoup;

import java.util.ArrayList;
import java.util.List;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.safety.Whitelist;
import org.jsoup.select.Elements;

public class HtmlToTextConverter {

    public static List<String> convertHtmlToText(String html) {
        // Parse HTML using Jsoup
        Document document = Jsoup.parse(html);

        // Use the text() method to get only the text content
        String textContent = document.text();

        // Remove any HTML tags and sanitize the content
        String sanitizedText = Jsoup.clean(textContent, Whitelist.none());
        List<String> sanitizedPara = new ArrayList();
        

        // Select all list
           Elements listp = document.select("li");

           // Iterate through paragraphs and extract text line by line
           for (Element points : listp) {
               // Extract text content of the paragraph
               String pointsText = points.text();

               // Print or process the text content
               if (pointsText != null && !pointsText.isEmpty() && !pointsText.toUpperCase().contains("Dear".toUpperCase()) 
               		&& !pointsText.toUpperCase().contains("Good day".toUpperCase()) && !pointsText.toUpperCase().contains("Report type".toUpperCase())
               		&& !pointsText.toUpperCase().contains("Best Regards".toUpperCase()) && !pointsText.toUpperCase().contains("Capt.".toUpperCase())) {
               	sanitizedPara.add(pointsText);
               }
           }
           
     // Select all paragraphs
           if (sanitizedPara.size() == 0) {
        Elements paragraphs = document.select("p");

        // Iterate through paragraphs and extract text line by line
        for (Element paragraph : paragraphs) {
            // Extract text content of the paragraph
            String paragraphText = paragraph.text();

            // Print or process the text content
            if (paragraphText != null && !paragraphText.isEmpty() && !paragraphText.toUpperCase().contains("Dear".toUpperCase()) 
            		&& !paragraphText.toUpperCase().contains("Good day".toUpperCase()) && !paragraphText.toUpperCase().contains("Report type".toUpperCase())
            		&& !paragraphText.toUpperCase().contains("Best Regards".toUpperCase()) && !paragraphText.toUpperCase().contains("Capt.".toUpperCase())) {
            	sanitizedPara.add(paragraphText);
            }
        }
           }
           
        if (sanitizedPara.size() == 0) {
            Elements span = document.select("span");
            for (Element spanb : span) {
                // Extract text content of the paragraph
                String spanText = spanb.text();

                // Print or process the text content
                if (spanText != null && !spanText.isEmpty() && !spanText.toUpperCase().contains("Dear".toUpperCase()) 
                		&& !spanText.toUpperCase().contains("Good day".toUpperCase()) && !spanText.toUpperCase().contains("Report type".toUpperCase())
                		&& !spanText.toUpperCase().contains("Best Regards".toUpperCase()) && !spanText.toUpperCase().contains("Capt.".toUpperCase())) {
                	sanitizedPara.add(spanText);
                }
            }
        }

        return sanitizedPara;
    }
    
}
