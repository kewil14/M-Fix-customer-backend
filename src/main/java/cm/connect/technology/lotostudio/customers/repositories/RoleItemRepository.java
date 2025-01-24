package cm.connect.technology.lotostudio.customers.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import cm.connect.technology.lotostudio.customers.entities.RoleItem;

@RepositoryRestResource(exported = false)
public interface RoleItemRepository extends JpaRepository<RoleItem, Long>{
	RoleItem findByName(String name);
	List<RoleItem> findByType(String type);
	List<RoleItem> findByLibelleAndGroup(String libelle, String group);
	List<RoleItem> findByGroup(String group);
	
}
