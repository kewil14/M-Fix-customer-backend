package cm.connect.technology.lotostudio.customers.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cm.connect.technology.lotostudio.customers.entities.RoleItem;
import cm.connect.technology.lotostudio.customers.enums.MessageEnum;
import cm.connect.technology.lotostudio.customers.exceptions.DAOException;
import cm.connect.technology.lotostudio.customers.exceptions.FormValidationException;
import cm.connect.technology.lotostudio.customers.repositories.RoleItemRepository;
import cm.connect.technology.lotostudio.customers.service.RoleItemIService;
import jakarta.persistence.NoResultException;


@Service("RoleItemService")
public class RoleItemService implements RoleItemIService {

	@Autowired
	private RoleItemRepository repository;
	
	@Override
	public List<RoleItem> getAll() throws DAOException {
		try {
			return repository.findAll();
		}catch (NoResultException e) {
			return new ArrayList<RoleItem>();
		}catch (DAOException e) {
			throw new DAOException(e.getMessage());
		}
	}

	@Override
	public void add(RoleItem entity) throws DAOException {
		if(findByName(entity.getName()) !=null) {
			throw new DAOException("exist") ;
		}else {
			try {
				repository.save(entity);
			}catch (DAOException e) {
				throw new DAOException(e.getMessage());
			}
		}
	}

	@Override
	public void update(RoleItem entity) throws DAOException {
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
			RoleItem ctr = find(id);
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
	public RoleItem find(Long id) throws DAOException {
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
	public void saveAll(Iterable<RoleItem> iterable) throws DAOException {
		try {
			repository.saveAll(iterable);
		} catch (DAOException e) {
			throw new DAOException(e.getMessage());
		}
	}

	@Override
	public RoleItem findByName(String name) {
		try {
			return repository.findByName(name);
		}catch (NoResultException e) {
			return null;
		}catch (DAOException e) {
			throw new DAOException(e.getMessage());
		}
	}

	@Override
	public RoleItem findId(Long id) throws FormValidationException {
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
	public List<RoleItem> findByType(String type) {
		try {
			return repository.findByType(type);
		}catch (NoResultException e) {
			return new ArrayList<>();
		}catch (DAOException e) {
			throw new DAOException(e.getMessage());
		}
	}

	@Override
	public List<RoleItem> findByLibelleAndGroup(String libelle, String group) {
		try {
			return repository.findByLibelleAndGroup(libelle, group);
		}catch (NoResultException e) {
			return new ArrayList<>();
		}catch (DAOException e) {
			throw new DAOException(e.getMessage());
		}
	}

	@Override
	public List<RoleItem> findByGroup(String group) {
		try {
			return repository.findByGroup(group);
		}catch (NoResultException e) {
			return new ArrayList<>();
		}catch (DAOException e) {
			throw new DAOException(e.getMessage());
		}
	}

}
