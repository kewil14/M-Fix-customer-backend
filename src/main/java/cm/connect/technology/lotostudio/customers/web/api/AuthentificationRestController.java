package cm.connect.technology.lotostudio.customers.web.api;

import static cm.connect.technology.lotostudio.customers.util.FormUtilitaire.validationPassword;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

import cm.connect.technology.lotostudio.customers.dto.AuthenticationDto;
import cm.connect.technology.lotostudio.customers.dto.LoginDto;
import cm.connect.technology.lotostudio.customers.dto.ResetPawwordDto;
import cm.connect.technology.lotostudio.customers.dto.ResponseDto;
import cm.connect.technology.lotostudio.customers.entities.User;
import cm.connect.technology.lotostudio.customers.enums.MessageEnum;
import cm.connect.technology.lotostudio.customers.enums.SecurityConstants;
import cm.connect.technology.lotostudio.customers.exceptions.DAOException;
import cm.connect.technology.lotostudio.customers.exceptions.FormValidationException;
import cm.connect.technology.lotostudio.customers.securities.jwt.JwtService;
import cm.connect.technology.lotostudio.customers.service.impl.MailService;
import cm.connect.technology.lotostudio.customers.service.impl.UserDetailsServiceImpl;
import cm.connect.technology.lotostudio.customers.service.impl.UserService;

@RestController
public class AuthentificationRestController {
	
	@Autowired
	private AuthenticationManager authenticationManager;
	@Autowired
	private MessageSource messageSource;
	@Autowired
	private UserDetailsServiceImpl userDetailsService;
	@Autowired
	private JwtService jwtService;
	@Autowired
	private UserService userService;
	@Autowired
	private MailService mailService;
	
