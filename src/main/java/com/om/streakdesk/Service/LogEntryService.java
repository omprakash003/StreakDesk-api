package com.om.streakdesk.Service;

import com.om.streakdesk.DTO.LogDTO;
import com.om.streakdesk.DTO.StreakStatsDTO;
import com.om.streakdesk.Entity.ActLogs;
import com.om.streakdesk.Entity.Activities;
import com.om.streakdesk.Exceptions.ResourceExists;
import com.om.streakdesk.Repository.ActivityLogRepository;
import com.om.streakdesk.Repository.ActivityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.Objects;

@Service
public class LogEntryService {
    @Autowired
    private ActivityLogRepository activityLogRepository;
    @Autowired
    private ActivityRepository activityRepository;
    public boolean saveLog(LogDTO log,Integer userID){
        Activities activity= validateStreakActivityOwnership(log.getActivityId(),userID);
        ActLogs actLogs=new ActLogs();
        actLogs.setActivityId(activity);
        actLogs.setNote(log.getNote());
        if(log.getRecordDate()==null){
            actLogs.setRecordDate(LocalDateTime.now());
        }
        else{
            actLogs.setRecordDate(log.getRecordDate());
        }
        activityLogRepository.save(actLogs);
        return true;
    }
    public boolean deleteLog(List<ActLogs> logs){
        for(ActLogs actLogs:logs){
            try{
                activityLogRepository.delete(actLogs);

            }catch(Exception e){
                throw new ResourceExists("Error "+ e.getMessage());
            }
        }
        return true;

    }
    @Transactional
    public StreakStatsDTO logStreak(Integer actId,Integer userID) {
        Activities activity= validateStreakActivityOwnership(actId,userID);

        LocalDate today = LocalDate.now(ZoneId.of("Asia/Kolkata"));
        int storedMax = activity.getMaxStreak() != null ? activity.getMaxStreak() : 0;

        // If already logged today, return current stats without creating a duplicate row
        if (activityLogRepository.checkTodayLog(actId, today)) {
            int current = calculateCurrentStreak(actId, today);
            return new StreakStatsDTO(current, storedMax);
        }

        ActLogs log = new ActLogs();
        log.setActivityId(activity);
        log.setRecordDate(LocalDateTime.now(ZoneId.of("Asia/Kolkata")));
        log.setNote("Logged");
        activityLogRepository.save(log);

        int currentStreak = calculateCurrentStreak(actId, today);
        if (currentStreak > storedMax) {
            activity.setMaxStreak(currentStreak);
            activityRepository.save(activity);
            storedMax = currentStreak;
        }

        return new StreakStatsDTO(currentStreak, storedMax);
    }

    public boolean UpdateLog(Integer logId,String note,Integer userId){
        ActLogs log=activityLogRepository.findById(logId).orElseThrow(
                ()->new ResourceExists("There is no log with"+logId)
        );
        Activities activity= validateStreakActivityOwnership(log.getActivityId().getActivityId(),userId);
        if(!log.getActivityId().getIsStreak()){
            throw new ResourceExists("This is a streak activity and cannot be updated...");
        }
        log.setNote(note);
        activityLogRepository.save(log);
        return true;

    }
    public StreakStatsDTO getStreakStats(Integer actId,Integer userId){
        Activities activity= validateStreakActivityOwnership(actId,userId);
        List<LocalDate> dates = activityLogRepository.findDistinctLogDatesDesc(actId)
                .stream()
                .map(java.sql.Date::toLocalDate)
                .toList();

        if (dates.isEmpty()) {
            return new StreakStatsDTO(0, 0);
        }
        LocalDate today = LocalDate.now(ZoneId.of("Asia/Kolkata"));
        LocalDate yesterday = today.minusDays(1);

        // 2. Calculate Current Streak (Anchor + Backward Walk)
        int currentStreak = 0;
        LocalDate latestLog = dates.get(0);

        if (latestLog.equals(today) || latestLog.equals(yesterday)) {
            LocalDate expectedDate = latestLog;
            for (LocalDate date : dates) {
                if (date.equals(expectedDate)) {
                    currentStreak++;
                    expectedDate = expectedDate.minusDays(1);
                } else {
                    break; // Hit a missed day; current streak ends
                }
            }
        }
        int maxStreak = 1;
        int runningStreak = 1;

        for (int i = 1; i < dates.size(); i++) {
            // Since list is descending, consecutive days differ by exactly 1 day
            if (dates.get(i).equals(dates.get(i - 1).minusDays(1))) {
                runningStreak++;
                maxStreak = Math.max(maxStreak, runningStreak);
            } else {
                runningStreak = 1; // Gap found; reset running counter
            }
        }

        return new StreakStatsDTO(currentStreak, maxStreak);


    }
    private int calculateCurrentStreak(Integer actId, LocalDate today) {
        List<LocalDate> dates = activityLogRepository.findDistinctLogDatesDesc(actId)
                .stream()
                .map(java.sql.Date::toLocalDate)
                .toList();

        if (dates.isEmpty()) {
            return 0;
        }

        LocalDate yesterday = today.minusDays(1);
        LocalDate latestLog = dates.get(0);

        if (!latestLog.equals(today) && !latestLog.equals(yesterday)) {
            return 0;
        }

        int currentStreak = 0;
        LocalDate expectedDate = latestLog;

        for (LocalDate date : dates) {
            if (date.equals(expectedDate)) {
                currentStreak++;
                expectedDate = expectedDate.minusDays(1);
            } else {
                break;
            }
        }

        return currentStreak;
    }
    private Activities validateStreakActivityOwnership(Integer actId, Integer userId) {
        Activities activity = activityRepository.findById(actId)
                .orElseThrow(() -> new ResourceExists("There is no activity with " + actId));

        if (!Objects.equals(activity.getUserId().getUserId(), userId)) {
            throw new ResourceExists("This activity doesn't belong to you");
        }



        return activity;
    }
}



