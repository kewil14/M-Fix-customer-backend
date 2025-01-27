package cm.connect.technology.lotostudio.customers.web.api;

import static cm.connect.technology.lotostudio.customers.util.FormUtilitaire.validationPassword;
import static cm.connect.technology.lotostudio.customers.util.FormUtilitaire.hasRole;
import static cm.connect.technology.lotostudio.customers.util.FormUtilitaire.validateUser;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import cm.connect.technology.lotostudio.customers.service.impl.MailService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import cm.connect.technology.lotostudio.customers.dto.ResponseDto;
import cm.connect.technology.lotostudio.customers.entities.User;
import cm.connect.technology.lotostudio.customers.enums.AppEnum;
import cm.connect.technology.lotostudio.customers.enums.MessageEnum;
import cm.connect.technology.lotostudio.customers.enums.RoleEnum;
import cm.connect.technology.lotostudio.customers.enums.SecurityConstants;
import cm.connect.technology.lotostudio.customers.exceptions.DAOException;
import cm.connect.technology.lotostudio.customers.exceptions.FormValidationException;
import cm.connect.technology.lotostudio.customers.securities.jwt.JwtService;
import cm.connect.technology.lotostudio.customers.service.impl.UserService;

@RestController
@RequestMapping(value = "api/utilisateur")
public class UtilisateurRestController {
	
	@Autowired
	private UserService userService;
	@Autowired   
	private MessageSource messageSource;
	@Autowired
	private JwtService jwtService;

	@Autowired
	private MailService mailService;
	
	private final Logger logger = LoggerFactory.getLogger(UtilisateurRestController.class);
	
	/**
	 * findUser
	 * @param username
	 * @param locale
	 * @return ResponseDto<User>
	 */
	@GetMapping("/username/{username}")
	public ResponseDto<User> findUser(@PathVariable String username,
//									  @RequestHeader(name="Accept-Language", required=false) Locale locale
									  Locale locale
	){
		ResponseDto<User> response = new ResponseDto<>();
		List<String> messages = new ArrayList<String>();
		try {
			if(userService.findByUsername(username) !=null) {
				User user = userService.findByUsername(username);
				user.setPassword("");
				response.setBody(user);
			}else {
				messages.add("Le nom d'utilisateur n'a pas ete retrouver");
			}
		} catch (NullPointerException e) {
			logger.warn(messageSource.getMessage(MessageEnum.NULLPOINTER_EXCEPTION, null, locale));
			messages.add(messageSource.getMessage(MessageEnum.NULLPOINTER_EXCEPTION, null, locale));
		} catch (DAOException e) {
			logger.warn(messageSource.getMessage(MessageEnum.DAO_EXCEPTION, null, locale));
			messages.add(messageSource.getMessage(MessageEnum.DAO_EXCEPTION, null, locale));
		}
		if(!messages.isEmpty()) response.setStatus(HttpStatus.BAD_REQUEST); else response.setStatus(HttpStatus.OK);
		response.setMessages(messages);
		return response;
	}
	
