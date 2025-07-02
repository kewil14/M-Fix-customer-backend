package cm.connect.technology.lotostudio.customers;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
//import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
//@EnableFeignClients(basePackages = "cm.connect.technology.lotostudio.customers.feignclients")
public class MfixServiceCustomersApplication {

	public static void main(String[] args) {
		SpringApplication.run(MfixServiceCustomersApplication.class, args);
	}
	
	@Bean
	BCryptPasswordEncoder getBCryptPasswordEncoder() {
		return new BCryptPasswordEncoder();
	}

}
