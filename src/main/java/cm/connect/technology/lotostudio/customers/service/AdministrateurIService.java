package cm.connect.technology.lotostudio.customers.service;

import cm.connect.technology.lotostudio.customers.entities.Administrateur;
import cm.connect.technology.lotostudio.customers.entities.User;


public interface AdministrateurIService extends ICrudService<Administrateur, Long>{
	Administrateur findByUser(User user);
}
