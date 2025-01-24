package cm.connect.technology.lotostudio.customers.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import cm.connect.technology.lotostudio.customers.entities.Customer;

@RepositoryRestResource(exported = false)
public interface CustomerRepository extends JpaRepository<Customer, Long>{
	List<Customer> findByFirstnameContains(String firstname);
	List<Customer> findByLastnameContains(String lastname);
}
