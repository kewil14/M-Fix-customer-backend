package cm.connect.technology.lotostudio.customers.service.impl;

import cm.connect.technology.lotostudio.customers.entities.Role;
import cm.connect.technology.lotostudio.customers.enums.MessageEnum;
import cm.connect.technology.lotostudio.customers.exceptions.DAOException;
import cm.connect.technology.lotostudio.customers.exceptions.FormValidationException;
import cm.connect.technology.lotostudio.customers.repositories.RoleRepository;
import cm.connect.technology.lotostudio.customers.service.RoleIService;
import jakarta.persistence.NoResultException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class RoleService implements RoleIService {

	@Autowired
	private RoleRepository repository;
	
	@Override
	public List<Role> getAll() throws DAOException {
		try {
			return repository.findAll();
		}catch (NoResultException e) {
			return new ArrayList<Role>();
		}catch (DAOException e) {
			throw new DAOException(e.getMessage());
		}
	}

	@Override
	public void add(Role entity) throws DAOException {
		try {
			repository.save(entity);
		}catch (DAOException e) {
			throw new DAOException(e.getMessage());
		}
	}

	@Override
	public void update(Role entity) throws DAOException {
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
			Role ctr = find(id);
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
	public Role find(Long id) throws DAOException {
		if(id ==null) {
			throw new DAOException(MessageEnum.ERROR_NOT_FOUND_OBJET);
		}else {
			try {
				return repository.findById(id).get();
			} catch (DAOException e) {
				throw new DAOException(e.getMessage());
			}catch (NoSuchElementException e) {
				throw null;
			}
		}
	}

	@Override
	public void saveAll(Iterable<Role> iterable) throws DAOException {
		try {
			repository.saveAll(iterable);
		} catch (DAOException e) {
			throw new DAOException(e.getMessage());
		}
	}

	@Override
	public Role findId(Long id) throws FormValidationException {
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
	public List<Role> findByNameAndType(String name, String type) {
		try {
			return repository.findByNameAndType(name, type);
		}catch (NoResultException e) {
			return null;
		}catch (DAOException e) {
			throw new DAOException(e.getMessage());
		}
	}

	@Override
	public Role findByName(String name) {
		try {
			return repository.findByName(name);
		}catch (NoResultException e) {
			return null;
		}catch (DAOException e) {
			throw new DAOException(e.getMessage());
		}
	}

	@Override
	public List<Role> findByType(String type) {
		try {
			return repository.findByType(type);
		}catch (NoResultException e) {
			return null;
		}catch (DAOException e) {
			throw new DAOException(e.getMessage());
		}
	}

	@Override
	public List<Role> findByIdReference(Long idReference) {
		try {
			return repository.findByIdReference(idReference);
		}catch (NoResultException e) {
			return null;
		}catch (DAOException e) {
			throw new DAOException(e.getMessage());
		}
	}

	@Override
	public List<Role> findByIdReferenceAndName(Long idReference, String name) {
		try {
			return repository.findByIdReferenceAndName(idReference, name);
		}catch (NoResultException e) {
			return null;
		}catch (DAOException e) {
			throw new DAOException(e.getMessage());
		}
	}

}
