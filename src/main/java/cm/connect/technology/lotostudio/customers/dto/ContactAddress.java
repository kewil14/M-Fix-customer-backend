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
public class ContactAddress implements Serializable {
    private static final long serialVersionUID = 240346251536466203L;

    private Long id;

    private String city;

    private String state;

    private String street;

    private String zipCode;

    private String email;

    private String phone1;

    private String phone2;
}
