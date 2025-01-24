package cm.connect.technology.lotostudio.customers.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serializable;
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class InstanceConfig implements Serializable {

    private static final long serialVersionUID = 7874377746827508008L;

    private Long id;

    private String logo;
}
