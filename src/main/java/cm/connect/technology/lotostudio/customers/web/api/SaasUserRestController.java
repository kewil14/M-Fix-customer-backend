package cm.connect.technology.lotostudio.customers.web.api;

import cm.connect.technology.lotostudio.customers.dto.*;
import cm.connect.technology.lotostudio.customers.entities.SaasUser;
import cm.connect.technology.lotostudio.customers.entities.User;
import cm.connect.technology.lotostudio.customers.enums.MessageEnum;
import cm.connect.technology.lotostudio.customers.enums.RoleEnum;
import cm.connect.technology.lotostudio.customers.exceptions.DAOException;
import cm.connect.technology.lotostudio.customers.exceptions.FormValidationException;
import cm.connect.technology.lotostudio.customers.securities.jwt.JwtService;
import cm.connect.technology.lotostudio.customers.service.impl.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import static cm.connect.technology.lotostudio.customers.util.FormUtilitaire.validateSaasUser;

//@RestController
//@RequestMapping(value = "api/saas-user")
public class SaasUserRestController {
	
	@Autowired
	private SaasUserService saasUserService;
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

	@Autowired
//	private InstanceSaasService instanceSaasService;


	/**
	 * findUserSaasById
	 * @param idUser
	 * @param locale
	 * @return ResponseDto<SaasUser>
	 */
	@GetMapping("/{idUser}")
	public ResponseDto<SaasUserDto> findUserSaasById(
			@PathVariable("idUser") long idUser,
			@RequestHeader(name="Accept-Language", required=false) Locale locale,
			@RequestHeader(name="Authorization", required=true) String token){
		ResponseDto<SaasUserDto> response = new ResponseDto<>();
		List<String> messages = new ArrayList<String>();
		try {
			SaasUser saasUser = saasUserService.findId(idUser);

//			InstanceSaas instanceSaas1= instanceSaasService.findInstanceSaasById(saasUser.getIdEspaceSaas(), locale, token);

			// methode 1
//			SaasUserDto saasUserDto = new SaasUserDto(saasUser.getId(), saasUser.getUser(), saasUser.getIdEspaceSaas(), instanceSaas1);

			// Methode 2
//			SaasUserDto saasUserDto2 = SaasUserDto.builder()
//										.idEspaceSaas(saasUser.getId())
//										.instanceSaas(instanceSaas1)
//										.idEspaceSaas(saasUser.getIdEspaceSaas())
//										.user(saasUser.getUser()).build();

//			response.setBody(saasUserDto2);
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
	 * @return ResponseDto<List<SaasUser>>
	 */
	@GetMapping("/all")
	public ResponseDto<List<SaasUser>> findSaasUsers(@RequestHeader(name="Accept-Language", required=false) Locale locale,@RequestHeader(name="Authorization", required=true) String token) {
		ResponseDto<List<SaasUser>> response = new ResponseDto<>();
		List<String> messages = new ArrayList<String>();
		try {
			response.setBody(this.saasUserService.getAll());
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
	 * rechercher tous les utilisateurs d'une meme instance
	 * @param idInstance
	 * @param locale
	 * @param token
	 * @return ResponseDto<List<SaasUser>> 
	 */
	@GetMapping("/instance/{idInstance}")
	public ResponseDto<List<SaasUser>> findSaasUserByIdInstances(
			@PathVariable("idInstance") Long idInstance,
			@RequestHeader(name="Accept-Language", required=false) Locale locale,
			@RequestHeader(name="Authorization", required=true) String token) {
		ResponseDto<List<SaasUser>> response = new ResponseDto<>();
		List<String> messages = new ArrayList<String>();
		try {
			response.setBody(this.saasUserService.findByIdEspaceSaas(idInstance));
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
	 * @return ResponseDto<SaasUser>
	 */
	@GetMapping("/token")
	public ResponseDto<SaasUserDto> findByToken(
			@RequestHeader(name="Accept-Language", required=false) Locale locale,
			@RequestHeader(name="Authorization", required=true) String token){
		ResponseDto<SaasUserDto> response = new ResponseDto<>();
		List<String> messages = new ArrayList<String>();
//		try {
//
//			if(saasUserService.findByUser(userService.findByUsername(jwtService.getUsername(token))) != null)
//			{
//				SaasUser saasUser=saasUserService.findByUser(userService.findByUsername(jwtService.getUsername(token)));
//				InstanceSaas instanceSaas = instanceSaasService.findInstanceSaasById(saasUser.getIdEspaceSaas(), locale, token);
//
//				SaasUserDto saasUserDto = new SaasUserDto(saasUser.getId(), saasUser.getUser(), saasUser.getIdEspaceSaas(), instanceSaas);
//				response.setBody(saasUserDto);
//			}
//
//			else
//				throw new FormValidationException("errors.not-found-object");
//		} catch (NullPointerException e) {
//			messages.add(messageSource.getMessage(MessageEnum.NULLPOINTER_EXCEPTION, null, locale));
//		} catch (DAOException e) {
//			messages.add(messageSource.getMessage(MessageEnum.DAO_EXCEPTION, null, locale));
//		} catch (FormValidationException e) {
//			messages.add(messageSource.getMessage(e.getMessage(), null, locale));
//		}
		if(!messages.isEmpty()) response.setStatus(HttpStatus.BAD_REQUEST); else response.setStatus(HttpStatus.OK);
		response.setMessages(messages);
		return response;
	}
	
	
	@PostMapping
	public ResponseDto<SaasDto> create(
			@RequestBody SaasDto saasDto,
			@RequestHeader(name="Accept-Language", required=false) Locale locale,
			@RequestHeader(name="Authorization", required=true) String token){
		ResponseDto<SaasDto> response = new ResponseDto<>();
		List<String> messages = new ArrayList<String>();
//		try {
//			SaasUser saasUser = saasDto.getSaasUser();
//
//			// verifie les information de l'utilisateur sont valide
//
//
//			// verifier les informations du saas user
//			validateSaasUser(saasUser);
//
//
//			// envoie au module de gestion des instance saas un saasInstance pour la creation de l'instance
//			InstanceSaas instanceSaas = instanceSaasService.createInstanceSaas(saasDto.getInstanceSaas(), locale, token);
//			System.out.println("hello before");
//			System.out.println(instanceSaas.getId());
//			System.out.println("hello after");
//
//
//
//			// on crée un saas user et on le notifie par email l'utilisateur saas de confirmer ces informations
//			saasUser.setId(null);
//			saasUser.getUser().setId(null);
//			saasUser.getUser().getCustomer().setId(null);
//			saasUser.getUser().getCustomer().getAddress().setId(null);
//
//			saasUser.setIdEspaceSaas(instanceSaas.getId());
//
//			// crée un saas user
//			saasUserService.add(saasUser);
//
//			// envoie un email
//			 mailService.sendSaasUserInit(saasUser, locale);
//
//			saasDto.setSaasUser(saasUser);
//			saasDto.setInstanceSaas(instanceSaas);
//
//			// on valide la creation du saasUser
//			RequestValidateSaasDto validateSaasDto = new RequestValidateSaasDto(jwtService.generateTokenSaasUser(saasDto.getSaasUser()), saasDto);
//			validateSaas(validateSaasDto, locale,token);
//
//
//			response.setBody(saasDto);
//		} catch (NullPointerException e) {
//			messages.add(messageSource.getMessage(MessageEnum.NULLPOINTER_EXCEPTION, null, locale));
//		} catch (DAOException e) {
//			messages.add(messageSource.getMessage(MessageEnum.DAO_EXCEPTION, null, locale));
//		} catch (FormValidationException e) {
//			messages.add(messageSource.getMessage(e.getMessage(), null, locale));
//		}
		if(!messages.isEmpty()) response.setStatus(HttpStatus.BAD_REQUEST); else response.setStatus(HttpStatus.OK);
		response.setMessages(messages);
		return response;
	}
	
	@PostMapping("/validate")
	public ResponseDto<SaasDto> validateSaas(
			@RequestBody RequestValidateSaasDto validateSaasDto,
			@RequestHeader(name="Accept-Language", required=false) Locale locale,
			@RequestHeader(name="Authorization", required=true) String token){
		ResponseDto<SaasDto> response = new ResponseDto<>();
		List<String> messages = new ArrayList<String>();
//		try {
//			// le saasUser envoyé
//			SaasUser saasUser = validateSaasDto.getSaasDto().getSaasUser();
//
//			// on recupere le user a partir de son token
//			User user = userService.findUsername(jwtService.getUsername(validateSaasDto.getToken()));
//			// on recuper le saasUser
//			SaasUser saasUser2 = saasUserService.findByUser(user);
//
//			//on modifie les informations du saas enregistrer par les information fournitte
//			saasUser2 = UpdateSaasForValidation(saasUser2, saasUser);
//
//
//			// valider le saas instance, en envoyant l'id du saas au microservice Saas
//			InstanceSaas instanceSaas = instanceSaasService.validedInstanceSaas(locale, validateSaasDto.getSaasDto().getSaasUser().getIdEspaceSaas(), token);
//			System.out.println("instanceSaas = "+instanceSaas);
//
//			// on rnreistre les nouvelles informations du saasUser
//			saasUserService.update(saasUser2);
//			response.setBody(validateSaasDto.getSaasDto());
//		} catch (NullPointerException e) {
//			messages.add(messageSource.getMessage(MessageEnum.NULLPOINTER_EXCEPTION, null, locale));
//		} catch (DAOException e) {
//			messages.add(messageSource.getMessage(MessageEnum.DAO_EXCEPTION, null, locale));
//		} catch (FormValidationException e) {
//			messages.add(messageSource.getMessage(e.getMessage(), null, locale));
//		}
		if(!messages.isEmpty()) response.setStatus(HttpStatus.BAD_REQUEST); else response.setStatus(HttpStatus.OK);
		response.setMessages(messages);
		return response;
	}

	public SaasUser UpdateSaasForValidation (SaasUser saasUser2, SaasUser saasUser){
		saasUser2.getUser().getCustomer().setLastname(saasUser.getUser().getCustomer().getLastname());
		saasUser2.getUser().getCustomer().getAddress().setEmail(saasUser.getUser().getCustomer().getAddress().getEmail());
		saasUser2.getUser().getCustomer().getAddress().setCity(saasUser.getUser().getCustomer().getAddress().getCity());
		saasUser2.getUser().getCustomer().getAddress().setState(saasUser.getUser().getCustomer().getAddress().getState());
		saasUser2.getUser().getCustomer().getAddress().setStreet(saasUser.getUser().getCustomer().getAddress().getStreet());
		saasUser2.getUser().getCustomer().getAddress().setPhone1(saasUser.getUser().getCustomer().getAddress().getPhone1());
		saasUser2.getUser().getCustomer().getAddress().setPhone2(saasUser.getUser().getCustomer().getAddress().getPhone2());
		saasUser2.getUser().setPassword(saasUser.getUser().getPassword());
		saasUser2.getUser().setUsername(saasUser.getUser().getUsername());
		saasUser2.getUser().getCustomer().setFirstname(saasUser.getUser().getCustomer().getFirstname());
		saasUser2.getUser().getCustomer().setImage(saasUser.getUser().getCustomer().getImage());
		saasUser2.getUser().getCustomer().setSexe(saasUser.getUser().getCustomer().getSexe());
		// on defini ses roles
		saasUser2.getUser().setRole(roleService.findByName("super admin saas"));
		// on definir son type
		saasUser2.getUser().setType(RoleEnum.ROLE_TYPE_SAAS);
		// on le met a valid
		saasUser2.getUser().setValid(true);

		return saasUser2;
	}



}
