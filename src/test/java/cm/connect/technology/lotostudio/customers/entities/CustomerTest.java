package cm.connect.technology.lotostudio.customers.entities;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

public class CustomerTest {

	@Test
	void existVerifier() throws Exception{
		
		Customer customer1 = new Customer();
		customer1.setId(1L);
		customer1.setFirstname("Alima");
		customer1.setLastname("");
		
		assertThat(customer1.getId()).isNotEqualTo(null);
		assertThat(customer1.getLastname()).isNotEqualTo(null);
		
		Customer customer2 = new Customer();
		customer2.setId(1L);
		customer2 .setFirstname("Alima");
		customer2.setLastname("");
		assertThat(customer1).isEqualTo(customer2);
		
	}	
}
