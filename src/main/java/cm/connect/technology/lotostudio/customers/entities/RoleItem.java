package cm.connect.technology.lotostudio.customers.entities;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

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
@Table(name = "LOTO_ROLE_ITEM")
@JsonIgnoreProperties({"type"})
public class RoleItem implements Serializable {
	private static final long serialVersionUID 	= -5279408726470732092L;

	@Id
	@Column(nullable = false , name = "ID")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "NAME", nullable = false)
	private String name;
	
	@Column(name = "LIBELLE", nullable = false)
	private String libelle;
	
	@Column(name = "DESCRIPTION", nullable = false)
	private String description;
	
	@Column(name = "TYPE_ROLE", nullable = false)
	private String type;
	
	@Column(name = "GROUP_ROLE", nullable = false)
	private String group;

}
