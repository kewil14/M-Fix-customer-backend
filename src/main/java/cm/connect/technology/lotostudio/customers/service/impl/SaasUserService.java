package cm.connect.technology.lotostudio.customers.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import cm.connect.technology.lotostudio.customers.enums.MessageEnum;
import cm.connect.technology.lotostudio.customers.entities.SaasUser;
import cm.connect.technology.lotostudio.customers.entities.User;
import cm.connect.technology.lotostudio.customers.exceptions.DAOException;
import cm.connect.technology.lotostudio.customers.exceptions.FormValidationException;
import cm.connect.technology.lotostudio.customers.repositories.SaasUserRepository;
import cm.connect.technology.lotostudio.customers.service.SaasUserIService;
import jakarta.persistence.NoResultException;

@Service
public class SaasUserService implements SaasUserIService{
	
	@Autowired
	private SaasUserRepository repository;
	@Autowired
	private BCryptPasswordEncoder bCryptPasswordEncoder;
	
	@Override
	public List<SaasUser> getAll() throws DAOException {
		try {
			return repository.findAll();
		}catch (NoResultException e) {
			return new ArrayList<SaasUser>();
		}catch (DAOException e) {
			throw new DAOException(e.getMessage());
		}
	}

	@Override
	public void add(SaasUser ctr) throws DAOException {
		try {
			String password = bCryptPasswordEncoder.encode(ctr.getUser().getPassword());
			ctr.getUser().setPassword(password);
			repository.save(ctr);
		}catch (DAOException e) {
			throw new DAOException(e.getMessage());
		}
	}

	@Override
	public void update(SaasUser ctr) throws DAOException {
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
			SaasUser ctr = find(id);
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
	public SaasUser find(Long id) throws DAOException{
		if(id ==null || id == 0) {
			throw new DAOException(MessageEnum.ERROR_NOT_FOUND_OBJET);
		}else {
			try {
				Optional<SaasUser> Client = repository.findById(id);
				return Client.get();
			} catch (DAOException e) {
				throw new DAOException(e.getMessage());
			}catch (NoSuchElementException e) {
				return null;
			}
		}
	}
	
	@Override
	public void saveAll(Iterable<SaasUser> iterable) throws DAOException {
		try {
			repository.saveAll(iterable);
		} catch (DAOException e) {
			throw new DAOException(e.getMessage());
		}
	}


	@Override
	public SaasUser findId(Long id) throws FormValidationException {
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
	public List<SaasUser> findByIdEspaceSaas(Long idEspaceSaas) {
		try {
			return repository.findByIdEspaceSaas(idEspaceSaas);
		} catch (DAOException e) {
			throw new DAOException(e.getMessage());
		}catch (NoSuchElementException e) {
			return new ArrayList<>();
		}
	}

	@Override
	public SaasUser findByUser(User user) {
		try {
			return repository.findByUser(user).get();
		} catch (DAOException e) {
			throw new DAOException(e.getMessage());
		}catch (NoSuchElementException e) {
			return null;
		}
	}

}
