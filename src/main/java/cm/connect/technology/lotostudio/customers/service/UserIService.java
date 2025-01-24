package cm.connect.technology.lotostudio.customers.service;

import cm.connect.technology.lotostudio.customers.entities.User;
import cm.connect.technology.lotostudio.customers.exceptions.FormValidationException;

public interface UserIService extends ICrudService<User, Long> {
	User findByUsername(String str);
	void activeAccount(User user) throws FormValidationException;

}
