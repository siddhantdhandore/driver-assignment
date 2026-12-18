package org.example.service;

import org.example.dto.AssignmentRequest;
import org.example.dto.AssignmentResponse;
import org.example.dto.OrderAssignmentResponse;
import org.example.dto.OrderRequest;
import org.example.model.CustomerOrder;
import org.example.repository.CustomerOrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class AssignmentApplicationService {

    private final OrderAssignmentService orderAssignmentService;
    private final CustomerOrderRepository customerOrderRepository;

    public AssignmentApplicationService(OrderAssignmentService orderAssignmentService,
                                        CustomerOrderRepository customerOrderRepository) {
        this.orderAssignmentService = orderAssignmentService;
        this.customerOrderRepository = customerOrderRepository;
    }

    @Transactional
    public AssignmentResponse createAssignment(AssignmentRequest request) {
        int[][] orderInput = request.orders()
                .stream()
                .map(order -> new int[]{order.arrivalTime(), order.deliveryTime()})
                .toArray(int[][]::new);

        UUID batchId = UUID.randomUUID();

        List<List<Integer>> driverAssignments =
                orderAssignmentService.assignOrders(orderInput, request.numberOfDrivers());

        List<CustomerOrder> customerOrders = getCustomerOrderEntity(driverAssignments, request, batchId);
        customerOrders = customerOrderRepository.saveAll(customerOrders);
        return toResponse(batchId, customerOrders, request.numberOfDrivers(), request.numberOfCustomers());
    }

    private AssignmentResponse toResponse(UUID batchId, List<CustomerOrder> customerOrders, int numberOfDrivers, int numberOfCustomers) {

        List<OrderAssignmentResponse> orders = customerOrders.stream()
                .map(order -> new OrderAssignmentResponse(
                        order.getCustomerNumber(),
                        order.getDriverNumber() == null
                                ? "No Food :-("
                                : "D" + order.getDriverNumber()
                ))
                .toList();

        return new AssignmentResponse(
                batchId,
                numberOfDrivers,
                numberOfCustomers,
                orders
        );
    }

    private List<CustomerOrder> getCustomerOrderEntity(List<List<Integer>> driverAssignments, AssignmentRequest request, UUID batchId) {
        List<CustomerOrder> customerOrders = new ArrayList<>();

        List<OrderRequest> orders = request.orders();
        for (List<Integer> driverAssignment : driverAssignments) {
            CustomerOrder customerOrder = new CustomerOrder();
            int customerIndex = driverAssignment.get(0) - 1;
            OrderRequest orderRequest = orders.get(customerIndex);

            customerOrder.setCustomerNumber(driverAssignment.get(0));
            customerOrder.setDriverNumber(driverAssignment.get(1));
            customerOrder.setArrivalTime(orderRequest.arrivalTime());
            customerOrder.setDeliveryTime(orderRequest.deliveryTime());
            customerOrder.setBatchId(batchId);

            customerOrders.add(customerOrder);
        }
        return customerOrders;
    }

//    @Transactional(readOnly = true)
//    public AssignmentResponse getAssignment(Long id) {
//        AssignmentBatch batch = batchRepository.findDetailedById(id)
//                .orElseThrow(() -> new AssignmentNotFoundException(id));
//
//        List<OrderAssignmentResponse> orderResponses = batch.getOrders().stream()
//                .map(order -> new OrderAssignmentResponse(
//                        order.getCustomerNumber(),
//                        order.getArrivalTime(),
//                        order.getDeliveryTime(),
//                        order.getDriver() == null ? null : order.getDriver().getDriverNumber(),
//                        order.getStatus()
//                ))
//                .toList();
//
//        return new AssignmentResponse(
//                batch.getId(),
//                batch.getNumberOfDrivers(),
//                batch.getCreatedAt(),
//                orderResponses
//        );
//    }
}
