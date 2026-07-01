package com.example.assetmanagementdiscoveryserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@EnableEurekaServer
@SpringBootApplication
public class AssetManagementDiscoveryServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(AssetManagementDiscoveryServerApplication.class, args);
    }

}
