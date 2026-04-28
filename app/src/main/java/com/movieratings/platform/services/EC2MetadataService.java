package com.movieratings.platform.services;

import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

@Service
public class EC2MetadataService {

    private String instanceId;
    private String availabilityZoneId;

    @PostConstruct
    public void init() {
        // Get instanceID when starting the app
        instanceId = getMetadataV1("instance-id");
        availabilityZoneId = getMetadataV1("placement/availability-zone-id");
    }

    private String getMetadataV1(String path) {
        try {
            URL url = new URL("http://169.254.169.254/latest/meta-data/" + path);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setConnectTimeout(2000);

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(connection.getInputStream()));
            String line;
            StringBuilder response = new StringBuilder();
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();
            return response.toString();
        } catch (Exception e) {
            System.out.println("Fail to get: " + e.getMessage());
            // return default response
            if (path.equals("instance-id")) {
                return "i-local-development";
            } else if (path.equals("placement/availability-zone-id")) {
                return "local-az";
            }
            return "unknown";
        }
    }

    public String getInstanceId() {
        return instanceId;
    }

    public String getAvailabilityZoneId() {
        return availabilityZoneId;
    }
}