package com.notification.demo.service;

import org.springframework.stereotype.Component;

import com.notification.demo.modal.Message;

/**
 * Concrete class for Email Sender
 * 
 * @author shashwat
 */
@Component
public class EmailSender implements IMessageSender {

	@Override
	public void sendMessage(Message message) {
		// TODO Auto-generated method stub
		String email = message.getContact();
		System.out.println("Sending Message :: " + message.getMessage() + " :: to Email :: " + email);
	}

}
