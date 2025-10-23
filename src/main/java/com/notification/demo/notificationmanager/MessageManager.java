package com.notification.demo.notificationmanager;

import java.util.Objects;
import com.notification.demo.service.SMSSender;
import org.springframework.stereotype.Service;
import com.notification.demo.modal.Message;
import com.notification.demo.service.EmailSender;
import com.notification.demo.service.IMessageSender;

/**
 * Message manager used to send the message
 * 
 * @author shashwat
 */

@Service
public class MessageManager {

	private IMessageSender msgSensder;

	public MessageManager(IMessageSender msgSensder) {
		super();
		this.setMsgSensder(msgSensder);
		System.out.println(this.msgSensder);
	}

	public void sendMessage(String type, Message message) {
		if (Objects.nonNull(type)) {
			switch (type) {
			case "email":
				this.msgSensder = new EmailSender();
				break;
			default:
				break;
			}
		}
		msgSensder.sendMessage(message);
	}

	public IMessageSender getMsgSensder() {
		return msgSensder;
	}

	public void setMsgSensder(IMessageSender msgSensder) {
		this.msgSensder = msgSensder;
	}

}