	/**
	 * find
	 * @param idUser
	 * @param locale
	 * @return ResponseDto<User>
	 */
	@GetMapping("/{idUser}")
	public ResponseDto<User> find(
			@PathVariable("idUser") Long idUser,
//			@RequestHeader(name="Accept-Language", required=false) Locale locale
			Locale locale
	){
		ResponseDto<User> response = new ResponseDto<>();
		List<String> messages = new ArrayList<String>();
		try {
			response.setBody(userService.findId(idUser));
		} catch (NullPointerException e) {
			logger.warn(messageSource.getMessage(MessageEnum.NULLPOINTER_EXCEPTION, null, locale));
			messages.add(messageSource.getMessage(MessageEnum.NULLPOINTER_EXCEPTION, null, locale));
		} catch (DAOException e) {
			logger.warn(messageSource.getMessage(MessageEnum.DAO_EXCEPTION, null, locale));
			messages.add(messageSource.getMessage(MessageEnum.DAO_EXCEPTION, null, locale));
		} catch (FormValidationException e) {
			messages.add(messageSource.getMessage(e.getMessage(), null, locale));
		}
		if(!messages.isEmpty()) response.setStatus(HttpStatus.BAD_REQUEST); else response.setStatus(HttpStatus.OK);
		response.setMessages(messages);
		return response;
	}
	
	
	/**
	 * finds
	 * @param locale
	 * @return ResponseDto<List<User>>
	 */
	@GetMapping
	public ResponseDto<List<User>> finds(
//			@RequestHeader(name="Accept-Language", required=false) Locale locale
			Locale locale
	){
		ResponseDto<List<User>> response = new ResponseDto<>();
		List<String> messages = new ArrayList<String>();
		try {
			List<User> users = this.userService.getAll();
			List<User> list = new ArrayList<>();
			for (User user : users) {
				if(!hasRole(user.getRole(), RoleEnum.ROLE_SUPER_USER)) {
					list.add(user);
				}
			}
			response.setBody(list);
		} catch (NullPointerException e) {
			logger.warn(messageSource.getMessage(MessageEnum.NULLPOINTER_EXCEPTION, null, locale));
			messages.add(messageSource.getMessage(MessageEnum.NULLPOINTER_EXCEPTION, null, locale));
		} catch (DAOException e) {
			logger.warn(messageSource.getMessage(MessageEnum.DAO_EXCEPTION, null, locale));
			messages.add(messageSource.getMessage(MessageEnum.DAO_EXCEPTION, null, locale));
		}
		
		if(!messages.isEmpty()) response.setStatus(HttpStatus.BAD_REQUEST); else response.setStatus(HttpStatus.OK);
		response.setMessages(messages);
		return response;
	}
	
	/**
	 * findUsers
	 * @param locale
	 * @return ResponseDto<List<User>>
	 */
	@GetMapping("/all")
	public ResponseDto<List<User>> findUsers(
//			@RequestHeader(name="Accept-Language", required=false) Locale locale
			Locale locale
	){
		ResponseDto<List<User>> response = new ResponseDto<>();
		List<String> messages = new ArrayList<String>();
		try {
			response.setBody(this.userService.getAll());
		} catch (NullPointerException e) {
			logger.warn(messageSource.getMessage(MessageEnum.NULLPOINTER_EXCEPTION, null, locale));
			messages.add(messageSource.getMessage(MessageEnum.NULLPOINTER_EXCEPTION, null, locale));
		} catch (DAOException e) {
			logger.warn(messageSource.getMessage(MessageEnum.DAO_EXCEPTION, null, locale));
			messages.add(messageSource.getMessage(MessageEnum.DAO_EXCEPTION, null, locale));
		}
		
		if(!messages.isEmpty()) response.setStatus(HttpStatus.BAD_REQUEST); else response.setStatus(HttpStatus.OK);
		response.setMessages(messages);
		return response;
	}
	
