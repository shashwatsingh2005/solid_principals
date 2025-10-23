package com.notification.demo.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import com.notification.demo.modal.Message;

/**
 * This is SMS Sender class
 * @author shashwat
 */
@Component
@Primary
public class SMSSender implements IMessageSender{

	@Override
	public void sendMessage(Message message) {
		// TODO Auto-generated method stub
		String mobile = message.getContact();
		System.out.println("Sending Message :: "+message.getMessage()+" to Mobile :: "+mobile);
	}

}
