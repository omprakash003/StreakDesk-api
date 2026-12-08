package com.om.streakdesk.DTO;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@Data
@NoArgsConstructor
public class LogDTO {
    private Integer activityId;
    private String note;
    private LocalDateTime recordDate;
}
