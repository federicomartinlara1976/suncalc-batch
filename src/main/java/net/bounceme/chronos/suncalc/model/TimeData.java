package net.bounceme.chronos.suncalc.model;

import java.io.Serializable;
import java.util.Date;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.validation.constraints.AssertTrue;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Document(collection = "#{@repositoryCollectionCustom.getCollectionName()}")
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Data
public class TimeData implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 3641781709734044777L;
	
	@Id
    @Field("_id")
	private String id;

	@JsonFormat(shape = JsonFormat.Shape.NUMBER)
	private Date dawn;
	
	@JsonFormat(shape = JsonFormat.Shape.NUMBER)
	private Date sunrise;
	
	@JsonFormat(shape = JsonFormat.Shape.NUMBER)
	private Date culmination;
	
	@JsonFormat(shape = JsonFormat.Shape.NUMBER)
	private Date sunset;
	
	@JsonFormat(shape = JsonFormat.Shape.NUMBER)
	private Date dusk;
	
	@Transient
	private Date fecha;
	
	@Transient
	@AssertTrue
	private Boolean status;
}