	/**
	 * authentification
	 * @param user
	 * @param locale
	 * @return AuthenticationDto
	 */
	@PostMapping("/authentification")
	public AuthenticationDto  authentification(
			@RequestBody LoginDto user,
//			@RequestHeader(name="Accept-Language", required=false) Locale locale,
			Locale locale) {

		AuthenticationDto response = new AuthenticationDto();
		List<String> messages = new ArrayList<String>();
		System.out.println("user.getUsername() = ");

		try {
			User user2 = userService.findUsername(user.getUsername());
			if(!user2.isValid()) throw new FormValidationException("errors.user.account-not-activated");
			
			authenticationManager.authenticate(
					new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword())
				);
			final UserDetails userDetails = userDetailsService.loadUserByUsername(user.getUsername());
			response.setPrefix(SecurityConstants.TOKEN_PREFIX);
			response.setType(user2.getType());
			response.setJwt(jwtService.generateToken(user, userDetails.getAuthorities()));
		} catch (NullPointerException e) {
			messages.add(messageSource.getMessage("errors.nullpointerexception", null, locale));
		} catch (DAOException e) {
			messages.add(messageSource.getMessage("errors.dao-execption", null, locale));
		} catch (BadCredentialsException e) {
			messages.add(messageSource.getMessage(e.getMessage(), null, locale));
		} catch (FormValidationException e) {
			messages.add(messageSource.getMessage(e.getMessage(), null, locale));
		}
		if(!messages.isEmpty()) response.setStatus(HttpStatus.BAD_REQUEST); else response.setStatus(HttpStatus.OK);
		response.setMessages(messages);
		return response;
	}
	
	/**
	 * confirmUser
	 * @param token
	 * @param locale
	 * @return ResponseDto<User>
	 */
	@PostMapping("/confirmation")
	public ResponseDto<User> confirmUser(
			@RequestBody String token,
//			@RequestHeader(name="Accept-Language", required=false) Locale locale,
			Locale locale
	) {
		ResponseDto<User> response = new ResponseDto<>();
		List<String> messages = new ArrayList<String>();
		try {
			User user = userService.findByUsername(jwtService.getUsername(token.replace(SecurityConstants.TOKEN_PREFIX, "")));
			if(user != null) user.setValid(true);
			else throw new FormValidationException("errors.user.username-not-exist");
			
			userService.update(user);
			response.setBody(user);
		} catch (NullPointerException e) {
			messages.add(messageSource.getMessage(MessageEnum.NULLPOINTER_EXCEPTION, null, locale));
		} catch (DAOException e) {
			messages.add(messageSource.getMessage(MessageEnum.DAO_EXCEPTION, null, locale));
		} catch (FormValidationException e) {
			messages.add(messageSource.getMessage(e.getMessage(), null, locale));
		}
		if(!messages.isEmpty()) response.setStatus(HttpStatus.BAD_REQUEST); else response.setStatus(HttpStatus.OK);
		response.setMessages(messages);
		return response;
		
	}
	
	/**
	 * Envoyer un email de reinitialisation du mot de passe
	 * @param loginDto
	 * @param locale
	 * @return resetPassword
	 */
	@PostMapping("/reset-password")
	public ResponseDto<LoginDto> resetPassword(
			@RequestBody LoginDto loginDto,
//			@RequestHeader(name="Accept-Language", required=false) Locale locale
			Locale locale
	) {
		ResponseDto<LoginDto> response = new ResponseDto<>();
		List<String> messages = new ArrayList<String>();
		try {
			User user = userService.findUsername(loginDto.getUsername());
			mailService.sendResetPassword(user, locale);
			response.setBody(loginDto);
		} catch (NullPointerException e) {
			messages.add(messageSource.getMessage(MessageEnum.NULLPOINTER_EXCEPTION, null, locale));
		} catch (DAOException e) {
			messages.add(messageSource.getMessage(MessageEnum.DAO_EXCEPTION, null, locale));
		} catch (FormValidationException e) {
			messages.add(messageSource.getMessage(e.getMessage(), null, locale));
		}
		if(!messages.isEmpty()) response.setStatus(HttpStatus.BAD_REQUEST); else response.setStatus(HttpStatus.OK);
		response.setMessages(messages);
		return response;
	}
	
	/**
	 * renew password for any user
	 * @param pawwordDto
	 * @param locale
	 * @return ResponseDto<User>
	 */
	@PostMapping("/new-password")
	public ResponseDto<User> confirmUser(
			@RequestBody ResetPawwordDto pawwordDto,
			@RequestHeader(name="Accept-Language", required=false) Locale locale) {
		ResponseDto<User> response = new ResponseDto<>();
		List<String> messages = new ArrayList<String>();
		try {
			User user = userService.findUsername(jwtService.getUsername(pawwordDto.getToken()));
			
			validationPassword(pawwordDto.getPassword());
			user.setPassword(pawwordDto.getPassword());
			userService.add(user);
			
			user.setCustomer(null);
			userService.update(user);
			response.setBody(user);
		} catch (NullPointerException e) {
			messages.add(messageSource.getMessage(MessageEnum.NULLPOINTER_EXCEPTION, null, locale));
		} catch (DAOException e) {
			messages.add(messageSource.getMessage(MessageEnum.DAO_EXCEPTION, null, locale));
		} catch (FormValidationException e) {
			messages.add(messageSource.getMessage(e.getMessage(), null, locale));
		}
		if(!messages.isEmpty()) response.setStatus(HttpStatus.BAD_REQUEST); else response.setStatus(HttpStatus.OK);
		response.setMessages(messages);
		return response;
		
	}
	
	/**
	 * Activer le compte d'un utilisateur
	 * @param passwordDto
	 * @param locale
	 * @return ResponseDto<User>
	 */
	@PostMapping("/activate-account")
	public ResponseDto<User> activateAccount(
			@RequestBody ResetPawwordDto passwordDto,
//			@RequestHeader(name="Accept-Language", required=false) Locale locale
			Locale locale
	) {
		ResponseDto<User> response = new ResponseDto<>();
		List<String> messages = new ArrayList<String>();
		try {
			System.out.println(passwordDto);
			User user = userService.findUsername(jwtService.getUsername(passwordDto.getToken()));
			
			validationPassword(passwordDto.getPassword());
			user.setPassword(passwordDto.getPassword());
			
			userService.activeAccount(user);
			
			response.setBody(user);
		} catch (NullPointerException e) {
			messages.add(messageSource.getMessage(MessageEnum.NULLPOINTER_EXCEPTION, null, locale));
		} catch (DAOException e) {
			messages.add(messageSource.getMessage(MessageEnum.DAO_EXCEPTION, null, locale));
		} catch (FormValidationException e) {
			messages.add(messageSource.getMessage(e.getMessage(), null, locale));
		}
		if(!messages.isEmpty()) response.setStatus(HttpStatus.BAD_REQUEST); else response.setStatus(HttpStatus.OK);
		response.setMessages(messages);
		return response;
		
	}

}
