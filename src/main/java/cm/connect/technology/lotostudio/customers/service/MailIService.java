package cm.connect.technology.lotostudio.customers.service;

import java.util.Locale;

import cm.connect.technology.lotostudio.customers.entities.Administrateur;
import cm.connect.technology.lotostudio.customers.entities.SaasUser;
import cm.connect.technology.lotostudio.customers.entities.User;
import cm.connect.technology.lotostudio.customers.exceptions.FormValidationException;

public interface MailIService {
	void sendEmailValidateAdmin(Administrateur administrateur, Locale locale) throws FormValidationException;
	void sendResetPassword(User user, Locale locale) throws FormValidationException;
	void sendEmailValidateSaasUser(SaasUser saasUser, Locale locale) throws FormValidationException;
	void sendMailMessage(String email, String body, String subject, Locale locale) throws FormValidationException;
	void sendMessage(User user1, String message, Locale locale) throws FormValidationException;
    void sendSaasUserInit(SaasUser saasUser, Locale locale) throws FormValidationException;
    
}
