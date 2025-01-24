package cm.connect.technology.lotostudio.customers.service;

import java.util.List;

import cm.connect.technology.lotostudio.customers.entities.Customer;
import cm.connect.technology.lotostudio.customers.exceptions.DAOException;

public interface CustomerIService extends ICrudService<Customer, Long>{
	List<Customer> findByFirstname(String firstname)throws DAOException;
	List<Customer> findByLastname(String lastname)throws DAOException;
}
