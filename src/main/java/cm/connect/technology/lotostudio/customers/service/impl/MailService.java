package cm.connect.technology.lotostudio.customers.service.impl;

import freemarker.template.Configuration;
import freemarker.template.Template;
import jakarta.mail.MessagingException;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.MessageSource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.ui.freemarker.FreeMarkerTemplateUtils;
import org.springframework.core.io.FileSystemResource;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.MimeMessageHelper;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;

import cm.connect.technology.lotostudio.customers.entities.Administrateur;
import cm.connect.technology.lotostudio.customers.entities.SaasUser;
import cm.connect.technology.lotostudio.customers.entities.User;
import cm.connect.technology.lotostudio.customers.enums.SecurityConstants;
import cm.connect.technology.lotostudio.customers.exceptions.FormValidationException;
import cm.connect.technology.lotostudio.customers.securities.jwt.JwtService;
import cm.connect.technology.lotostudio.customers.service.MailIService;

/**
 * Service for sending emails.
 * <p>
 * We use the {@link Async} annotation to send emails asynchronously.
 */
@Service
public class MailService implements MailIService {

	// @Autowired
	// private JavaMailSender javaMailSender;

	@Autowired
	private MessageSource messageSource;
	@Autowired
	private JavaMailSender mailSender;
	@Autowired
	private Configuration templates;
	@Autowired
	private JwtService jwtService;
	@Value("${loto.studio.web.url}")
	private String urlLoto;

	private final Logger loggers = LoggerFactory.getLogger(MailService.class);



	@Override
	@Async
	public void sendEmailValidateAdmin(Administrateur administrateur, Locale locale) throws FormValidationException{
		loggers.info("send reset password email to" + administrateur.getUser().getUsername());
		try {
			Template template = getTemplate("template_validate_user.ftl");

			Map<String, String> map = new HashMap<>();
			map.put("site_name", SecurityConstants.SITE_NAME);
			map.put("message", messageSource.getMessage("messages.administrators.send-reset-password", null, locale));
			map.put("link_validate_user", urlLoto + "/auth/active-user?auth=" + jwtService.generateTokenResetPassword(administrateur.getUser()));
			map.put("location", SecurityConstants.SITE_LOCATION);

			sendEmailTemplate(administrateur.getUser().getCustomer().getAddress().getEmail(), FreeMarkerTemplateUtils.processTemplateIntoString(template, map), messageSource.getMessage("messages.administrators.label-reset-password", null, locale));
		} catch (Exception e) {
			throw new FormValidationException(e.getMessage());
		}

	}

	@Override
	@Async
	public void sendEmailValidateSaasUser(SaasUser saasUser, Locale locale) throws FormValidationException{

		loggers.info("send reset password email to" + saasUser.getUser().getUsername());
		try {
			Template template = getTemplate("template_change_password.ftl");

			Map<String, String> map = new HashMap<>();
			map.put("site_name", SecurityConstants.SITE_NAME);
			map.put("message", messageSource.getMessage("messages.saasUser.label-reset-password", null, locale));
			map.put("link_change_password", "https://loto-studio.com");
			map.put("location", SecurityConstants.SITE_LOCATION);

			sendEmailTemplate(saasUser.getUser().getCustomer().getAddress().getEmail(), FreeMarkerTemplateUtils.processTemplateIntoString(template, map),
					messageSource.getMessage("messages.saasUser.label-reset-password", null, locale));
		} catch (Exception e) {
			throw new FormValidationException(e.getMessage());
		}
	}

	@Override
	@Async
	public void sendMailMessage(String email, String body, String subject, Locale locale) throws FormValidationException{
		SimpleMailMessage message = new SimpleMailMessage();

		message.setFrom(SecurityConstants.EMAIL_ADDRESS);
		message.setTo(email);
		message.setText(body);
		message.setSubject(subject);

		mailSender.send(message);
	}

	@Override
	@Async
	public void sendResetPassword(User user, Locale locale) throws FormValidationException {
		loggers.info("send reset password email to" + user.getUsername());
		try {
			Template template = getTemplate("template_change_password_email.ftl");

			Map<String, String> map = new HashMap<>();
			map.put("site_name", SecurityConstants.SITE_NAME);
			map.put("message", messageSource.getMessage("messages.administrators.send-reset-password", null, locale));
			map.put("link_change_password", urlLoto + "/auth/new-password?auth=" + jwtService.generateTokenResetPassword(user));
			map.put("location", SecurityConstants.SITE_LOCATION);

			//sendEmailTemplate(user.getCustomer().getAddress().getEmail(), FreeMarkerTemplateUtils.processTemplateIntoString(template, map), messageSource.getMessage("messages.administrators.label-reset-password", null, locale));

			sendEmailTemplate("landryankam@gmail.com", FreeMarkerTemplateUtils.processTemplateIntoString(template, map), messageSource.getMessage("messages.administrators.label-reset-password", null, locale));
		} catch (Exception e) {
			throw new FormValidationException(e.getMessage());
		}

	}

