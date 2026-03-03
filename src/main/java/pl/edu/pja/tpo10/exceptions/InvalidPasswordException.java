package pl.edu.pja.tpo10.exceptions;

public class InvalidPasswordException extends RuntimeException {
    public InvalidPasswordException() {
        super("Invalid password provided");
    }
} 