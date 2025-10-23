package com.notification.demo.service;

import com.notification.demo.modal.Message;

/**
 * Interface for Message Sending via different mediums
 * 
 * @author shashwat
 */
public interface IMessageSender {
	/**
	 * Declaration for send message
	 * 
	 * @param message
	 */
	public void sendMessage(Message message);
}
