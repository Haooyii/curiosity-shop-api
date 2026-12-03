package com.joyfe.curiosityshop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class CuriosityShopApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(CuriosityShopApiApplication.class, args);
    }

}
