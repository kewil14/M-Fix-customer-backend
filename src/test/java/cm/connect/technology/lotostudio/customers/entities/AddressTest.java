package cm.connect.technology.lotostudio.customers.entities;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

public class AddressTest {
	
	@Test
 void equalsVerifier() throws Exception{
		
		
	 // TestUtil.equalsVerifier(Address.class);
	 Address address1 = new Address();
     address1.setId(1L);
     address1.setEmail("cyankam@gmail.com");
     Address address2 = new Address();
     address2.setId(address1.getId());
     address2.setEmail("cyankam@gmail.com");
     
     
     assertThat(address1).isEqualTo(address2);
     address2.setId(2L);
     assertThat(address1).isNotEqualTo(address2);
     address1.setId(null);
     assertThat(address1).isNotEqualTo(address2);
     
     assertThat(address1.getEmail()).isEqualTo(address2.getEmail());
 }
}
