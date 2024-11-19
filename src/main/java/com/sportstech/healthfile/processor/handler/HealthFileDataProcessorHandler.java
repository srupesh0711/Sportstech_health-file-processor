package com.sportstech.healthfile.processor.handler;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sportstech.config.model.Event;
import com.sportstech.model.healthfile.HealthFileData;

@Service
public class HealthFileDataProcessorHandler {

	@Autowired
	private List<DataProcessorHandler> implementations;

	public void processData(Event<HealthFileData> event) {
		Optional<DataProcessorHandler> implementation = implementations.stream().filter(impl -> impl.supports(event))
				.findFirst();
		implementation.ifPresent(dataProcessorHandler -> dataProcessorHandler.processData(event));
	}

}
