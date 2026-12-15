package com.om.streakdesk.Controller;

import com.om.streakdesk.DTO.ActivityEntryDTO;
import com.om.streakdesk.Entity.ActLogs;
import com.om.streakdesk.Service.ActivityEntryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/activity")
@CrossOrigin(origins = {"http://localhost:5173"})
public class ActivityEntryController {
    private final Integer userId=4;
    @Autowired
    private ActivityEntryService activityEntryService;

    @PostMapping("/create")
    public ResponseEntity<String>createActivity(@RequestBody ActivityEntryDTO activity){
        if(activityEntryService.saveActivity(activity)){
            return new ResponseEntity<>("Activity "+activity.getActivityName()+" Created", HttpStatus.CREATED);
        }
        return new ResponseEntity<>("Failed to create "+activity.getActivityName(), HttpStatus.CONFLICT);

    }
    @PutMapping("/update")
    public ResponseEntity<String>updateActivity(@RequestBody ActivityEntryDTO activity){
        if(activityEntryService.updateActivity(activity)){
            return new ResponseEntity<>("Activity updated",HttpStatus.OK);
        }
        return new ResponseEntity<>("update Failed",HttpStatus.CONFLICT);
    }
    @GetMapping("/get-logs/{actId}")
    public ResponseEntity<List<ActLogs>>getLogs(@PathVariable Integer actId){
        List<ActLogs> logs=activityEntryService.getActivityLogs(actId,userId);
        return new ResponseEntity<>(logs,HttpStatus.OK);



    }
}
