package cm.connect.technology.lotostudio.customers.entities;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
@Entity 
@Builder
@Table(name = "LOTO_USER")
@JsonIgnoreProperties({"role"})
public class User implements Serializable{
	private static final long serialVersionUID = 1L;

	@Id
	@Column(nullable = false , name = "ID")
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;

	@Column(unique=true, name="USERNAME" , nullable = false , length = 400)
	private String username;
	
	@Column(name="PASSWORD" , nullable = false , length = 400)
	private String password;
	
	@Column(name="TYPE_USER" , nullable = true)
	private String type;
	
	@Column(name="IS_VALID" , nullable = false , columnDefinition = "boolean default true")
	private boolean isValid;
	
	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name="CUSTOMER")
	private Customer customer;
	
	@ManyToOne(cascade = CascadeType.DETACH)
	@JoinColumn(name="ROLE_USER")
	private Role role;
}
