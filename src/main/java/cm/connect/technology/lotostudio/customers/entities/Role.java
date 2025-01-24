package cm.connect.technology.lotostudio.customers.entities;

import java.io.Serializable;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Entity
@Table(name = "LOTO_ROLE")
@JsonIgnoreProperties({"idReference", "type"})
public class Role implements Serializable {
	private static final long serialVersionUID 	= -5279408726470732092L;

	@Id
	@Column(nullable = false , name = "ID")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "NAME", nullable = false)
	private String name;
	
	@Column(name = "DESCRIPTION", nullable = false)
	private String description;
	
	// create by user_admin or create by user_saas
	@Column(name = "TYPE_ROLE", nullable = false)
	private String type;
	
	@Column(name = "ID_REFERENCE", nullable = true)
	private Long idReference;
	
	@ManyToMany(cascade = CascadeType.DETACH)
	@JoinTable(name = "ROLE_AUTHORISATION")
	private List<RoleItem> roles;
}
