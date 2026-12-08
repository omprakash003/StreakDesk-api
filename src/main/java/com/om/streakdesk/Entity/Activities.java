package com.om.streakdesk.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@Table(name="sd_activities")
public class Activities {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "activity_id",nullable = false)
    private Integer activityId;
    @Column(name = "activity_name",nullable = false)
    private String activityName;
    @ManyToOne
    @JoinColumn(name = "user_id",nullable = false)
    @JsonIgnore
    private Users userId;
    @Column(name = "created_date",nullable = false)
    private LocalDate createdDate =LocalDate.now();
    @Column(name = "is_streak",nullable = false)

    private Boolean isStreak=false;
    @Column(name = "is_active",nullable = false)
    private Boolean isActive;
    @Column(name = "max_streak")
    private Integer maxStreak;
    @OneToMany(mappedBy = "activityId")
    @JsonIgnore
    private List<ActLogs> activityLogs;

}
