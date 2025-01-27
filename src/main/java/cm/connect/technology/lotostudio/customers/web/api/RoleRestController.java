package cm.connect.technology.lotostudio.customers.web.api;

import static cm.connect.technology.lotostudio.customers.util.FormUtilitaire.validationString;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import cm.connect.technology.lotostudio.customers.dto.GroupRoleItemDto;
import cm.connect.technology.lotostudio.customers.service.impl.RoleService;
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
import org.springframework.web.bind.annotation.RestController;

import cm.connect.technology.lotostudio.customers.dto.ResponseDto;
import cm.connect.technology.lotostudio.customers.entities.Role;
import cm.connect.technology.lotostudio.customers.entities.RoleItem;
import cm.connect.technology.lotostudio.customers.enums.RoleEnum;
import cm.connect.technology.lotostudio.customers.exceptions.DAOException;
import cm.connect.technology.lotostudio.customers.service.impl.RoleItemService;
import cm.connect.technology.lotostudio.customers.exceptions.FormValidationException;

@RestController
@RequestMapping("api/role")
public class RoleRestController {

   	@Autowired
	private RoleService roleService;
   	@Autowired
   	private RoleItemService authorisationService;
	@Autowired
	private MessageSource messageSource;

	/**
	 * findAllRoleItem
	 * @param locale
	 * @return ResponseDto<List<RoleItem>>
	 */
	@GetMapping("/item")
	public ResponseDto<List<RoleItem>> findAllRoleItem(
//			@RequestHeader(name="Accept-Language", required=false) Locale locale
			Locale locale
	) {
		ResponseDto<List<RoleItem>> response = new ResponseDto<>();
		List<String> messages = new ArrayList<String>();
		try {
			List<RoleItem> roles = this.authorisationService.getAll();
			List<RoleItem> list = new ArrayList<>();
			for (RoleItem role : roles) {
				if(!RoleEnum.ROLE_SUPER_USER.equalsIgnoreCase(role.getName())) {
					list.add(role);
				}
			}
			response.setBody(list);
		} catch (NullPointerException e) {
			messages.add(messageSource.getMessage("errors.nullpointerexception", null, locale));
		} catch (DAOException e) {
			messages.add(messageSource.getMessage("errors.dao-execption", null, locale));
		}
		if(!messages.isEmpty()) response.setStatus(HttpStatus.BAD_REQUEST); else response.setStatus(HttpStatus.OK);
		response.setMessages(messages);
		return response;
	}

	/**
	 * findAllRoleItemByType
	 * @param type
	 * @param locale
	 * @return ResponseDto<List<RoleItem>>
	 */
	@GetMapping("/item/type/{type}")
	public ResponseDto<List<RoleItem>> findAllRoleItemByType(
			@PathVariable("type") String type,
//			@RequestHeader(name="Accept-Language", required=false) Locale locale
			Locale locale
	) {
		ResponseDto<List<RoleItem>> response = new ResponseDto<>();
		List<String> messages = new ArrayList<String>();
		try {
			List<RoleItem> roles = this.authorisationService.findByType(type);
			List<RoleItem> list = new ArrayList<>();
			for (RoleItem role : roles) {
				if(!RoleEnum.ROLE_SUPER_USER.equalsIgnoreCase(role.getName())) {
					list.add(role);
				}
			}
			response.setBody(list);
		} catch (NullPointerException e) {
			messages.add(messageSource.getMessage("errors.nullpointerexception", null, locale));
		} catch (DAOException e) {
			messages.add(messageSource.getMessage("errors.dao-execption", null, locale));
		}
		if(!messages.isEmpty()) response.setStatus(HttpStatus.BAD_REQUEST); else response.setStatus(HttpStatus.OK);
		response.setMessages(messages);
		return response;
	}

	/**
	 * updateRoleItem
	 * @param item
	 * @param locale
	 * @return ResponseDto<RoleItem>
	 */
	@PutMapping("/item")
	public ResponseDto<RoleItem> updateRoleItem(
			@RequestBody RoleItem item,
//			@RequestHeader(name="Accept-Language", required=false) Locale locale
			Locale locale
	) {
		ResponseDto<RoleItem> response = new ResponseDto<>();
		List<String> messages = new ArrayList<String>();
		try {
			validationString(item.getLibelle());
			validationString(item.getDescription());

			RoleItem roleItem = authorisationService.findId(item.getId());
			if(!roleItem.getLibelle().equalsIgnoreCase(item.getLibelle()) && authorisationService.findByLibelleAndGroup(item.getLibelle(), roleItem.getGroup()).size() > 0) throw new FormValidationException("errors.validation.label-already-used");

			roleItem.setLibelle(item.getLibelle());
			roleItem.setDescription(item.getDescription());

			authorisationService.update(roleItem);

			response.setBody(roleItem);
		} catch (NullPointerException e) {
			messages.add(messageSource.getMessage("errors.nullpointerexception", null, locale));
		} catch (DAOException e) {
			messages.add(messageSource.getMessage("errors.dao-execption", null, locale));
		} catch (FormValidationException e) {
			messages.add(messageSource.getMessage(e.getMessage(), null, locale));
		}
		if(!messages.isEmpty()) response.setStatus(HttpStatus.BAD_REQUEST); else response.setStatus(HttpStatus.OK);
		response.setMessages(messages);
		return response;
	}
	
