package cm.connect.technology.lotostudio.customers.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import cm.connect.technology.lotostudio.customers.entities.Administrateur;
import cm.connect.technology.lotostudio.customers.entities.User;
import cm.connect.technology.lotostudio.customers.enums.MessageEnum;
import cm.connect.technology.lotostudio.customers.exceptions.DAOException;
import cm.connect.technology.lotostudio.customers.exceptions.FormValidationException;
import cm.connect.technology.lotostudio.customers.repositories.AdministrateurRepository;
import cm.connect.technology.lotostudio.customers.service.AdministrateurIService;
import jakarta.persistence.NoResultException;

@Service
public class AdministrateurService implements AdministrateurIService{
	
	@Autowired
	private AdministrateurRepository repository;
	@Autowired
	private BCryptPasswordEncoder bCryptPasswordEncoder;
	@Override
	public List<Administrateur> getAll() throws DAOException {
		try {
			return repository.findAll();
		}catch (NoResultException e) {
			return new ArrayList<Administrateur>();
		}catch (DAOException e) {
			throw new DAOException(e.getMessage());
		}
	}

	@Override
	public void add(Administrateur ctr) throws DAOException {
		try {
			String password = bCryptPasswordEncoder.encode(ctr.getUser().getPassword());
			ctr.getUser().setPassword(password);
			repository.save(ctr);
		}catch (DAOException e) {
			throw new DAOException(e.getMessage());
		}
	}

	@Override
	public void update(Administrateur ctr) throws DAOException {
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
			Administrateur ctr = find(id);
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
	public Administrateur find(Long id) throws DAOException{
		if(id ==null || id == 0) {
			throw new DAOException(MessageEnum.ERROR_NOT_FOUND_OBJET);
		}else {
			try {
				Optional<Administrateur> customer = repository.findById(id);
				return customer.get();
			} catch (DAOException e) {
				throw new DAOException(e.getMessage());
			}catch (NoSuchElementException e) {
				return null;
			}
		}
	}
	
	@Override
	public void saveAll(Iterable<Administrateur> iterable) throws DAOException {
		try {
			repository.saveAll(iterable);
		} catch (DAOException e) {
			throw new DAOException(e.getMessage());
		}
	}
	
	@Override
	public Administrateur findId(Long id) throws FormValidationException {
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

	@Override
	public Administrateur findByUser(User user) {
		try {
			return repository.findByUser(user).get();
		} catch (DAOException e) {
			throw new DAOException(e.getMessage());
		}catch (NoSuchElementException e) {
			return null;
		}
	}
}
