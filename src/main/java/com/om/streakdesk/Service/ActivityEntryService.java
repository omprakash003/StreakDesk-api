package com.om.streakdesk.Service;

import com.om.streakdesk.DTO.ActivityEntryDTO;
import com.om.streakdesk.Entity.ActLogs;
import com.om.streakdesk.Entity.Activities;

import com.om.streakdesk.Entity.Users;
import com.om.streakdesk.Exceptions.AuthorityException;
import com.om.streakdesk.Exceptions.ResourceExists;
import com.om.streakdesk.Repository.ActivityRepository;
import com.om.streakdesk.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

@Service
public class ActivityEntryService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private ActivityRepository activityRepository;
    @Autowired
    private LogEntryService logEntryService;
    public boolean saveActivity(ActivityEntryDTO act){
        Users user=userRepository.findById(act.getUserId()).orElseThrow(
                ()->new ResourceExists("User Id not found")
        );
        if(activityRepository.existsByActivityName(act.getActivityName(),act.getUserId())){
            throw new ResourceExists("You have an activity with the name "+act.getActivityName());
        }
        Activities activity =new Activities();
        activity.setActivityName(act.getActivityName());
        activity.setUserId(user);

        activity.setIsStreak(act.getIsStreak()!=null?act.getIsStreak():false);
        activity.setIsActive(act.getIsActive()!=null?act.getIsActive():true);
        activity.setCreatedDate(act.getCreatedDate()!=null?act.getCreatedDate(): LocalDate.now());
        activityRepository.save(activity);
        return true;


    }
    public boolean updateActivity(ActivityEntryDTO act){
        Users user=userRepository.findById(act.getUserId()).orElseThrow(
                ()->new ResourceExists("User Id not found")
        );
        if(activityRepository.existsByActivityName(act.getActivityName(),act.getUserId())){
            throw new ResourceExists("You have an activity with the name "+act.getActivityName());
        }
        Activities activity =activityRepository.findById(act.getActivityId()).orElseThrow(
                ()->new ResourceExists("Activity Id doesn't exists")
        );
        if(!Objects.equals(activity.getUserId().getUserId(), act.getUserId())){
            throw  new AuthorityException("This Activity doesn't belongs to you");

        }
        if(act.getIsActive()!=null){
            activity.setIsActive(act.getIsActive());


        }
        if(act.getIsStreak()!=null){
            activity.setIsStreak(act.getIsStreak());


        }
        activityRepository.save(activity);
        return true;

    }

    public boolean deleteActivity(List<Activities> activity){
        boolean result=false;
        for(Activities act:activity){
            List< ActLogs> logs=act.getActivityLogs();
            result=logEntryService.deleteLog(logs);
            activityRepository.delete(act);

        }
        return result;

    }
    public List<ActLogs>getActivityLogs(Integer actId,Integer userID){
        Activities activity= validateStreakActivityOwnership(actId,userID);
        if(activity.getIsStreak()){
            throw new ResourceExists("Sorry this type of Activity has no logs");
        }
        return activity.getActivityLogs();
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
