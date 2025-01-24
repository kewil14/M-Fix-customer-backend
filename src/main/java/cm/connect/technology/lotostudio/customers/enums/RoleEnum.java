package cm.connect.technology.lotostudio.customers.enums;

public class RoleEnum {
	
	public static final String ROLE_TYPE_ADMIN = "admin";
	public static final String ROLE_TYPE_SAAS = "saas";
	public static final String ROLE_TYPE_USER = "user";
	
	public static final String ROLE_GROUP_ADMIN = "GROUP_ADMIN";
	public static final String ROLE_GROUP_USER = "GROUP_USER";
	public static final String ROLE_GROUP_SAAS_USER = "GROUP_SAAS_USER";
	public static final String ROLE_GROUP_ESPACE_SAAS = "GROUP_ESPACE_SAAS";
	public static final String ROLE_GROUP_ROLE = "GROUP_ROLE";
	
	public static final String ROLE_SUPER_USER = "ROLE_SUPER_USER";
	public static final String ROLE_USER = "ROLE_USER";
	
	// authorities required for manage admin
	public static final String ROLE_ADMIN_CREATE = "ROLE_ADMIN_CREATE";
	public static final String ROLE_ADMIN_UPDATE = "ROLE_ADMIN_UPDATE";
	public static final String ROLE_ADMIN_DELETE = "ROLE_ADMIN_DELETE";
	public static final String ROLE_ADMIN_READ = "ROLE_ADMIN_READ";
	
	// authorities required for manage role admin
	public static final String ROLE_ROLE_CREATE = "ROLE_ROLE_CREATE";
	public static final String ROLE_ROLE_UPDATE = "ROLE_ROLE_UPDATE";
	public static final String ROLE_ROLE_DELETE = "ROLE_ROLE_DELETE";
	public static final String ROLE_ROLE_READ = "ROLE_ROLE_READ";
	public static final String ROLE_ROLE_ACCREDIT_USER = "ROLE_ROLE_ACCREDIT_USER";
	
	// authorities required for manage instance saas in admin dashboard
	public static final String ROLE_ESPACE_SAAS_CREATE = "ROLE_ESPACE_SAAS_CREATE";
	public static final String ROLE_ESPACE_SAAS_UPDATE = "ROLE_ESPACE_SAAS_UPDATE";
	public static final String ROLE_ESPACE_SAAS_DELETE = "ROLE_ESPACE_SAAS_DELETE";
	public static final String ROLE_ESPACE_SAAS_READ = "ROLE_ESPACE_SAAS_READ";
	
	// autorities required for manage all in an instance saas
	public static final String ROLE_SAAS_ADMIN = "ROLE_SAAS_ADMIN";
	
	// authorities required for manage saas user
	public static final String ROLE_SAAS_USER_CREATE = "ROLE_SAAS_USER_CREATE";
	public static final String ROLE_SAAS_USER_UPDATE = "ROLE_SAAS_USER_UPDATE";
	public static final String ROLE_SAAS_USER_DELETE = "ROLE_SAAS_USER_DELETE";
	public static final String ROLE_SAAS_USER_READ = "ROLE_SAAS_USER_READ";
	
	
	
}

