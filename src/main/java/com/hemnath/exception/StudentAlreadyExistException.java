package com.hemnath.exception;

public class StudentAlreadyExistException extends RuntimeException {

    private Student existingStudent; // <-- name matters

    public StudentAlreadyExistException(String message, Student existingStudent) {
        super(message);
        this.existingStudent = existingStudent;
    }

    public Student getExistingStudent() {
        return existingStudent;
    }
}
