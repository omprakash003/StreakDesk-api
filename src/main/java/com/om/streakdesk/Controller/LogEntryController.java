package com.om.streakdesk.Controller;

import com.om.streakdesk.DTO.LogDTO;
import com.om.streakdesk.DTO.StreakStatsDTO;
import com.om.streakdesk.Service.LogEntryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/log")
@CrossOrigin(origins = {"http://localhost:5173"})
public class LogEntryController {
    private final Integer userId=4;
    @Autowired
    private LogEntryService logEntryService;
    @PostMapping ("/create")
    public ResponseEntity<String>createLog(@RequestBody LogDTO log){
        if(logEntryService.saveLog(log,userId)){
            return new ResponseEntity<>("Saved successfully", HttpStatus.CREATED);
        }
        return new ResponseEntity<>("Save Unsuccessfully", HttpStatus.NOT_IMPLEMENTED);
    }
    @PutMapping("/update/{logId}")
    public ResponseEntity<String>updateLog(@PathVariable Integer logId,@RequestBody String note){
        if(logEntryService.UpdateLog(logId,note,userId)){
            return new ResponseEntity<>("Your Log has been updated",HttpStatus.OK);
        }
        return new ResponseEntity<>("Your Log couldn't  update",HttpStatus.NOT_MODIFIED);
    }
    @PostMapping("/streak/{userId}")

    public ResponseEntity<StreakStatsDTO>logTheStreak(@RequestBody Integer actId,@PathVariable Integer userId){
        StreakStatsDTO sd=logEntryService.logStreak(actId,userId);
        return new ResponseEntity<>(sd,HttpStatus.OK);
    }
    @GetMapping("/get-streak/{actId}/{userId}")
    public ResponseEntity<StreakStatsDTO>getStreakStats(@PathVariable Integer actId,@PathVariable Integer userId){
        StreakStatsDTO sd=logEntryService.getStreakStats(actId,userId);
        return new ResponseEntity<>(sd,HttpStatus.OK);
    }


}
