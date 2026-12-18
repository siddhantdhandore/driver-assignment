package org.example.web.repository;


import org.example.web.model.AssignmentBatch;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface AssignmentBatchRepository extends JpaRepository<AssignmentBatch, UUID> {

    @Override
    @EntityGraph(attributePaths = "orders")
    List<AssignmentBatch> findAll();

    @EntityGraph(attributePaths = "orders")
    Optional<AssignmentBatch> findByBatchId(UUID batchId);
}