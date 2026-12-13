package net.bounceme.chronos.suncalc.dto;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class DataSolsticeEquinoxDTO {
	
	@Getter
	@Setter
	private String name;
	
	@Getter
	@Setter
	@JsonFormat(shape = JsonFormat.Shape.NUMBER)
	private Date utcDate;
	
	@Getter
	@Setter
	@JsonFormat(shape = JsonFormat.Shape.NUMBER)
	private Date localDate;

}
