package cm.connect.technology.lotostudio.customers.service;

import java.util.List;

import cm.connect.technology.lotostudio.customers.entities.RoleItem;

public interface RoleItemIService extends ICrudService<RoleItem, Long>{
	RoleItem findByName(String name);
	List<RoleItem> findByType(String type);
	List<RoleItem> findByLibelleAndGroup(String libelle, String group);
	List<RoleItem> findByGroup(String group);
}
