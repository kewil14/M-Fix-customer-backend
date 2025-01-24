package cm.connect.technology.lotostudio.customers.dto;

import java.io.Serializable;
import java.util.List;

import org.springframework.http.HttpStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class ResponseDto<Body> implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private Body body;
	private HttpStatus status;
	List<String> messages;

}
