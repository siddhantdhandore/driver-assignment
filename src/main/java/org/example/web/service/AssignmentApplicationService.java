package org.example.web.service;

import org.example.service.AssignmentResult;
import org.example.web.exception.AssignmentNotFoundException;
import org.example.web.model.AssignmentBatch;
import org.example.web.model.ListOrderInput;
import org.example.service.OrderAssignmentService;
import org.example.service.OrderInput;
import org.example.web.dto.AssignmentRequest;
import org.example.web.dto.AssignmentResponse;
import org.example.web.dto.OrderResponse;
import org.example.web.dto.OrderRequest;
import org.example.web.model.CustomerOrder;
import org.example.web.repository.AssignmentBatchRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
public class AssignmentApplicationService {

    private final OrderAssignmentService orderAssignmentService;
    private final AssignmentBatchRepository assignmentBatchRepository;

    public AssignmentApplicationService(OrderAssignmentService orderAssignmentService,
                                        AssignmentBatchRepository assignmentBatchRepository) {
        this.orderAssignmentService = orderAssignmentService;
        this.assignmentBatchRepository = assignmentBatchRepository;
    }

    @Transactional
    public AssignmentResponse createAssignment(AssignmentRequest assignmentRequest) {

        UUID batchId = UUID.randomUUID();

        OrderInput orderInput = new ListOrderInput(assignmentRequest.orders());
        List<AssignmentResult> driverAssignments =
                orderAssignmentService.assignOrders(orderInput, assignmentRequest.numberOfDrivers());
        AssignmentBatch batch = new AssignmentBatch(
                batchId,
                assignmentRequest.numberOfDrivers(),
                driverAssignments.size()
        );
        for (AssignmentResult result : driverAssignments) {
            OrderRequest orderRequest = assignmentRequest.orders().get(result.customerNumber() - 1);

            CustomerOrder customerOrder = new CustomerOrder();
            customerOrder.setCustomerNumber(result.customerNumber());
            customerOrder.setDriverNumber(result.driverNumber());
            customerOrder.setArrivalTime(orderRequest.arrivalTime());
            customerOrder.setDeliveryTime(orderRequest.deliveryTime());
            customerOrder.setAssignmentStatus(result.status());

            batch.addOrder(customerOrder);
        }
        AssignmentBatch savedBatch = assignmentBatchRepository.save(batch);
        return toResponse(savedBatch);
    }

    @Transactional(readOnly = true)
    public List<AssignmentResponse> getAllAssignments() {
        return assignmentBatchRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public AssignmentResponse getAssignmentById(UUID batchId) {
        AssignmentBatch assignmentBatch = assignmentBatchRepository.findByBatchId(batchId)
                .orElseThrow(() -> new AssignmentNotFoundException(batchId));
        return toResponse(assignmentBatch);
    }

    private AssignmentResponse toResponse(AssignmentBatch batch) {
        List<OrderResponse> orders = batch.getOrders().stream()
                .map(order -> new OrderResponse(
                        "C" + order.getCustomerNumber(),
                        order.getDriverNumber() == null
                                ? "No Food :-("
                                : "D" + order.getDriverNumber(),
                        order.getArrivalTime(),
                        order.getDeliveryTime(),
                        order.getAssignmentStatus()
                ))
                .toList();

        return new AssignmentResponse(
                batch.getBatchId(),
                batch.getNumberOfDrivers(),
                batch.getNumberOfCustomers(),
                orders
        );
    }





}
