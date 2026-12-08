package com.om.streakdesk.DTO;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
public class ActivityEntryDTO {
    private String activityName;
    private Integer userId;
    private LocalDate createdDate;
    @JsonProperty("isStreak")
    private Boolean isStreak;
    @JsonProperty("isActive")
    private Boolean isActive;
    private Integer activityId;
}
