package cm.connect.technology.lotostudio.customers.entities;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

public class RoleTest {

	@Test
	void equalsVerifier() throws Exception{
		Role role1= new Role();
		role1.setId(1l);
		role1.setName("admin");
		Role role2 = new Role();
		role2.setId(2l);
		role2.setName("controleur");
		
		assertThat(role1).isNotEqualTo(role2);
		
	}
}
