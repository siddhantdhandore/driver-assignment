package org.example.controller;


import org.example.dto.AssignmentRequest;
import org.example.dto.AssignmentResponse;
import org.example.service.AssignmentApplicationService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

//    // Retrieve an existing assignment
//    @GetMapping("/{id}")
//    public ResponseEntity<AssignmentResponse> getAssignment(
//            @PathVariable Long id
//    ) {
//
//        AssignmentResponse response =
//                assignmentService.getAssignment(id);
//
//        return ResponseEntity.ok(response);
//    }
}