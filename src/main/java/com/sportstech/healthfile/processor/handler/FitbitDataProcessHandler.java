package com.sportstech.healthfile.processor.handler;

import org.springframework.stereotype.Component;

import com.sportstech.config.model.Event;
import com.sportstech.model.healthfile.HealthFileData;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class FitbitDataProcessHandler extends AbstractDataProcessorHandler {

	@Override
	public boolean supports(Event<HealthFileData> event) {
		return "FITBIT".equalsIgnoreCase(event.getData().getSource());
	}

	@Override
	public void processData(Event<HealthFileData> event) {
		log.info("FITBIT :: AcitivityId : {}", event.getData().getActivityId());
		updateHealthFileData(event.getData());
		// sendSyncUpdate("FITBIT", "COMPLETED", null);
	}

}