	/**
	 * liste des authorities par groupe
	 * @param locale
	 * @return ResponseDto<List<GroupRoleItemDto>>
	 */
	@GetMapping("/item/group")
	public ResponseDto<List<GroupRoleItemDto>>  getRoleItemByGroup(
//			@RequestHeader(name="Accept-Language", required=false) Locale locale
			Locale locale
	) {
		ResponseDto<List<GroupRoleItemDto>> response = new ResponseDto<>();
		List<String> messages = new ArrayList<String>();
		try {
			
			// rechercher tous les role Item
			List<RoleItem> roleItems = authorisationService.getAll();
			
			// on vas stocké la liste des group
			List<String> groups = new ArrayList<String>();
			
			// on recherche tous les nom des groupe a l'interieur de la liste des roleItems			
			for (RoleItem item : roleItems) {
				boolean isExit = false;
				for(String group: groups) {
					if(item.getGroup().equalsIgnoreCase(group)) isExit = true;
				}
				if(!isExit) groups.add(item.getGroup());
			}
			
			// crée une liste de GroupRoleItemDto pour stocké les roleItem par group
			List<GroupRoleItemDto> roleItemDtos = new ArrayList<>();
			
			groups.forEach(group -> {
				GroupRoleItemDto itemDto = new GroupRoleItemDto();
				itemDto.setGroup(group);
				itemDto.setItems(authorisationService.findByGroup(group));
				
				// l'ajouter dans la liste des roleItem par group
				roleItemDtos.add(itemDto);
			});
			
			
			response.setBody(roleItemDtos);

		} catch (NullPointerException e) {
			messages.add(messageSource.getMessage("errors.nullpointerexception", null, locale));
		} catch (DAOException e) {
			messages.add(messageSource.getMessage("errors.dao-execption", null, locale));
		}
		if(!messages.isEmpty()) response.setStatus(HttpStatus.BAD_REQUEST); else response.setStatus(HttpStatus.OK);
		response.setMessages(messages);
		return response;
	}

	/**
	 * findAllRoles
	 * @param locale
	 * @return ResponseDto<List<Role>>
	 */
	@GetMapping
	public ResponseDto<List<Role>> findAllRoles(
//			@RequestHeader(name="Accept-Language", required=false) Locale locale
			Locale locale
	){
		ResponseDto<List<Role>> response = new ResponseDto<>();
		List<String> messages = new ArrayList<String>();
		try {
			List<Role> roles = this.roleService.getAll();
			List<Role> list = new ArrayList<>();
			for (Role role : roles) {
				if(!RoleEnum.ROLE_SUPER_USER.equalsIgnoreCase(role.getName())) {
					list.add(role);
				}
			}
			response.setBody(list);
		} catch (NullPointerException e) {
			messages.add(messageSource.getMessage("errors.nullpointerexception", null, locale));
		} catch (DAOException e) {
			messages.add(messageSource.getMessage("errors.dao-execption", null, locale));
		}
		if(!messages.isEmpty()) response.setStatus(HttpStatus.BAD_REQUEST); else response.setStatus(HttpStatus.OK);
		response.setMessages(messages);
		return response;
	}

	/**
	 * findRoleByIdRef
	 * @param idRef
	 * @param locale
	 * @return ResponseDto<List<Role>>
	 */
	@GetMapping("/ref/{idRef}")
	public ResponseDto<List<Role>> findRoleByIdRef(
			@PathVariable("idRef") Long idRef,
//			@RequestHeader(name="Accept-Language", required=false) Locale locale
			Locale locale
	){
		ResponseDto<List<Role>> response = new ResponseDto<>();
		List<String> messages = new ArrayList<String>();
		try {
			List<Role> roles = this.roleService.findByIdReference(idRef);
			List<Role> list = new ArrayList<>();
			for (Role role : roles) {
				if(!RoleEnum.ROLE_SUPER_USER.equalsIgnoreCase(role.getName())) {
					list.add(role);
				}
			}
			response.setBody(list);
		} catch (NullPointerException e) {
			messages.add(messageSource.getMessage("errors.nullpointerexception", null, locale));
		} catch (DAOException e) {
			messages.add(messageSource.getMessage("errors.dao-execption", null, locale));
		}
		if(!messages.isEmpty()) response.setStatus(HttpStatus.BAD_REQUEST); else response.setStatus(HttpStatus.OK);
		response.setMessages(messages);
		return response;
	}

