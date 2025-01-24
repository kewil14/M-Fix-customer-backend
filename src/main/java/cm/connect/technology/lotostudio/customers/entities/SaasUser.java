package cm.connect.technology.lotostudio.customers.entities;

import java.io.Serializable;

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
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Entity 
@Table(name = "SAAS_USER")
public class SaasUser implements Serializable{
	private static final long serialVersionUID = 1L;

	@Id
	@Column(nullable = false , name = "ID")
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name="LOTO_USER")
	private User user;
	
	@Column(nullable = false, name = "ID_ESPACE_SAAS")
	private Long idEspaceSaas;
	
}
