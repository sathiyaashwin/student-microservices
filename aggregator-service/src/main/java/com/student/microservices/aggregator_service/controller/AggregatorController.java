package com.student.microservices.aggregator_service.controller;

import com.student.microservices.aggregator_service.service.AggregatorService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/common")
public class AggregatorController {

    private final AggregatorService aggregatorService;

    public AggregatorController(AggregatorService aggregatorService) {
        this.aggregatorService = aggregatorService;
    }

    @GetMapping("/allDetails")
    public Map<String, Object> getAllDetails() {
        return aggregatorService.getAllDetails();
    }

    @GetMapping("/specificStudentAllData/{id}")
    public Map<String,Object> getSpecificStudentAllData(@PathVariable("id") Long id){
        return aggregatorService.getSpecificStudentDetails(id);
    }
}
