package cm.connect.technology.lotostudio.customers.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import cm.connect.technology.lotostudio.customers.entities.User;

@RepositoryRestResource(exported = false)
public interface UserRepository extends JpaRepository<User, Long>{
	User findByUsername(String str);
}