	/**
	 * findByToken
	 * @param locale
	 * @param token
	 * @return ResponseDto<User>
	 */
	@GetMapping("/token")
	public ResponseDto<User> findByToken(
//			@RequestHeader(name="Accept-Language", required=false) Locale locale,
			Locale locale,
			@RequestHeader(name="Authorization", required=true) String token){
		ResponseDto<User> response = new ResponseDto<>();
		List<String> messages = new ArrayList<String>();
		try {
			response.setBody(userService.findUsername(jwtService.getUsername(token.replace(SecurityConstants.TOKEN_PREFIX, ""))));
		} catch (NullPointerException e) {
			logger.warn(messageSource.getMessage(MessageEnum.NULLPOINTER_EXCEPTION, null, locale));
			messages.add(messageSource.getMessage(MessageEnum.NULLPOINTER_EXCEPTION, null, locale));
		} catch (DAOException e) {
			logger.warn(messageSource.getMessage(MessageEnum.DAO_EXCEPTION, null, locale));
			messages.add(messageSource.getMessage(MessageEnum.DAO_EXCEPTION, null, locale));
		} catch (FormValidationException e) {
			logger.warn(messageSource.getMessage(e.getMessage(), null, locale));
			messages.add(messageSource.getMessage(e.getMessage(), null, locale));
		}
		if(!messages.isEmpty()) response.setStatus(HttpStatus.BAD_REQUEST); else response.setStatus(HttpStatus.OK);
		response.setMessages(messages);
		return response;
	}
	
	
	/**
	 * resetPasswordUser
	 * @param user
	 * @param locale
	 * @return ResponseDto<User>
	 */
	@PutMapping("/password")
	public ResponseDto<User> resetPasswordUser(@RequestBody User user,
//			@RequestHeader(name="Accept-Language", required=false) Locale locale
			Locale locale
	){
		ResponseDto<User> response = new ResponseDto<>();
		List<String> messages = new ArrayList<String>();
		try {
			User user2 = userService.findId(user.getId());
			validationPassword(user.getPassword());
			user2.setPassword(user.getPassword());
			userService.add(user2);
			response.setBody(user2);
		} catch (NullPointerException e) {
			logger.warn(messageSource.getMessage(MessageEnum.NULLPOINTER_EXCEPTION, null, locale));
			messages.add(messageSource.getMessage(MessageEnum.NULLPOINTER_EXCEPTION, null, locale));
		} catch (DAOException e) {
			logger.warn(messageSource.getMessage(MessageEnum.DAO_EXCEPTION, null, locale));
			messages.add(messageSource.getMessage(MessageEnum.DAO_EXCEPTION, null, locale));
		} catch (FormValidationException e) {
			logger.warn(messageSource.getMessage(e.getMessage(), null, locale));
			messages.add(messageSource.getMessage(e.getMessage(), null, locale));
		}
		if(!messages.isEmpty()) response.setStatus(HttpStatus.BAD_REQUEST); else response.setStatus(HttpStatus.OK);
		response.setMessages(messages);
		return response;
	}
	
