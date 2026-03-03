package pl.edu.pja.tpo10.exceptions;

public class LinkNotFoundException extends RuntimeException {
    public LinkNotFoundException(String id) {
        super("Link not found with id: " + id);
    }
} 