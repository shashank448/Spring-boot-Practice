package com.example.SpringBootConceptsPractice;

import com.example.SpringBootConceptsPractice.JWT.JwtUtil;
import com.example.SpringBootConceptsPractice.SpringData.transactions.NumberUtil;
import org.apache.catalina.core.ApplicationContext;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class SpringBootConceptsPracticeApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext ctx = SpringApplication.run(SpringBootConceptsPracticeApplication.class, args);

		// Need to call transfer method from here to test transaction management

//		((NumberUtil)ctx.getBean("numberUtil")).transfer(2, 1L, 2L );

		JwtUtil j = (JwtUtil) ctx.getBean("jwtUtil");
		String token = j.generateToken("shashanksahu1997@gmail.com");
		System.out.println("Token: " + token);

	}

}
