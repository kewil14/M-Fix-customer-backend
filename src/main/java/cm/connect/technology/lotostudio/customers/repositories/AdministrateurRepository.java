package cm.connect.technology.lotostudio.customers.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import cm.connect.technology.lotostudio.customers.entities.Administrateur;
import cm.connect.technology.lotostudio.customers.entities.User;

@RepositoryRestResource(exported = false)
public interface AdministrateurRepository extends JpaRepository<Administrateur, Long>{
	Optional<Administrateur> findByUser(User user);
}