	/**
	 * updateUser
	 * @param user
	 * @param locale
	 * @return ResponseDto<User>
	 */
	@PutMapping
	public ResponseDto<User> updateUser(
			@RequestBody User user,
//			@RequestHeader(name="Accept-Language", required=false) Locale locale
			Locale locale
	){
		ResponseDto<User> response = new ResponseDto<>();
		List<String> messages = new ArrayList<String>();
		try {
			validateUser(user);
			response.setBody(updateUser(userService.findId(user.getId()), user));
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
	 * Active/désactive User
	 * @param idUtilisateur
	 * @param locale
	 * @return
	 */
	@PostMapping("/active-user")
	public  ResponseDto<User> activeUser(
			@RequestBody Long idUtilisateur,
//			@RequestHeader(name = "Accept-Language",required = false) Locale locale
			Locale locale
	){
		ResponseDto<User> response = new ResponseDto<>();
		List<String> messages = new ArrayList<>();
		try{
			//********** NB: Toujours mettre des commentaire dans la fonction **********************
			// recupération de l'utilisateur par son id
			User user1 = userService.findId(idUtilisateur);
			
			String message = "";
			if(user1.isValid()){
				// Le System envoie un messages pour dire que sont compte est desactiver
				message = "MESSAGES.ACCOUNT.DISABLED";
				
			}else {
				// Le System envoie un message pour notifier que le compte est active
				message = "MESSAGES.ACCOUNT.ACTIVED";
			}
			
			mailService.sendMessage(user1, message, locale);
			// desactiver ou activer le compte
			user1.setValid(user1.isValid());
			
			// ont met a jour l'information du user
			userService.update(user1);
			
			response.setBody(user1);
		} catch (NullPointerException e) {
			logger.warn(messageSource.getMessage(MessageEnum.NULLPOINTER_EXCEPTION, null, locale));
			messages.add(messageSource.getMessage(MessageEnum.NULLPOINTER_EXCEPTION, null, locale));
		} catch (DAOException e) {
			logger.warn(messageSource.getMessage(MessageEnum.DAO_EXCEPTION, null, locale));
			messages.add(messageSource.getMessage(MessageEnum.DAO_EXCEPTION, null, locale));
		} catch (FormValidationException e) {
			logger.warn(messageSource.getMessage(e.getMessage(), null, locale));
			messages.add(messageSource.getMessage(e.getMessage(), null, locale));
		}
		if(!messages.isEmpty()) response.setStatus(HttpStatus.BAD_REQUEST); else response.setStatus(HttpStatus.OK);
		response.setMessages(messages);
		return response;

	}

	/**
	 * uploadPhoto
	 * @param file
	 * @param idUtilisateur
	 * @param locale
	 * @return ResponseDto<User>
	 */
	@PostMapping(path = "/image/{idUtilisateur}")
	public ResponseDto<User> uploadPhoto(@RequestParam("file") MultipartFile file, @PathVariable("idUtilisateur") Long idUtilisateur,
//			@RequestHeader(name="Accept-Language", required=false) Locale locale
			Locale locale
	){
		ResponseDto<User> response = new ResponseDto<>();
		List<String> messages = new ArrayList<>(); 
		try {
			User user = userService.findId(idUtilisateur);
			System.out.println("Hello world");
			user.getCustomer().setImage("pp" + user.getId() + ".png"); 
			Files.write(Paths.get(System.getProperty("user.home")+AppEnum.PATH_LOCATION_IMAGES_PROFIL +user.getCustomer().getImage()), file.getBytes());
			userService.update(user);
			response.setBody(user);
		} catch (NullPointerException e) {
			logger.warn(messageSource.getMessage(MessageEnum.NULLPOINTER_EXCEPTION, null, locale));
			messages.add(messageSource.getMessage(MessageEnum.NULLPOINTER_EXCEPTION, null, locale));
		} catch (DAOException e) {
			logger.warn(messageSource.getMessage(MessageEnum.DAO_EXCEPTION, null, locale));
			messages.add(messageSource.getMessage(MessageEnum.DAO_EXCEPTION, null, locale));
		} catch (IOException e) {
			messages.add(messageSource.getMessage(e.getMessage(), null, locale));
		} catch (FormValidationException e) {
			logger.warn(messageSource.getMessage(e.getMessage(), null, locale));
			messages.add(messageSource.getMessage(e.getMessage(), null, locale));
		}
		if(!messages.isEmpty()) response.setStatus(HttpStatus.BAD_REQUEST); else response.setStatus(HttpStatus.OK);
		response.setMessages(messages);
		return response;
	}
	
	private User updateUser(User user2, User user) throws FormValidationException{
		if(!user.getUsername().equalsIgnoreCase(user2.getUsername()) && userService.findByUsername(user.getUsername()) != null) throw new FormValidationException("errors.user.username-used");
		
		user2.setUsername(user.getUsername());
		user2.getCustomer().setSexe(user.getCustomer().getSexe());
		user2.getCustomer().setLastname(user.getCustomer().getLastname());
		user2.getCustomer().setFirstname(user.getCustomer().getFirstname());
		
		user2.getCustomer().getAddress().setCity(user.getCustomer().getAddress().getCity());
		user2.getCustomer().getAddress().setState(user.getCustomer().getAddress().getState());
		user2.getCustomer().getAddress().setStreet(user.getCustomer().getAddress().getStreet());
		user2.getCustomer().getAddress().setZipCode(user.getCustomer().getAddress().getZipCode());
		user2.getCustomer().getAddress().setPhone1(user.getCustomer().getAddress().getPhone1());
		user2.getCustomer().getAddress().setEmail(user.getCustomer().getAddress().getEmail());
		
		userService.update(user2);
		return user2;
	}
	
}
