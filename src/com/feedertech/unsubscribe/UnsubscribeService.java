package com.feedertech.unsubscribe;

public interface UnsubscribeService {
	
    boolean saveUnsubscribeData(String email, String subject, String reason);

    String[] filterValidEmails(String[] emails, String subject);

}
