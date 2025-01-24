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
public class InstanceSaas implements Serializable {
    private static final long serialVersionUID = 1L;


    private Long id;

    private String code;

    private String status;

    private String libelle;
    
    private String description;

    private ContactAddress address;

    private InstanceConfig config;



}
