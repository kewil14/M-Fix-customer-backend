package cm.connect.technology.lotostudio.customers.web.api;

import static cm.connect.technology.lotostudio.customers.util.FormUtilitaire.validateUser;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import cm.connect.technology.lotostudio.customers.service.impl.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cm.connect.technology.lotostudio.customers.dto.ResponseDto;
import cm.connect.technology.lotostudio.customers.entities.Administrateur;
import cm.connect.technology.lotostudio.customers.entities.Role;
import cm.connect.technology.lotostudio.customers.enums.DefaultPNG;
import cm.connect.technology.lotostudio.customers.enums.MessageEnum;
import cm.connect.technology.lotostudio.customers.enums.RoleEnum;
import cm.connect.technology.lotostudio.customers.exceptions.DAOException;
import cm.connect.technology.lotostudio.customers.exceptions.FormValidationException;
import cm.connect.technology.lotostudio.customers.securities.jwt.JwtService;
import cm.connect.technology.lotostudio.customers.service.impl.AdministrateurService;
import cm.connect.technology.lotostudio.customers.service.impl.MailService;
import cm.connect.technology.lotostudio.customers.service.impl.UserService;

@RestController
@RequestMapping("api/administrateur")
public class AdministrateurRestController {
	
	@Autowired
	private AdministrateurService administrateurService;
	@Autowired   
	private MessageSource messageSource;
	@Autowired
	private RoleService roleService;
	@Autowired
	private JwtService jwtService;
	@Autowired
	private UserService userService;
	@Autowired
	private MailService mailService;

	
	/**
	 * findAdministrateurById
	 * @param idUser
	 * @param locale
	 * @return ResponseDto<Administrateur>
	 */
	@GetMapping("/{idUser}")
	public ResponseDto<Administrateur> findAdministrateurById(@PathVariable("idUser") Long idUser,
//			@RequestHeader(name="Accept-Language", required=false) Locale locale
		Locale locale
	){
		ResponseDto<Administrateur> response = new ResponseDto<>();
		List<String> messages = new ArrayList<String>();
		try {
			response.setBody(administrateurService.findId(idUser));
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
	 * findAll
	 * @param locale
	 * @return ResponseDto<List<Administrateur>>
	 */
	@GetMapping
	public ResponseDto<List<Administrateur>> findAdministrateurs(
			Locale locale
//			@RequestHeader(name="Accept-Language", required=false) Locale locale
	){
		ResponseDto<List<Administrateur>> response = new ResponseDto<>();
		List<String> messages = new ArrayList<String>();
		try {
			response.setBody(this.administrateurService.getAll());
		} catch (NullPointerException e) {
			messages.add(messageSource.getMessage(MessageEnum.NULLPOINTER_EXCEPTION, null, locale));
		} catch (DAOException e) {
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
	 * @return ResponseDto<Administrateur>
	 */
	@GetMapping("/token")
	public ResponseDto<Administrateur> findByToken(
//			@RequestHeader(name="Accept-Language", required=false) Locale locale,
			Locale locale,
			@RequestHeader(name="Authorization", required=true) String token){
		ResponseDto<Administrateur> response = new ResponseDto<>();
		List<String> messages = new ArrayList<String>();
		try {
			if(administrateurService.findByUser(userService.findByUsername(jwtService.getUsername(token))) != null) 
				response.setBody(administrateurService.findByUser(userService.findByUsername(jwtService.getUsername(token))));
			else
				throw new FormValidationException("errors.not-found-object");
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
	 * create
	 * @param administrateur
	 * @param idRole
	 * @param locale
	 * @return ResponseDto<Administrateur>
	 */
	@PostMapping("/{idRole}")
	public ResponseDto<Administrateur> create(
			@RequestBody Administrateur administrateur,
			@PathVariable("idRole") Long idRole,
//			@RequestHeader(name="Accept-Language", required=false) Locale locale
			Locale locale
	){
		ResponseDto<Administrateur> response = new ResponseDto<>();
		List<String> messages = new ArrayList<String>();
		try {
			Role role = roleService.findId(idRole);
			if(!role.getType().equalsIgnoreCase(RoleEnum.ROLE_TYPE_ADMIN)) throw new FormValidationException("errors.roles.not-attribuable-role");
			
			validateUser(administrateur.getUser());
			
			if(userService.findByUsername(administrateur.getUser().getUsername()) != null) throw new FormValidationException("errors.user.username-used");
			administrateur.setId(null);
			administrateur.getUser().setId(null);
			administrateur.getUser().getCustomer().setId(null);
			administrateur.getUser().setType(RoleEnum.ROLE_TYPE_ADMIN);
			administrateur.getUser().getCustomer().setImage(DefaultPNG.DEFAULT_PNG_PROFIL);
			administrateur.getUser().setValid(false);
			administrateur.getUser().setRole(role);
			
			administrateurService.add(administrateur);
			
			// send confirmation email for reset password admin
			mailService.sendEmailValidateAdmin(administrateur, locale);
			
			response.setBody(administrateur);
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
