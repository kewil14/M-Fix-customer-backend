package cm.connect.technology.lotostudio.customers.init;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import cm.connect.technology.lotostudio.customers.entities.RoleItem;
import cm.connect.technology.lotostudio.customers.enums.RoleEnum;
import cm.connect.technology.lotostudio.customers.service.impl.RoleItemService;
import lombok.AllArgsConstructor;

@Component
@Order(1)
@AllArgsConstructor
public class InitRoles implements ApplicationRunner {
    
	private RoleItemService roleService;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        System.out.println("Init roles .....");
        
        RoleItem roleSU = roleService.findByName(RoleEnum.ROLE_SUPER_USER);
        
        RoleItem roleUser = roleService.findByName(RoleEnum.ROLE_USER);
        
        RoleItem roleAdminCreate = roleService.findByName(RoleEnum.ROLE_ADMIN_CREATE);
        RoleItem roleAdminUpdate = roleService.findByName(RoleEnum.ROLE_ADMIN_UPDATE);
        RoleItem roleAdminDelete = roleService.findByName(RoleEnum.ROLE_ADMIN_DELETE);
        RoleItem roleAdminRead = roleService.findByName(RoleEnum.ROLE_ADMIN_READ);
        
        RoleItem roleSaasUserCreate = roleService.findByName(RoleEnum.ROLE_SAAS_USER_CREATE);
        RoleItem roleSaasUserUpdate = roleService.findByName(RoleEnum.ROLE_SAAS_USER_UPDATE);
        RoleItem roleSaasUserDelete = roleService.findByName(RoleEnum.ROLE_SAAS_USER_DELETE);
        RoleItem roleSaasUserRead = roleService.findByName(RoleEnum.ROLE_SAAS_USER_READ);
        
        RoleItem roleEspaceSaasCreate = roleService.findByName(RoleEnum.ROLE_ESPACE_SAAS_CREATE);
        RoleItem roleEspaceSaasUpdate = roleService.findByName(RoleEnum.ROLE_ESPACE_SAAS_UPDATE);
        RoleItem roleEspaceSaasDelete = roleService.findByName(RoleEnum.ROLE_ESPACE_SAAS_DELETE);
        RoleItem roleEspaceSaasRead = roleService.findByName(RoleEnum.ROLE_ESPACE_SAAS_READ);
        
        RoleItem roleRoleCreate = roleService.findByName(RoleEnum.ROLE_ROLE_CREATE);
        RoleItem roleRoleUpdate = roleService.findByName(RoleEnum.ROLE_ROLE_UPDATE);
        RoleItem roleRoleDelete = roleService.findByName(RoleEnum.ROLE_ROLE_DELETE);
        RoleItem roleRoleRead = roleService.findByName(RoleEnum.ROLE_ROLE_READ);
        RoleItem roleRoleAccreditUser = roleService.findByName(RoleEnum.ROLE_ROLE_ACCREDIT_USER);
        
        RoleItem roleSaasAdmin = roleService.findByName(RoleEnum.ROLE_SAAS_ADMIN);
        
        if(roleSU == null) roleService.add(new RoleItem(null, RoleEnum.ROLE_SUPER_USER, "su", RoleEnum.ROLE_SUPER_USER, RoleEnum.ROLE_TYPE_ADMIN, RoleEnum.ROLE_GROUP_ADMIN));
        if(roleUser == null) roleService.add(new RoleItem(null, RoleEnum.ROLE_USER, "user", RoleEnum.ROLE_USER, RoleEnum.ROLE_TYPE_USER, RoleEnum.ROLE_GROUP_USER));
        
        // for type admin
        if(roleAdminCreate == null) roleService.add(new RoleItem(null, RoleEnum.ROLE_ADMIN_CREATE, "create", RoleEnum.ROLE_ADMIN_CREATE, RoleEnum.ROLE_TYPE_ADMIN, RoleEnum.ROLE_GROUP_ADMIN));
        if(roleAdminUpdate == null) roleService.add(new RoleItem(null, RoleEnum.ROLE_ADMIN_UPDATE, "update", RoleEnum.ROLE_ADMIN_UPDATE, RoleEnum.ROLE_TYPE_ADMIN, RoleEnum.ROLE_GROUP_ADMIN));
        if(roleAdminDelete == null) roleService.add(new RoleItem(null, RoleEnum.ROLE_ADMIN_DELETE, "delete", RoleEnum.ROLE_ADMIN_DELETE, RoleEnum.ROLE_TYPE_ADMIN, RoleEnum.ROLE_GROUP_ADMIN));
        if(roleAdminRead == null) roleService.add(new RoleItem(null, RoleEnum.ROLE_ADMIN_READ, "read", RoleEnum.ROLE_ADMIN_READ, RoleEnum.ROLE_TYPE_ADMIN, RoleEnum.ROLE_GROUP_ADMIN));
        
