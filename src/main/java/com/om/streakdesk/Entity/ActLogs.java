package com.om.streakdesk.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@Table(name = "sd_act_logs")
public class ActLogs {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "log_id",nullable = false)
    private Integer logId;
    @Column(name = "note")
    private String note;
    @Column(name = "record_date")
    private LocalDateTime recordDate=LocalDateTime.now();

    @ManyToOne
    @JoinColumn(name = "activity_id",nullable = false)
    @JsonIgnore
    private Activities activityId;
}
