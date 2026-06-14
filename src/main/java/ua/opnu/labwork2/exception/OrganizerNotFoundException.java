package ua.opnu.labwork2.exception;

public class OrganizerNotFoundException
        extends RuntimeException {

    public OrganizerNotFoundException(Long id) {

        super("Organizer with id " + id + " not found");
    }
}