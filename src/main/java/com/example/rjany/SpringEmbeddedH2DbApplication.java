package com.example.rjany;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

import com.invenza.eoms.util.JwtUtil;





@SpringBootApplication
@ComponentScan(basePackages = {"com.example.rjany", "com.invenza.eoms.util","com.invenza.eoms.config"}) // Example

public class SpringEmbeddedH2DbApplication {

	 private static String secret_key = "J@!gt*K";
	public static void main(String[] args) {
		SpringApplication.run(SpringEmbeddedH2DbApplication.class, args);
		String token= JwtUtil.generateToken("Token1", secret_key);
		System.out.println("------------------------TOKEN----------------------------------------------------");
		System.out.println(token);
	}

}
