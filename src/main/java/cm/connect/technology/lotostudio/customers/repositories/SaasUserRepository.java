package cm.connect.technology.lotostudio.customers.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import cm.connect.technology.lotostudio.customers.entities.SaasUser;
import cm.connect.technology.lotostudio.customers.entities.User;

@RepositoryRestResource(exported = false)
public interface SaasUserRepository extends JpaRepository<SaasUser, Long>{
	List<SaasUser> findByIdEspaceSaas(Long idEspaceSaas);
	Optional<SaasUser> findByUser(User user);
}
