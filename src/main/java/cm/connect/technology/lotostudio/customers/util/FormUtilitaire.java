package cm.connect.technology.lotostudio.customers.util;

import java.text.SimpleDateFormat;
import java.security.Key;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import cm.connect.technology.lotostudio.customers.entities.*;
import cm.connect.technology.lotostudio.customers.enums.SecurityConstants;
import cm.connect.technology.lotostudio.customers.exceptions.FormValidationException;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

public final class FormUtilitaire {
	
	public static void validationTelephone( String telephone ) throws FormValidationException {
        if ( telephone != null ) {
            if ( !telephone.matches( "^\\d+$" ) ) {
                throw new FormValidationException( "errors.validation.not-valide-phone-format" );
            } else if(telephone.length()<5) {
            	throw new FormValidationException( "errors.validation.not-valide-phone" );
            }
        } else {
            throw new FormValidationException( "errors.nullpointerexception" );
        }
    }
	
	public static void validateDate(String strDate) throws FormValidationException{
		if (strDate.trim().equals("")) throw new FormValidationException("errors.validation.date-not-null");
		else
		{
		    /*
		     * Set preferred date format,
		     * For example MM-dd-yyyy, MM.dd.yyyy,dd.MM.yyyy etc.*/
		    SimpleDateFormat sdfrmt = new SimpleDateFormat("MM/dd/yyyy");
		    sdfrmt.setLenient(false);
		    /* Create Date object
		     * parse the string into date 
	             */
		    try {
		        sdfrmt.parse(strDate);
		    } catch (ParseException e) {
		    	throw new FormValidationException("errors.validation.date-not-valide");
		    }
		}
	   }
	
	public static void validationString(String text) throws FormValidationException {
		if ( text != null ) {
            if ( text.length() <2 ) {
                throw new FormValidationException( "errors.validation.text-length-2" );
            } 
        } else {
            throw new FormValidationException( "errors.nullpointerexception" );
        }
	}
	
	public static String getFileExtension(String fileName) throws FormValidationException{
        try {
        	if (fileName == null) {
                throw new FormValidationException("errors.validation.file-not-valide");
            }

            String extension = "";

            int index = fileName.lastIndexOf('.');
            if (index > 0) {
                extension = fileName.substring(index + 1);
            } else {
            	extension = "file";
            }

            return extension;
        }catch (NullPointerException e) {
        	throw new FormValidationException("errors.validation.file-not-valide");
		}
		

    }
	
	public static void validationEmail(String email) throws FormValidationException {
		if ( email != null ) {
            if ( email.length() <3 ) {
                throw new FormValidationException( "errors.validation.text-length-3" );
            } else {
            	Pattern EMAIL_REGEX= Pattern.compile("^[a-zA-Z0-9_!#$%&'*+/=?`{|}~^.-]+@[a-zA-Z0-9.-]+$", Pattern.CASE_INSENSITIVE);
            	Matcher matcher = EMAIL_REGEX.matcher(email);
                if(!matcher.matches()) throw new FormValidationException("errors.validation.email-not-valide");
            }
        } else {
            throw new FormValidationException( "errors.nullpointerexception" );
        }
	}
	public static void validationLong( String nombre ) throws FormValidationException {
        Long temp;
        if ( nombre != null ) {
            try {
                temp = Long.parseLong( nombre );
                if ( temp <= 0 ) {
                    throw new FormValidationException( "errors.validation.number-value-not-valide" );
                }
            } catch ( NumberFormatException e ) {
                throw new FormValidationException( "errors.validation.not-valide-number" );
            }
        } else {
            throw new FormValidationException( "errors.nullpointerexception" );
        }
    }
	public static void validationInteger( String nombre ) throws FormValidationException {
        Integer temp;
        if ( nombre != null ) {
            try {
                temp = Integer.parseInt( nombre );
                if ( temp < 0 ) {
                    throw new FormValidationException( "errors.validation.not-valide-phone-format" );
                }
            } catch ( NumberFormatException e ) {
                throw new FormValidationException( "errors.validation.not-valide-number" );
            }
        } else {
            throw new FormValidationException( "errors.nullpointerexception" );
        }
    }
	public static void validationDouble( String nombre ) throws FormValidationException {
		Double temp;
        if ( nombre != null ) {
            try {
                temp = Double.parseDouble(nombre) ;
                if ( temp < 0) {
                    throw new FormValidationException( "errors.validation.not-valide-phone-format" );
                } 
            } catch ( NumberFormatException e ) {
                throw new FormValidationException( "errors.validation.not-valide-number" );
            }
        } else {
            throw new FormValidationException( "errors.nullpointerexception" );
        }
    }
	
	public static Boolean hasRole(Role roles , String role) {
		Boolean contain = false;
		try {
			if(roles.getRoles().size() >0) {
				for (RoleItem role2 : roles.getRoles()) {
					if(role2.getName().contentEquals(role)) contain = true;
				}
				return contain;
			}else {
				return false;
			}
		}catch (NullPointerException e) {
			return false;
		}
	}
	
	public static void validationMontant( String nombre ) throws FormValidationException {
		Double temp;
        if ( nombre != null ) {
            try {
                temp = Double.parseDouble(nombre) ;
                if ( temp <= 0) {
                    throw new FormValidationException( "errors.validation.not-valide-phone-format" );
                } 
            } catch ( NumberFormatException e ) {
                throw new FormValidationException( "errors.validation.not-valide-number" );
            }
        } else {
            throw new FormValidationException( "errors.nullpointerexception" );
        }
    }
	public static List<Object> inverseList(List<Object> list){
		List<Object> list2 = new ArrayList<Object>() ;
		for(int i=list.size() ; i>0 ; i--){
			list2.add(list.get(i)) ;
		}
		return list2 ;
	}
	
	public static boolean isText(String text) throws FormValidationException{
		if(text !=null && text.length() > 0) return true;
		return false;
	}
	public static void validationPassword(String password) throws FormValidationException{
		if ( password != null ) {
            if ( password.length() <= 2 ) {
                throw new FormValidationException( "errors.validation.text-length-2" );
            }
        } else {
            throw new FormValidationException( "errors.nullpointerexception");
        }
	}
	
	public static void validateUser(User user) throws FormValidationException {
		validationString(user.getUsername());
		validationPassword(user.getPassword());
		validateCustomer(user.getCustomer());
	}

    //validation d'un SaasUser
    public static void validateSaasUser(SaasUser saasUser) throws  FormValidationException{
        validateUser(saasUser.getUser());
    }

    public static void validateCustomer(Customer customer) throws FormValidationException {
    	validationAddressNotRequired(customer.getAddress());
		validationString(customer.getFirstname());
		validationString(customer.getLastname());
		validationString(customer.getSexe());
	}
	
	public static void validationAddress(Address address) throws FormValidationException{
		validationString(address.getCity());
		validationString(address.getState());
		validationString(address.getStreet());
		validationString(address.getZipCode());
		validationString(address.getEmail());
		validationString(address.getPhone1());
	}
	
	public static void validationAddressNotRequired(Address address) throws FormValidationException{
		validationString(address.getEmail());
		validationString(address.getPhone1());
	}
	
	public static Key getKeyToken() {
		return Keys.hmacShaKeyFor(Decoders.BASE64.decode(SecurityConstants.SECRET_KEY));
	}
}
