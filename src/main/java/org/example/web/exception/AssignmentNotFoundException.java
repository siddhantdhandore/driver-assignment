package org.example.web.exception;

import java.util.UUID;

public class AssignmentNotFoundException extends RuntimeException {

    public AssignmentNotFoundException(UUID id) {
        super("Assignment batch not found: " + id);
    }
}
