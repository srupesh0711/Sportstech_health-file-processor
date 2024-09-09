package com.sportstech.healthfile.processor.jpa.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.sportstech.config.jpa.repository.SportstechRepository;
import com.sportstech.healthfile.processor.jpa.repository.dto.TotalAnalyticsDTO;
import com.sportstech.model.healthfile.HealthFileData;

@RepositoryRestResource(exported = false)
public interface HealthFileDataRepository extends SportstechRepository<HealthFileData, Long> {

	@Query(value = "SELECT * FROM health_file_data WHERE activity_id = :activityId", nativeQuery = true)
	Optional<HealthFileData> findByActivityId(@Param("activityId") String activityId);

	@Query(value = "SELECT SUM(hfd.calories) as totalCalories, SUM(hfd.distance) as totalDistance, SUM(hfd.duration) as totalDuration, AVG(NULLIF(hfd.avg_bpm, 0)) as avgBpm\n"
			+ "FROM health_file_data hfd WHERE user_id = :userId AND start_time >= to_timestamp(:from) AND start_time <= to_timestamp(:to) AND\n"
			+ "(source_type = 'INTERNAL' OR (source_type = 'EXTERNAL' AND NOT EXISTS (SELECT 1 FROM health_file_data hfd2\n"
			+ "WHERE hfd2.user_id = hfd.user_id AND hfd2.source_type = 'INTERNAL' AND hfd2.start_time <= hfd.end_time AND hfd2.end_time >= hfd.start_time)))\n"
			+ "GROUP BY user_id\n" + "ORDER BY user_id;", nativeQuery = true)
	TotalAnalyticsDTO findHealthFileAnalyticsData(Long userId, Long from, Long to);

}
