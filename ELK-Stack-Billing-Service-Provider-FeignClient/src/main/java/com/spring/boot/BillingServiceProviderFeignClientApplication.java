package com.spring.boot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

import lombok.extern.slf4j.Slf4j;

@SpringBootApplication
@EnableDiscoveryClient
@Slf4j
public class BillingServiceProviderFeignClientApplication {

	public static void main(String[] args) {
		log.debug("Start of main(-) method..");
		SpringApplication.run(BillingServiceProviderFeignClientApplication.class, args);
		log.debug("End of main(-) metohd..");
	}

}
