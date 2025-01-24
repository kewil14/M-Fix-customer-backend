package cm.connect.technology.lotostudio.customers.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cm.connect.technology.lotostudio.customers.entities.Customer;
import cm.connect.technology.lotostudio.customers.enums.MessageEnum;
import cm.connect.technology.lotostudio.customers.exceptions.DAOException;
import cm.connect.technology.lotostudio.customers.exceptions.FormValidationException;
import cm.connect.technology.lotostudio.customers.repositories.CustomerRepository;
import cm.connect.technology.lotostudio.customers.service.CustomerIService;
import jakarta.persistence.NoResultException;

@Service
public class CustomerService implements CustomerIService{
	
	@Autowired
	private CustomerRepository repository;
	@Override
	public List<Customer> getAll() throws DAOException {
		try {
			return repository.findAll();
		}catch (NoResultException e) {
			return new ArrayList<Customer>();
		}catch (DAOException e) {
			throw new DAOException(e.getMessage());
		}
	}

	@Override
	public void add(Customer ctr) throws DAOException {
		try {
			repository.save(ctr);
		}catch (DAOException e) {
			throw new DAOException(e.getMessage());
		}
	}

	@Override
	public void update(Customer ctr) throws DAOException {
		if( find(ctr.getId()) !=null) {
			try {
				repository.save(ctr);
			}catch (DAOException e) {
				throw new DAOException(e.getMessage());
			}
		}else {
			throw new DAOException(MessageEnum.ERROR_NOT_FOUND_OBJET) ;
		}
	}

	@Override
	public void delete(Long id) throws DAOException {
		if( find(id) !=null) {
			Customer ctr = find(id);
			try {
				repository.delete(ctr);
			}catch (DAOException e) {
				throw new DAOException(e.getMessage());
			}
		}else {
			throw new DAOException(MessageEnum.ERROR_NOT_FOUND_OBJET);
		}
	}

	@Override
	public Customer find(Long id) throws DAOException{
		if(id ==null || id == 0) {
			throw new DAOException(MessageEnum.ERROR_NOT_FOUND_OBJET);
		}else {
			try {
				Optional<Customer> customer = repository.findById(id);
				return customer.get();
			} catch (DAOException e) {
				throw new DAOException(e.getMessage());
			}catch (NoSuchElementException e) {
				return null;
			}
		}
	}
	
	@Override
	public void saveAll(Iterable<Customer> iterable) throws DAOException {
		try {
			repository.saveAll(iterable);
		} catch (DAOException e) {
			throw new DAOException(e.getMessage());
		}
	}

	@Override
	public List<Customer> findByFirstname(String firstname) throws DAOException {
		try {
			return repository.findByFirstnameContains(firstname);
		}catch (NoResultException e) {
			return new ArrayList<Customer>();
		}catch (DAOException e) {
			throw new DAOException(e.getMessage());
		}
	}

	@Override
	public List<Customer> findByLastname(String lastname) throws DAOException {
		try {
			return repository.findByLastnameContains(lastname);
		}catch (NoResultException e) {
			return new ArrayList<Customer>();
		}catch (DAOException e) {
			throw new DAOException(e.getMessage());
		}
	}

	@Override
	public Customer findId(Long id) throws FormValidationException {
		if(id != null) {
			if(find(id) != null) {
				return find(id);
			} else {
				throw new FormValidationException(MessageEnum.ERROR_NOT_FOUND_OBJET);
			}
		} else {
			throw new FormValidationException(MessageEnum.DAO_EXCEPTION);
		}
	}
}
