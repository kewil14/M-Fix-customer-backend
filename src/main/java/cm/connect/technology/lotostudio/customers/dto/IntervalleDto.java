package cm.connect.technology.lotostudio.customers.dto;

import java.io.Serializable;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

/**
 * dto class
 * @author Singhor
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class IntervalleDto implements Serializable{
	private static final long serialVersionUID = 1L;
	
	// intervalle, date
	private String type;
	private String option;
	
	@Temporal(TemporalType.DATE)
	@JsonFormat(pattern="yyyy-MM-dd")
	private Date start;
	
	@Temporal(TemporalType.DATE)
	@JsonFormat(pattern="yyyy-MM-dd")
	private Date end;

}
