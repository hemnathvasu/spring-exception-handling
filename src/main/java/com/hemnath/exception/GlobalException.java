package com.hemnath.exception;

import java.time.LocalDate;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;

@ControllerAdvice
public class GlobalException {
	@ExceptionHandler
	public ResponseEntity<StudentErrorResponse> handleNotException(StudentNotFoundException exception) {

	    StudentErrorResponse error = new StudentErrorResponse(
	            HttpStatus.NOT_FOUND.value(),   // <- use .value()
	            exception.getMessage(),
	            LocalDate.now()
	    );

	    return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler
	public ResponseEntity<StudendExistResponse> handleNotException(StudentAlreadyExistException exception) {

		StudendExistResponse error = new StudendExistResponse(	           
	            exception.getMessage(),
	            exception.getExistingStudent()
	    );

	    return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
	}
}
