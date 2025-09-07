package com.student.microservices.aggregator_service.service;

import java.util.Map;

public interface AggregatorService {

    public Map<String, Object> getAllDetails();

    public Map<String,Object> getSpecificStudentDetails(Long id);
}
