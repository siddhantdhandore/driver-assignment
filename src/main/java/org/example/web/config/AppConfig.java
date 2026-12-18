package org.example.web.config;

import org.example.service.OrderAssignmentService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public OrderAssignmentService orderAssignmentService(){
        return new OrderAssignmentService();
    }
}
