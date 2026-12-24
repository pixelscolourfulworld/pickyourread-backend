package de.htw_berlin.pickyourread.exceptions;

public class CustomEntryException extends RuntimeException{
    public CustomEntryException(String errorMessage) {
        super(errorMessage);
    }
}
    