	/**
	 * findRoleByType
	 * @param type
	 * @param locale
	 * @return ResponseDto<List<Role>>
	 */
	@GetMapping("/type/{type}")
	public ResponseDto<List<Role>> findRoleByType(
			@PathVariable("type") String type,
//			@RequestHeader(name="Accept-Language", required=false) Locale locale
			Locale locale
	){
		ResponseDto<List<Role>> response = new ResponseDto<>();
		List<String> messages = new ArrayList<String>();
		try {
			List<Role> roles = this.roleService.findByType(type);
			List<Role> list = new ArrayList<>();
			for (Role role : roles) {
				if(!RoleEnum.ROLE_SUPER_USER.equalsIgnoreCase(role.getName())) {
					list.add(role);
				}
			}
			response.setBody(list);
		} catch (NullPointerException e) {
			messages.add(messageSource.getMessage("errors.nullpointerexception", null, locale));
		} catch (DAOException e) {
			messages.add(messageSource.getMessage("errors.dao-execption", null, locale));
		}
		if(!messages.isEmpty()) response.setStatus(HttpStatus.BAD_REQUEST); else response.setStatus(HttpStatus.OK);
		response.setMessages(messages);
		return response;
	}

	/**
	 * findRoleById
	 * @param idRole
	 * @param locale
	 * @return ResponseDto<Role>
	 */
	@GetMapping("/{idRole}")
	public ResponseDto<Role> findRoleById(
			@PathVariable("idRole") Long idRole,
//			@RequestHeader(name="Accept-Language", required=false) Locale locale
			Locale locale
	){
		ResponseDto<Role> response = new ResponseDto<>();
		List<String> messages = new ArrayList<String>();
		try {
			response.setBody(roleService.findId(idRole));
		} catch (NullPointerException e) {
			messages.add(messageSource.getMessage("errors.nullpointerexception", null, locale));
		} catch (DAOException e) {
			messages.add(messageSource.getMessage("errors.dao-execption", null, locale));
		} catch (FormValidationException e) {
			messages.add(messageSource.getMessage(e.getMessage(), null, locale));
		}
		if(!messages.isEmpty()) response.setStatus(HttpStatus.BAD_REQUEST); else response.setStatus(HttpStatus.OK);
		response.setMessages(messages);
		return response;
	}


	/**
	 * createRoleAdmin
	 * @param role
	 * @param locale
	 * @return ResponseDto<Role>
	 */
	@PostMapping("/admin")
	public ResponseDto<Role>  createRoleAdmin(
			@RequestBody Role role,
//			@RequestHeader(name="Accept-Language", required=false) Locale locale
			Locale locale
	) {
		ResponseDto<Role> response = new ResponseDto<>();
		List<String> messages = new ArrayList<String>();
		try {
			validationString(role.getName());
			validationString(role.getDescription());

			role.setRoles(validationRoleItem(role.getRoles()));

			if(roleService.findByNameAndType(role.getName(), RoleEnum.ROLE_TYPE_ADMIN).size() > 0) throw new FormValidationException("errors.validation.label-already-used");

			role.setId(null);
			role.setType(RoleEnum.ROLE_TYPE_ADMIN);
			role.setIdReference(null);
			roleService.add(role);

			response.setBody(role);
		} catch (NullPointerException e) {
			messages.add(messageSource.getMessage("errors.nullpointerexception", null, locale));
		} catch (DAOException e) {
			messages.add(messageSource.getMessage("errors.dao-execption", null, locale));
		} catch (FormValidationException e) {
			messages.add(messageSource.getMessage(e.getMessage(), null, locale));
		}
		if(!messages.isEmpty()) response.setStatus(HttpStatus.BAD_REQUEST); else response.setStatus(HttpStatus.OK);
		response.setMessages(messages);
		return response;
	}

	/**
	 * updateRole
	 * @param role
	 * @param locale
	 * @return ResponseDto<Role>
	 */
	@PutMapping
	public ResponseDto<Role> updateRole(
			@RequestBody Role role,
//			@RequestHeader(name="Accept-Language", required=false) Locale locale
			Locale locale
	) {
		ResponseDto<Role> response = new ResponseDto<>();
		List<String> messages = new ArrayList<String>();
		try {
			validationString(role.getName());
			validationString(role.getDescription());

			Role role2 = roleService.findId(role.getId());

			if(!role2.getName().equalsIgnoreCase(role.getName()) && roleService.findByIdReferenceAndName(role2.getIdReference(), role.getName()).size() > 0) throw new FormValidationException("errors.validation.label-already-used");

			role2.setName(role.getName());
			role2.setDescription(role.getDescription());
			role2.setRoles(validationRoleItem(role.getRoles()));

			roleService.update(role2);

			response.setBody(role2);
		} catch (NullPointerException e) {
			messages.add(messageSource.getMessage("errors.nullpointerexception", null, locale));
		} catch (DAOException e) {
			messages.add(messageSource.getMessage("errors.dao-execption", null, locale));
		} catch (FormValidationException e) {
			messages.add(messageSource.getMessage(e.getMessage(), null, locale));
		}
		if(!messages.isEmpty()) response.setStatus(HttpStatus.BAD_REQUEST); else response.setStatus(HttpStatus.OK);
		response.setMessages(messages);
		return response;
	}



	private List<RoleItem> validationRoleItem(List<RoleItem> roles) throws FormValidationException {
		List<RoleItem> items = new ArrayList<>();
		for (RoleItem roleItem : roles) {
			items.add(authorisationService.findId(roleItem.getId()));
		}
		return items;
	}
}
