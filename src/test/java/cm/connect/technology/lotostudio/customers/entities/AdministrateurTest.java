package cm.connect.technology.lotostudio.customers.entities;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

import cm.connect.technology.lotostudio.customers.entities.Administrateur;
import cm.connect.technology.lotostudio.customers.util.TestUtil;

class AdministrateurTest {

	@Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Administrateur.class);
        Administrateur administrateur1 = new Administrateur();
        administrateur1.setId(1L);
        Administrateur administrateur2 = new Administrateur();
        administrateur2.setId(administrateur1.getId());
        assertEquals(administrateur1, administrateur2);
       // assertThat(administrateur1).isEqualTo(administrateur2);
        administrateur2.setId(2L);
        assertThat(administrateur1).isNotEqualTo(administrateur2);
        administrateur1.setId(null);
       // assertThat(administrateur1).isNotEqualTo(administrateur2);
        
        assertNotEquals(administrateur1, administrateur2);
    }
	

}
