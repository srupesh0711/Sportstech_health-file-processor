package com.sportstech.healthfile.processor.controller.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserHealthFileDataAnalyticsDTO {

	private Double totalCalories;

	private Double totalDistance;

	private Long totalElapsedTime;

	private Double avgBpm;

}
