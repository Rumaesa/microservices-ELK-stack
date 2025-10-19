package com.spring.boot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

import lombok.extern.slf4j.Slf4j;

@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
@Slf4j
public class ShoppingServiceConsumerFeignClientApplication {

	public static void main(String[] args) {
		log.debug("Start of Shopping service main(-) method..");
		SpringApplication.run(ShoppingServiceConsumerFeignClientApplication.class, args);
		log.debug("End of Shopping service main(-) method..");
	}

}
