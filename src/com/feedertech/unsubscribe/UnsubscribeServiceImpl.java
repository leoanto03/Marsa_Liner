package com.feedertech.unsubscribe;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service // IMPORTANT: Tells Spring to manage this bean
public class UnsubscribeServiceImpl implements UnsubscribeService {
	
    @Autowired
    JdbcTemplate jdbcTemplate;
	
    @Override
    public boolean saveUnsubscribeData(String email, String subject, String reason) {
        boolean isSuccess = false;
        try {
            // Updated query to include the 'unsubscribe' flag
            String query = "INSERT INTO unsubscribe_log (email_id, subject, reason, unsubscribe) VALUES (?, ?, ?, ?)";
            
            // Execute the query. We pass 'true' for the unsubscribe flag.
            int rowsAffected = jdbcTemplate.update(query, email, subject, reason, true);
            
            if (rowsAffected > 0) {
                isSuccess = true;
                System.out.println("Successfully saved unsubscribe data for: " + email);
            }
            
        } catch (Exception e) {
            System.err.println("Error saving unsubscribe data: " + e.getMessage());
            e.printStackTrace();
        }
        
        return isSuccess;
    }
    
    
    @Override
    public String[] filterValidEmails(String[] emails, String subject) {
        List<String> validEmails = new ArrayList<>();
        
        if (emails == null || emails.length == 0) {
            return new String[0];
        }

        // Query checks if the email + subject exists AND unsubscribe is true
        String query = "SELECT COUNT(*) FROM unsubscribe_log WHERE email_id = ? AND subject = ? AND unsubscribe = true";

        for (String email : emails) {
            if (email == null || email.trim().isEmpty()) continue;
            
            try {
                // Check the database
                Integer count = jdbcTemplate.queryForObject(query, new Object[]{email.trim(), subject}, Integer.class);
                
                if (count == null || count == 0) {
                    // Not found in unsubscribe_log, so it is VALID
                    validEmails.add(email.trim());
                } else {
                    System.out.println("Skipping email (Unsubscribed): " + email.trim() + " for subject: " + subject);
                }
            } catch (Exception e) {
                System.err.println("DB Error checking email: " + email + ". Defaulting to valid.");
                validEmails.add(email.trim()); // If DB fails, send the email anyway so we don't miss important cargo notices
            }
        }
        
        // Convert List back to String[]
        return validEmails.toArray(new String[0]);
    }
    
    
}