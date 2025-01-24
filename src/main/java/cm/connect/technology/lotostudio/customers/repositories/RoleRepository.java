package cm.connect.technology.lotostudio.customers.repositories;

import cm.connect.technology.lotostudio.customers.entities.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.List;

@RepositoryRestResource(exported = false)
public interface RoleRepository extends JpaRepository<Role, Long>{
	List<Role> findByNameAndType(String name, String type);
	List<Role> findByType(String type);
	List<Role> findByIdReference(Long idReference);
	List<Role> findByIdReferenceAndName(Long idReference, String name);
	Role findByName(String name);
}
