package com.feedertech.unsubscribe;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.feedertech.unsubscribe.UnsubscribeService; // Import your service

@Controller
@RequestMapping(value = "/app/unsubscribe") 
public class UnsubscribeController {

    // 1. INJECT THE SERVICE HERE
    @Autowired
    UnsubscribeService unsubscribeService;

    @RequestMapping(value = "/view", method = RequestMethod.GET)
    public ModelAndView showUnsubscribePage(@RequestParam("email") String email, 
                                            @RequestParam("subject") String subject) {
        
        ModelAndView obj = new ModelAndView("salesmarketing/unsubscribe/unsubscribeForm"); 
        obj.addObject("email", email);
        obj.addObject("subject", subject);
        
        return obj;
    }

    @RequestMapping(value = "/submit", method = RequestMethod.POST)
    public ModelAndView processUnsubscribe(
            @RequestParam("email") String email, 
            @RequestParam("subject") String subject,
            @RequestParam("reason") String reason,
            @RequestParam(value = "otherRemarks", required = false) String otherRemarks) { 
        
        // Determine the final reason to save
        String finalReasonToSave = reason;
        
        if ("Others".equalsIgnoreCase(reason) && otherRemarks != null && !otherRemarks.trim().isEmpty()) {
            finalReasonToSave = "Others: " + otherRemarks;
        }

        // 2. CALL THE SERVICE TO SAVE TO DATABASE
        boolean isSaved = unsubscribeService.saveUnsubscribeData(email, subject, finalReasonToSave);

        if(isSaved) {
            System.out.println("Data saved successfully to DB.");
        } else {
            System.out.println("Failed to save data to DB.");
        }

        // Redirect to Success Page
        ModelAndView obj = new ModelAndView("salesmarketing/unsubscribe/unsubscribeSuccess");
        return obj;
    }
}