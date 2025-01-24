package cm.connect.technology.lotostudio.customers.service;

import java.util.List;

import cm.connect.technology.lotostudio.customers.entities.SaasUser;
import cm.connect.technology.lotostudio.customers.entities.User;

public interface SaasUserIService extends ICrudService<SaasUser, Long>{
	List<SaasUser> findByIdEspaceSaas(Long idEspaceSaas);
	SaasUser findByUser(User user);
}
