package net.bounceme.chronos.suncalc.reader;

import java.util.ArrayList;
import java.util.List;

import org.springframework.batch.core.annotation.BeforeStep;
import org.springframework.batch.core.job.JobExecution;
import org.springframework.batch.core.step.StepExecution;
import org.springframework.batch.infrastructure.item.ExecutionContext;
import org.springframework.batch.infrastructure.item.ItemReader;
import org.springframework.batch.infrastructure.item.ItemStream;

import net.bounceme.chronos.suncalc.model.Registro;

@SuppressWarnings("rawtypes")
public abstract class AbstractItemReader implements ItemReader<Registro>, ItemStream {
	
	protected JobExecution jobExecution;
	
	protected List<Registro> records = new ArrayList<>();
	
	private Integer index = 0;
	
	@BeforeStep
	public void beforeStep(StepExecution stepExecution) {
		jobExecution = stepExecution.getJobExecution();
	}
	
	@Override
	public void open(ExecutionContext executionContext) {
		initialize();
	}

	/**
	 * 
	 */
	protected abstract void initialize();

	/**
	 *
	 */
	@Override
	public Registro read() {
		Registro nextElement = null;

		if (index < records.size()) {
			nextElement = records.get(index);
			index++;
		} else {
			index = 0;
		}

		return nextElement;
	}

}
