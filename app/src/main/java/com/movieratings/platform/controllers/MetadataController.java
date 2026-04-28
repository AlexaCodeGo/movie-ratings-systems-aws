package com.movieratings.platform.controllers;

import com.movieratings.platform.services.EC2MetadataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class MetadataController {

    @Autowired
    private EC2MetadataService metadataService;

    @GetMapping("/v2/metadata")
    public Map<String, String> getMetadata() {
        Map<String, String> metadata = new HashMap<>();
        metadata.put("aws_instance_id", metadataService.getInstanceId());
        metadata.put("aws_availability_zone_id", metadataService.getAvailabilityZoneId());
        return metadata;
    }
}