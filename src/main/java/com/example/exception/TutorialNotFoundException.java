package com.example.exception;

/**
 * Custom exception for handling cases when a tutorial is not found.
 */
public class TutorialNotFoundException extends Exception {

    // Constructor with a message
    public TutorialNotFoundException(String message) {
        super(message);
    }
}
