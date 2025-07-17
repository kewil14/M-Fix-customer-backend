package cm.connect.technology.lotostudio.customers.init;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

import cm.connect.technology.lotostudio.customers.service.impl.RoleService;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import cm.connect.technology.lotostudio.customers.entities.Address;
import cm.connect.technology.lotostudio.customers.entities.Administrateur;
import cm.connect.technology.lotostudio.customers.entities.Customer;
import cm.connect.technology.lotostudio.customers.entities.Role;
import cm.connect.technology.lotostudio.customers.entities.RoleItem;
import cm.connect.technology.lotostudio.customers.entities.User;
import cm.connect.technology.lotostudio.customers.enums.DefaultPNG;
import cm.connect.technology.lotostudio.customers.enums.RoleEnum;
import cm.connect.technology.lotostudio.customers.service.impl.AdministrateurService;
import cm.connect.technology.lotostudio.customers.service.impl.RoleItemService;
import lombok.AllArgsConstructor;

@Component
@Order(2)
@AllArgsConstructor
public class InitUsers implements ApplicationRunner {
	
	private RoleService roleService;
	private RoleItemService roleItemService;
	private AdministrateurService administrateurService;

	@Override
	public void run(ApplicationArguments args) throws Exception {
		
		if(administrateurService.getAll().size() == 0) {
			System.out.println("Init su users .....");
			Address address = Address.builder()
								.id(null)
								.phone1("658004483")
								.phone2("")
								.city("Yaounde")
								.email("kndjeyidjialeu@gmail.com")
								.zipCode("0000")
								.state("Cameroun")
								.street("Obili")
								.build();
			
			RoleItem roleSU = roleItemService.findByName(RoleEnum.ROLE_SUPER_USER);
			RoleItem roleUser = roleItemService.findByName(RoleEnum.ROLE_USER);
	        
	        Customer customer = new Customer(null, "taleun", "nja", "Genre", DefaultPNG.DEFAULT_PNG_PROFIL, new Date(), address);

			User user = new User(null, "admin", "admin@123R", RoleEnum.ROLE_TYPE_ADMIN, true, customer, null);

			Administrateur administrateur = Administrateur.builder().id(null).user(user).build();
			administrateurService.add(administrateur);
	        
	        List<RoleItem> roles = Arrays.asList(
	        		roleSU,
	        		roleUser
	        	);
	        Role suRole = new Role(null, "super user", "super user role", RoleEnum.ROLE_TYPE_ADMIN, null, roles);
	        roleService.add(suRole);
	        
	        administrateur.getUser().setRole(suRole);
	        administrateurService.update(administrateur);
		}
		
		if(roleService.getAll().size() == 1) {
			RoleItem roleUser = roleItemService.findByName(RoleEnum.ROLE_USER);
			RoleItem roleAdminSaas = roleItemService.findByName(RoleEnum.ROLE_SAAS_ADMIN);
			 
			List<RoleItem> listRoles = Arrays.asList(
				 roleAdminSaas,
				 roleUser
	        );
	        Role adminSaasRole = new Role(null, "super admin saas", "super admin saas", RoleEnum.ROLE_TYPE_SAAS, null, listRoles);
	        roleService.add(adminSaasRole);
		}
		
	}

}
