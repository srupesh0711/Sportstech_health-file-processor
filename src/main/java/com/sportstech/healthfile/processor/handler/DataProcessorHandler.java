package com.sportstech.healthfile.processor.handler;

import com.sportstech.config.model.Event;
import com.sportstech.model.healthfile.HealthFileData;

public interface DataProcessorHandler {

	boolean supports(Event<HealthFileData> event);

	void processData(Event<HealthFileData> event);

}
