package cm.connect.technology.lotostudio.customers.service;

import cm.connect.technology.lotostudio.customers.entities.Role;

import java.util.List;

public interface RoleIService extends ICrudService<Role, Long> {
	List<Role> findByNameAndType(String name, String type);

    Role findByName(String name);

    List<Role> findByType(String type);
	List<Role> findByIdReference(Long idReference);
	List<Role> findByIdReferenceAndName(Long idReference, String name);
}
