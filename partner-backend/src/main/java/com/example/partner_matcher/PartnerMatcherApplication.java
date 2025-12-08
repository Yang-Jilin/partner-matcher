package com.example.partner_matcher;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.partner_matcher.mapper")
public class PartnerMatcherApplication {

    public static void main(String[] args) {
//        System.setProperty("spring.profiles.active", "prod");
        SpringApplication.run(PartnerMatcherApplication.class, args);
    }

}