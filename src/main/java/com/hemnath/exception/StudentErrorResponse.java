package com.hemnath.exception;

import java.time.LocalDate;

public class StudentErrorResponse {
	private int status;
	private String message;
	private LocalDate timeStamp;

	public StudentErrorResponse() {
		super();
	}
	
	public StudentErrorResponse(int status, String message, LocalDate timeStamp) {
		this.status = status;
		this.message = message;
		this.timeStamp = timeStamp;
	}
	
	public int getStatus() {
		return status;
	}
	
	public void setStatus(int status) {
		this.status = status;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public LocalDate getTimeStamp() {
		return timeStamp;
	}
	public void setTimeStamp(LocalDate timeStamp) {
		this.timeStamp = timeStamp;
	}
		
}
