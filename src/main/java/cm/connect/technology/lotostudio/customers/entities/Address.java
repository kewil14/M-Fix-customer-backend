package cm.connect.technology.lotostudio.customers.entities;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
@Entity
@Table(name = "ADDRESS")
public class Address implements Serializable{
	private static final long serialVersionUID = 1L;
	
	@Id
	@Column(nullable = false , name = "ID")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(length = 400, name = "CITY" , nullable = true)
	private String city;
	
	@Column(length = 200, name = "STATE", nullable = true)
	private String state;
	
	@Column(length = 400 , name = "STREET", nullable = true)
	private String street;
	
	@Column(name = "ZIP_CODE" , length = 400, nullable = true)
	private String zipCode;
	
	@Column(name="EMAIL" , length = 400, nullable = true)
	private String email;
	
	@Column(name = "PHONE1", length = 400, nullable = true)
	private String phone1;
	
	@Column(name = "PHONE2", length = 400, nullable = true)
	private String phone2;
}
