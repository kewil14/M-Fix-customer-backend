package cm.connect.technology.lotostudio.customers.entities;

import java.io.Serializable;
import java.util.Date;

import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor 
@ToString
@Entity
@Table(name = "CUSTOMER")
public class Customer implements Serializable {
	private static final long serialVersionUID 	= -5279408726470732092L;
	
	@Id
	@Column(nullable = false , name = "ID")
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;

	@Column(name = "FIRSTNAME", length = 400)
	private String firstname;

	@Column(name = "LASTNAME", length = 400)
	private String lastname;
	
	@Column(name = "SEXE", length = 400, nullable = true)
	private String sexe;
	 
	@Column(name = "IMAGE", length = 400, nullable = true)
	private String image;
	
	@Temporal(TemporalType.TIMESTAMP)
	@Column(nullable = true , name = "DATE", columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
	private Date date;

	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name="ADDRESS")
	private Address address;
}