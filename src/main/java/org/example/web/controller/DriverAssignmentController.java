package org.example.web.controller;


import org.example.web.dto.AssignmentRequest;
import org.example.web.dto.AssignmentResponse;
import org.example.web.service.AssignmentApplicationService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/assignments")
public class DriverAssignmentController {

    private final AssignmentApplicationService assignmentApplicationService;

    public DriverAssignmentController(AssignmentApplicationService assignmentApplicationService) {
        this.assignmentApplicationService = assignmentApplicationService;
    }

    // Create a new assignment
    @PostMapping
    public ResponseEntity<AssignmentResponse> createAssignment(@Valid @RequestBody AssignmentRequest request) {

        AssignmentResponse response = assignmentApplicationService.createAssignment(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // Retrieve all assignments
    @GetMapping()
    public ResponseEntity<List<AssignmentResponse>> getAllAssignments() {

        List<AssignmentResponse> response = assignmentApplicationService.getAllAssignments();

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    // Retrieve assignment by batchId
    @GetMapping("/{batchId}")
    public ResponseEntity<AssignmentResponse> getAllAssignments(@PathVariable UUID batchId) {

        AssignmentResponse response = assignmentApplicationService.getAssignmentById(batchId);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}