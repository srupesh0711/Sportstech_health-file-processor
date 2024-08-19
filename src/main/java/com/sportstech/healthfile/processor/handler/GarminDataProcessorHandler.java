package com.sportstech.healthfile.processor.handler;

import org.springframework.stereotype.Component;

import com.sportstech.config.model.Event;
import com.sportstech.model.healthfile.HealthFileData;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class GarminDataProcessorHandler extends AbstractDataProcessorHandler {

	@Override
	public boolean supports(Event<HealthFileData> event) {
		return "GARMIN".equalsIgnoreCase(event.getData().getSource());
	}

	@Override
	public void processData(Event<HealthFileData> event) {
		log.info("GARMIN :: AcitivityId : {}", event.getData().getActivityId());
		updateHealthFileData(event.getData());
		sendSyncUpdate("GARMIN", "COMPLETED", event.getData().getUser().getId());
	}

}
