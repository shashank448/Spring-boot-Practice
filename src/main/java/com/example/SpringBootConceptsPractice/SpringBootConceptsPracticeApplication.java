package com.example.SpringBootConceptsPractice;

import com.example.SpringBootConceptsPractice.JWT.JwtUtil;
import com.example.SpringBootConceptsPractice.SpringData.transactions.NumberUtil;
import org.apache.catalina.core.ApplicationContext;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;

@SpringBootApplication
public class SpringBootConceptsPracticeApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext ctx = SpringApplication.run(SpringBootConceptsPracticeApplication.class, args);

		// Need to call transfer method from here to test transaction management

//		((NumberUtil)ctx.getBean("numberUtil")).transfer(2, 1L, 2L );

//		for(String bean : ctx.getBeanDefinitionNames()){
//			Object o = ctx.getBean(bean);
//			if(o instanceof UserDetailsService){
//				System.out.println(o.getClass().getName());
//				InMemoryUserDetailsManager m = (InMemoryUserDetailsManager) o;
//				UserDetails userDetails = m.loadUserByUsername("vivek");
//				System.out.println(userDetails.getPassword());
//				for (GrantedAuthority authority : userDetails.getAuthorities()) {
//					System.out.println(authority.getAuthority());
//				}
//			}
//		}
//
//		JwtUtil j = (JwtUtil) ctx.getBean("jwtUtil");
//		String token = j.generateToken("shashanksahu1997@gmail.com");
//		System.out.println("Token: " + token);

	}
}
