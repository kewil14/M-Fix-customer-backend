package cm.connect.technology.lotostudio.customers.models;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

import cm.connect.technology.lotostudio.customers.entities.RoleItem;
import cm.connect.technology.lotostudio.customers.util.TestUtil;

class RoleItemTest {

	@Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(RoleItem.class);
        RoleItem roleItem1 = new RoleItem();
        roleItem1.setId(1L);
        RoleItem roleItem2 = new RoleItem();
        roleItem2.setId(roleItem1.getId());
        assertThat(roleItem1).isEqualTo(roleItem2);
        roleItem2.setId(2L);
        assertThat(roleItem1).isNotEqualTo(roleItem2);
        roleItem1.setId(null);
        assertThat(roleItem1).isNotEqualTo(roleItem2);
    }

}
