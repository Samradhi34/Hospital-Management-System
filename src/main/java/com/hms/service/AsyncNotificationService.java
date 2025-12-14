package com.hms.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

//notification after appointment booking

@Service
@RequiredArgsConstructor
public class AsyncNotificationService {

	/**
	 * Because of @Async, this method will run in another thread (like hms-async-1),
	 * not in the main request thread.
	 * 
	 */

	// fire-and-forget async -  // runs in a separate thread
	@Async
	public void sendAppointmentEmail(String email, String message) {
		try {
			Thread.sleep(3000); // 3 second
			System.out.println("Email sent to " + email + " : " + message);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			throw new RuntimeException("Email sending failed "+e);
		}
	}
}
