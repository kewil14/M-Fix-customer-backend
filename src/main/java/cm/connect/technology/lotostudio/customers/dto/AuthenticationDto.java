package cm.connect.technology.lotostudio.customers.dto;

import java.io.Serializable;
import java.util.List;

import org.springframework.http.HttpStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class AuthenticationDto implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private String jwt;
	private String prefix;
	private String type;
	private HttpStatus status;
	private List<String> messages;
 
}
