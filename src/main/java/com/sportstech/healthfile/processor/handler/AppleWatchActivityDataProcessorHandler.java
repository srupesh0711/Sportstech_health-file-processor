package com.sportstech.healthfile.processor.handler;

import org.springframework.stereotype.Component;

import com.sportstech.config.model.Event;
import com.sportstech.model.healthfile.HealthFileData;

@Component
public class AppleWatchActivityDataProcessorHandler extends AbstractDataProcessorHandler {

	@Override
	public boolean supports(Event<HealthFileData> event) {
		return "APPLE_WATCH".equalsIgnoreCase(event.getData().getSource());
	}

	@Override
	public void processData(Event<HealthFileData> event) {
		updateHealthFileData(event.getData());
		sendSyncUpdate("APPLE_WATCH", "COMPLETED", null);
	}

}
