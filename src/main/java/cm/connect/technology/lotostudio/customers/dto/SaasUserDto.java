package cm.connect.technology.lotostudio.customers.dto;

import cm.connect.technology.lotostudio.customers.entities.User;
import lombok.*;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class SaasUserDto implements Serializable {
    private static final long serialVersionUID = 1L;

    private long id;
    private User user;
    private Long idEspaceSaas;
    private InstanceSaas instanceSaas;
}
