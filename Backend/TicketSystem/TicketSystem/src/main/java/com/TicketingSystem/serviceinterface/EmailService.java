package com.TicketingSystem.serviceinterface;

public interface EmailService {
	void sendTicketNotification(String to, String subject, String body);

}
