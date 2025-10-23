package com.notification.demo.modal;

/**
 * This is modal class for Message.<br>
 * This represent S from SOLID Principals.
 * 
 * @author shashwat
 */
public class Message {
	private String message;
	private String contact;

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getContact() {
		return contact;
	}

	public void setContact(String contact) {
		this.contact = contact;
	}

}
