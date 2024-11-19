package com.sportstech.healthfile.processor.controller.mobile;

import com.sportstech.config.jsonview.Views.AppSummarized;
import io.micrometer.observation.Observation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.annotation.JsonView;
import com.sportstech.config.language.SystemMessageHandler;
import com.sportstech.config.language.util.SystemMessageCodeConstants;
import com.sportstech.config.language.util.SystemMessageScopeConstants;
import com.sportstech.config.response.MobileResponseData;
import com.sportstech.config.response.Response;
import com.sportstech.healthfile.processor.controller.dto.UserHealthFileDataAnalyticsDTO;
import com.sportstech.healthfile.processor.service.HealthFileDataService;

import java.time.Instant;
import java.util.Objects;

@RestController
@RequestMapping(value = "/mobile/healthfile/processor")
public class HealthFileDataController {

	@Autowired
	private SystemMessageHandler systemMessageHandler;

	@Autowired
	private HealthFileDataService healthFileDataService;

	@GetMapping(value = { "/analytics/", "/analytics" })
	@JsonView(value = AppSummarized.class)
	public ResponseEntity<MobileResponseData<UserHealthFileDataAnalyticsDTO>> getUserWorkoutHistoryAnalytics(
			@RequestParam(value = "from", required = false) Long from,
			@RequestParam(value = "to", required = false) Long to) {
		UserHealthFileDataAnalyticsDTO response = Objects.nonNull(from)
				? healthFileDataService.userTotalHistoryAnalyticsData(from, to)
				: healthFileDataService.userTotalHistoryAnalyticsData(0L, Instant.now().getEpochSecond());
		return Response.standardMobile(
				systemMessageHandler.getSystemMessage(SystemMessageCodeConstants.SUCCESS, SystemMessageScopeConstants.GLOBAL)
						.getBody(), HttpStatus.OK, response, null);
	}

}
