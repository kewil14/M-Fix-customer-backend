package cm.connect.technology.lotostudio.customers.dto;

import java.io.Serializable;

import cm.connect.technology.lotostudio.customers.entities.SaasUser;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class SaasDto implements Serializable{
	private static final long serialVersionUID = 1L;

	private SaasUser saasUser;

	private InstanceSaas instanceSaas;

}
