package com.om.streakdesk.Repository;

import com.om.streakdesk.Entity.ActLogs;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface ActivityLogRepository extends JpaRepository<ActLogs,Integer> {
    @Query(value = "SELECT count(*)>0 from sd_act_logs s where s.activity_id= :actId and CAST(s.record_date AS DATE)= :currDate"
            ,nativeQuery = true)

    boolean checkTodayLog(@Param("actId") Integer actId, @Param("currDate") LocalDate currDate);


    @Query(value = "SELECT DISTINCT CAST(s.record_date AS DATE) FROM sd_act_logs s " +
            "WHERE s.activity_id = :actId ORDER BY 1 DESC",
            nativeQuery = true)
    List<java.sql.Date> findDistinctLogDatesDesc(@Param("actId") Integer actId);

}