        if(roleEspaceSaasCreate == null) roleService.add(new RoleItem(null, RoleEnum.ROLE_ESPACE_SAAS_CREATE, "create", RoleEnum.ROLE_ESPACE_SAAS_CREATE, RoleEnum.ROLE_TYPE_ADMIN, RoleEnum.ROLE_GROUP_ESPACE_SAAS));
        if(roleEspaceSaasUpdate == null) roleService.add(new RoleItem(null, RoleEnum.ROLE_ESPACE_SAAS_UPDATE, "update", RoleEnum.ROLE_ESPACE_SAAS_UPDATE, RoleEnum.ROLE_TYPE_ADMIN, RoleEnum.ROLE_GROUP_ESPACE_SAAS));
        if(roleEspaceSaasDelete == null) roleService.add(new RoleItem(null, RoleEnum.ROLE_ESPACE_SAAS_DELETE, "delete", RoleEnum.ROLE_ESPACE_SAAS_DELETE, RoleEnum.ROLE_TYPE_ADMIN, RoleEnum.ROLE_GROUP_ESPACE_SAAS));
        if(roleEspaceSaasRead == null) roleService.add(new RoleItem(null, RoleEnum.ROLE_ESPACE_SAAS_READ, "read", RoleEnum.ROLE_ESPACE_SAAS_READ, RoleEnum.ROLE_TYPE_ADMIN, RoleEnum.ROLE_GROUP_ESPACE_SAAS));
        
        if(roleRoleCreate == null) roleService.add(new RoleItem(null, RoleEnum.ROLE_ROLE_CREATE, "create", RoleEnum.ROLE_ROLE_CREATE, RoleEnum.ROLE_TYPE_ADMIN, RoleEnum.ROLE_GROUP_ROLE));
        if(roleRoleUpdate == null) roleService.add(new RoleItem(null, RoleEnum.ROLE_ROLE_UPDATE, "update", RoleEnum.ROLE_ROLE_UPDATE, RoleEnum.ROLE_TYPE_ADMIN, RoleEnum.ROLE_GROUP_ROLE));
        if(roleRoleDelete == null) roleService.add(new RoleItem(null, RoleEnum.ROLE_ROLE_DELETE, "delete", RoleEnum.ROLE_ROLE_DELETE, RoleEnum.ROLE_TYPE_ADMIN, RoleEnum.ROLE_GROUP_ROLE));
        if(roleRoleRead == null) roleService.add(new RoleItem(null, RoleEnum.ROLE_ROLE_READ, "read", RoleEnum.ROLE_ROLE_READ, RoleEnum.ROLE_TYPE_ADMIN, RoleEnum.ROLE_GROUP_ROLE));
        if(roleRoleAccreditUser == null) roleService.add(new RoleItem(null, RoleEnum.ROLE_ROLE_ACCREDIT_USER, "accredit a user", RoleEnum.ROLE_ROLE_ACCREDIT_USER, RoleEnum.ROLE_TYPE_ADMIN, RoleEnum.ROLE_GROUP_ROLE));
        
        // for type saas
        if(roleSaasAdmin == null) roleService.add(new RoleItem(null, RoleEnum.ROLE_SAAS_ADMIN, "saas admin", RoleEnum.ROLE_SAAS_ADMIN, RoleEnum.ROLE_TYPE_SAAS, RoleEnum.ROLE_GROUP_ESPACE_SAAS));
        
        if(roleSaasUserCreate == null) roleService.add(new RoleItem(null, RoleEnum.ROLE_SAAS_USER_CREATE, "create", RoleEnum.ROLE_SAAS_USER_CREATE, RoleEnum.ROLE_TYPE_SAAS, RoleEnum.ROLE_GROUP_SAAS_USER));
        if(roleSaasUserUpdate == null) roleService.add(new RoleItem(null, RoleEnum.ROLE_SAAS_USER_UPDATE, "update", RoleEnum.ROLE_SAAS_USER_UPDATE, RoleEnum.ROLE_TYPE_SAAS, RoleEnum.ROLE_GROUP_SAAS_USER));
        if(roleSaasUserDelete == null) roleService.add(new RoleItem(null, RoleEnum.ROLE_SAAS_USER_DELETE, "delete", RoleEnum.ROLE_SAAS_USER_DELETE, RoleEnum.ROLE_TYPE_SAAS, RoleEnum.ROLE_GROUP_SAAS_USER));
        if(roleSaasUserRead == null) roleService.add(new RoleItem(null, RoleEnum.ROLE_SAAS_USER_READ, "read", RoleEnum.ROLE_SAAS_USER_READ, RoleEnum.ROLE_TYPE_SAAS, RoleEnum.ROLE_GROUP_SAAS_USER));
    }
}
