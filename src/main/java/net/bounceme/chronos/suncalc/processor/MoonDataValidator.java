package net.bounceme.chronos.suncalc.processor;

import java.text.SimpleDateFormat;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.ValidationException;
import lombok.extern.slf4j.Slf4j;
import net.bounceme.chronos.suncalc.model.MoonData;
import net.bounceme.chronos.suncalc.model.Registro;
import net.bounceme.chronos.suncalc.validation.ValidatorService;
import net.bounceme.chronos.suncalc.validation.validator.Validator;

/**
 * @author federico
 *
 */
@Component
@Slf4j
public class MoonDataValidator implements Validator<Registro<MoonData>>,
	org.springframework.batch.infrastructure.item.validator.Validator<Registro<MoonData>> {

	@Autowired
	@Qualifier("dateFormat")
	private SimpleDateFormat dateFormat;

	@Autowired
	private ValidatorService<MoonData> validatorService;

	@Override
	public void validate(Registro<MoonData> value) {
		try {
			if (!Objects.isNull(value)) {
				validatorService.validate(value.getContent());
			}
		} catch (ConstraintViolationException e) {
			for (ConstraintViolation<?> violation : e.getConstraintViolations()) {
				log.error(violation.getMessage());
			}
			throw new ValidationException(String.format("El time data para la fecha [%s] no se va a procesar",
					dateFormat.format(value.getContent().getFecha())));
		}
	}
}