	@Override
	@Async
	public void sendSaasUserInit(SaasUser saasUser, Locale locale) throws FormValidationException {
		loggers.info("send init SaasUser email to" + saasUser.getUser().getUsername());
		try {
			Template template = getTemplate("template_validate_saas_user.ftl");

			Map<String, String> map = new HashMap<>();
			map.put("site_name", SecurityConstants.SITE_NAME);
			map.put("message", messageSource.getMessage("messages.SaasUser.init", null, locale));
			map.put("link_validate_user", urlLoto + "/auth/new-saas?token=" + jwtService.generateTokenSaasUser(saasUser));
			map.put("location", SecurityConstants.SITE_LOCATION);

			sendEmailTemplate(saasUser.getUser().getCustomer().getAddress().getEmail(), FreeMarkerTemplateUtils.processTemplateIntoString(template, map), messageSource.getMessage("messages.SaasUser.init", null, locale));

			// sendEmailTemplate("emovlady@gmail.com", FreeMarkerTemplateUtils.processTemplateIntoString(template, map), messageSource.getMessage("messages.SaasUser.init", null, locale));
		} catch (Exception e) {
			throw new FormValidationException(e.getMessage());
		}

	}

	/**
	 * envoyer un message a l'utilisateur
	 */
	@Async
	@Override
	public void sendMessage(User user, String message, Locale locale) throws FormValidationException{
		loggers.info("send active user email to" + user.getUsername());
		try {
			// on crée un template pour envoyer les messages
			Template template = getTemplate("template_message.ftl");

			// Les parametres du template
			Map<String, String> map = new HashMap<>();
			map.put("site_name", SecurityConstants.SITE_NAME);
			map.put("message", messageSource.getMessage(message, null, locale));
			map.put("location", SecurityConstants.SITE_LOCATION);

			// envoyer le messages*
			sendEmailTemplate("emovlady@gmail.com", FreeMarkerTemplateUtils.processTemplateIntoString(template, map), messageSource.getMessage("messages.SaasUser.init", null, locale));
			//sendEmailTemplate(user.getCustomer().getAddress().getEmail(), FreeMarkerTemplateUtils.processTemplateIntoString(template, map), messageSource.getMessage("messages.user.active", null, locale));
		} catch (Exception e) {
			throw new FormValidationException(e.getMessage());
		}
	}


	private Boolean sendEmailTemplate(String toEmail, String body, String subject) {
		try {
			Properties props = System.getProperties();
			props.put("mail.transport.protocol", SecurityConstants.EMAIL_PROTOCOL);
			props.put("mail.smtp.port", SecurityConstants.EMAIL_PORT);
			props.put("mail.smtp.starttls.enable", "true");
			props.put("mail.smtp.auth", "true");

			Session session = Session.getDefaultInstance(props);
			session.setDebug(true);

			MimeMessage msg = new MimeMessage(session);

			MimeMessageHelper helper = new MimeMessageHelper(msg,
					MimeMessageHelper.MULTIPART_MODE_MIXED_RELATED,
					StandardCharsets.UTF_8.name());
			helper.setTo(toEmail);
			helper.setFrom(new InternetAddress(SecurityConstants.EMAIL_ADDRESS, SecurityConstants.SITE_NAME));
			helper.setSubject(subject);
			helper.setText(body, true);
			Transport transport = session.getTransport();
			transport.connect(SecurityConstants.EMAIL_SERVER, SecurityConstants.EMAIL_ADDRESS, SecurityConstants.EMAIL_PASSWORD);
			transport.sendMessage(msg, msg.getAllRecipients());
			return true;
		} catch (Exception ex) {
			loggers.error(ex.getMessage());
		}
		return false;
	}

	private void sendEmailTemplateWithAttachment(String toEmail, String body, String subject, String attachment) throws MessagingException {
		MimeMessage mimeMessage = mailSender.createMimeMessage();

		MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage, true);

		mimeMessageHelper.setFrom("gamingstudio@gaming.com");
		mimeMessageHelper.setTo(toEmail);
		mimeMessageHelper.setText(body);
		mimeMessageHelper.setSubject(subject);

		FileSystemResource fileSystem = new FileSystemResource(new File(attachment));

		mimeMessageHelper.addAttachment(fileSystem.getFilename(), fileSystem);

		mailSender.send(mimeMessage);

	}

	private Template getTemplate(String templateName) throws Exception{
		templates.setClassForTemplateLoading(this.getClass(), "/templates/template-emails");
		return templates.getTemplate(templateName);
	}

}