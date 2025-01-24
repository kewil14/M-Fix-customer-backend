package cm.connect.technology.lotostudio.customers.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import cm.connect.technology.lotostudio.customers.entities.User;
import cm.connect.technology.lotostudio.customers.enums.MessageEnum;
import cm.connect.technology.lotostudio.customers.exceptions.DAOException;
import cm.connect.technology.lotostudio.customers.exceptions.FormValidationException;
import cm.connect.technology.lotostudio.customers.repositories.UserRepository;
import cm.connect.technology.lotostudio.customers.service.UserIService;
import jakarta.persistence.NoResultException;

@Service
public class UserService implements UserIService {

	@Autowired
	private UserRepository repository;
	
	@Autowired
	private BCryptPasswordEncoder bCryptPasswordEncoder;
	
	@Override
	public List<User> getAll() throws DAOException {
		try {
			return repository.findAll();
		}catch (NoResultException e) {
			return new ArrayList<User>();
		}catch (DAOException e) {
			throw new DAOException(e.getMessage());
		}
	}

	@Override
	public void add(User entity) throws DAOException {
		try {
			String password = bCryptPasswordEncoder.encode(entity.getPassword());
			entity.setPassword(password);
			repository.save(entity);
		}catch (DAOException e) {
			throw new DAOException(e.getMessage());
		}catch (NullPointerException e) {
			throw new DAOException(e.getMessage());
		}
	}

	@Override
	public void update(User entity) throws DAOException {
		if( find(entity.getId()) !=null) {
			try {
				repository.save(entity);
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
			User ctr = find(id);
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
	public User find(Long id) throws DAOException {
		if(id ==null) {
			throw new DAOException(MessageEnum.ERROR_NOT_FOUND_OBJET);
		}else {
			try {
				Optional<User> user= repository.findById(id);
				return user.get();
			} catch (DAOException e) {
				throw new DAOException(e.getMessage());
			}catch (NoSuchElementException e) {
				return null;
			}
		}
	}

	@Override
	public void saveAll(Iterable<User> iterable) throws DAOException {
		try {
			repository.saveAll(iterable);
		} catch (DAOException e) {
			throw new DAOException(e.getMessage());
		}
	}

	public User findUser(Long id) throws FormValidationException{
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
	public User findId(Long id) throws FormValidationException {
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
	
	public User findUsername(String str) throws FormValidationException{
		if(str != null) {
			if(findByUsername(str) != null) {
				return findByUsername(str);
			} else {
				throw new FormValidationException(MessageEnum.ERROR_NOT_FOUND_OBJET);
			}
		} else {
			throw new FormValidationException(MessageEnum.DAO_EXCEPTION);
		}
	}

	@Override
	public User findByUsername(String str) {
		try {
			return repository.findByUsername(str);
		}catch (NoResultException e) {
			return null;
		}catch (DAOException e) {
			throw new DAOException(e.getMessage());
		}
	}
	
	@Override
	public void activeAccount(User user) throws FormValidationException{
		if( find(user.getId()) !=null) {
			try {
				if(user.isValid()) throw new FormValidationException("errors.user.account-already-activated");
				String password = bCryptPasswordEncoder.encode(user.getPassword());
				user.setPassword(password);
				user.setValid(true);
				repository.save(user);
			}catch (DAOException e) {
				throw new DAOException(e.getMessage());
			}
		}else {
			throw new DAOException(MessageEnum.ERROR_NOT_FOUND_OBJET) ;
		}
	}




}
