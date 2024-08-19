package com.sportstech.healthfile.processor.handler;

import org.springframework.stereotype.Component;

import com.sportstech.config.model.Event;
import com.sportstech.model.healthfile.HealthFileData;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class WorkoutHistoryDataProcessorHandler extends AbstractDataProcessorHandler {

	@Override
	public boolean supports(Event<HealthFileData> event) {
		return "WORKOUT_HISTORY".equalsIgnoreCase(event.getData().getSource());
	}

	@Override
	public void processData(Event<HealthFileData> event) {

		log.info("WORKOUT_HISTORY :: AcitivityId : {}", event.getData().getActivityId());

		updateHealthFileData(event.getData());

		// .orElseThrow(() -> new EntityNotFoundException("Entity not found with id " +
		// event.getData().getActivityId()));

		sendSyncUpdate("WORKOUT_HISTORY", "COMPLETED", null);
	}

}
