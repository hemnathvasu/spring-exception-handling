package com.hemnath.exception;

public class StudendExistResponse {
	
	private String message;
    private Student existingStudent;

    public StudendExistResponse() {}

    public StudendExistResponse(String message, Student existingStudent) {
        this.message = message;
        this.existingStudent = existingStudent;
    }

    public String getMessage() { 
    		return message; 
    	}
    public void setMessage(String message) { 
    		this.message = message; 
    	}

    public Student getExistingStudent() { 
    		return existingStudent; 
    	}
    public void setExistingStudent(Student existingStudent) { 
    		this.existingStudent = existingStudent; 
    	}
	
}
